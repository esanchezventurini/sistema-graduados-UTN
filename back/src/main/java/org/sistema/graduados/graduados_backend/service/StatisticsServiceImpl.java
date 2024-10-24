package org.sistema.graduados.graduados_backend.service;

import lombok.AllArgsConstructor;
import org.sistema.graduados.graduados_backend.dto.statistics.CommonsAbilitiesResponseDto;
import org.sistema.graduados.graduados_backend.dto.statistics.CommonsRolesResponseDto;
import org.sistema.graduados.graduados_backend.dto.statistics.HierarchicalPositionsResponseDto;
import org.sistema.graduados.graduados_backend.model.Abilities.Responsibility;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.Users.WorkHistory;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AppConfigService;
import org.sistema.graduados.graduados_backend.service.interfaces.StatisticsService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@AllArgsConstructor
@Service
public class StatisticsServiceImpl implements StatisticsService {

    private UserRepository userRepository;

    private AppConfigService appConfigService;


    @Override
    public List<HierarchicalPositionsResponseDto> getHierarchicalPositions(String startYear, String endYear, String career) {
        List<User> users = userRepository.findAllByAdmin(false);
        List<HierarchicalPositionsResponseDto> hierarchicalPositionsResponseDto = new ArrayList<>();
        if (career != null) {
            users = filterByCareer(users, career);
        }

        users.forEach(user -> setHierarchicalPositions(user, hierarchicalPositionsResponseDto,startYear,endYear));
        return hierarchicalPositionsResponseDto;
    }

    @Override
    public List<CommonsRolesResponseDto> getTheMostCommonsRoles(String startYear, String endYear, String career,Integer amount) {
        List<User> users = userRepository.findAllByAdmin(false);
        List<CommonsRolesResponseDto> commonsRolesResponseDto = new ArrayList<>();
        if (career != null) {
            users = filterByCareer(users, career);
        }
        users.forEach(user -> setCommonsRoles(user, commonsRolesResponseDto,startYear,endYear));
        if(amount == null){
            amount = 10;
        }
        return commonsRolesResponseDto.stream().sorted((o1, o2) -> o2.getCount().compareTo(o1.getCount())).limit(amount).toList();
    }

    @Override
    public Integer daysToReachHierarchicalPosition(String career, String hierarchicalPosition) {
        List<User> users = userRepository.findAllByAdmin(false);
        if (career != null) {
            users = filterByCareer(users, career);
        }
        users = users.stream().filter(user-> filterUsersWithPromotions(user, hierarchicalPosition)).toList();

        return users.stream().mapToInt(user -> getDifferenceInDays(user, hierarchicalPosition)).sum()/users.size();
    }

    @Override
    public List<CommonsAbilitiesResponseDto> getCommonAbilities(String career, Integer amount) {
        var users = getUsersFilteredByCarreer(career);

        amount = getAmountOrDefault(amount);

        users.forEach(User::calculateAllAbilities);

        var allAbilities = users.stream().map(User::getAllAbilities).flatMap(Set::stream).toList();

        return getCommonsAbilitiesResponseDto(amount, allAbilities);
    }

    @Override
    public List<CommonsAbilitiesResponseDto> getCommonWorkAbilities(String career, Integer amount, String startYear, String endYear) {
        var users = getUsersFilteredByCarreer(career);

        amount = getAmountOrDefault(amount);

        var allAbilities = users.stream().map(x -> x.getWorkAbilities(startYear, endYear)).flatMap(Set::stream).toList();

        return getCommonsAbilitiesResponseDto(amount, allAbilities);
    }

    private List<CommonsAbilitiesResponseDto> getCommonsAbilitiesResponseDto(Integer amount, List<String> allAbilities) {
        Map<String, Integer> abilityCountMap = new HashMap<>();
        allAbilities.forEach(ability -> abilityCountMap.merge(ability, 1, Integer::sum));

        return abilityCountMap.entrySet().stream()
                .map(entry -> {
                    CommonsAbilitiesResponseDto dto = new CommonsAbilitiesResponseDto();
                    dto.setJobTitle(entry.getKey());
                    dto.setCount(entry.getValue());
                    return dto;
                })
                .sorted((o1, o2) -> o2.getCount().compareTo(o1.getCount()))
                .limit(amount)
                .toList();
    }

    private List<User> getUsersFilteredByCarreer(String career) {
        List<User> users = userRepository.findAllByAdmin(false);

        if (career != null) {
            users = filterByCareer(users, career);
        }

        return users;
    }

    private Integer getAmountOrDefault(Integer amount) {
        return amount == null ? 10 : amount;
    }

    private void setHierarchicalPositions(User user, List<HierarchicalPositionsResponseDto> hierarchicalPositionsResponseDto,
                                          String startYear, String endYear) {

        List<WorkHistory> workHistories = user.getWorkHistoriesFilteredByYear(startYear, endYear);

        if(workHistories.isEmpty()){
            return;
        }
        setHierarchicalPositionsPerWorkHistory(workHistories.getLast(), hierarchicalPositionsResponseDto);
    }

    private List<User> filterByCareer(List<User> users, String career) {
        String university = appConfigService.getCurrentConfig().getUniversity();
        return users.stream().filter(user -> user.getEducationalHistories().stream().anyMatch(
                educationalHistory -> educationalHistory.getAreaOfStudy().equals(career)
                        && educationalHistory.getSchool().equals(university)) ).toList();
    }

    private void setHierarchicalPositionsPerWorkHistory(WorkHistory workHistory, List<HierarchicalPositionsResponseDto> hierarchicalPositionsResponseDto) {
        Optional<HierarchicalPositionsResponseDto> hierarchicalPositionsResponseDto1 =
                hierarchicalPositionsResponseDto.stream().filter(hierarchicalPositionsResponseDto2 ->
                        hierarchicalPositionsResponseDto2.getResponsibility().
                                equals(workHistory.getJobTitle().getResponsibilityLevel())).findFirst();
        if (hierarchicalPositionsResponseDto1.isPresent()) {
            hierarchicalPositionsResponseDto1.get().setCount(hierarchicalPositionsResponseDto1.get().getCount() + 1);
        } else {
            HierarchicalPositionsResponseDto hierarchicalPositionsResponseDto2 = new HierarchicalPositionsResponseDto();
            hierarchicalPositionsResponseDto2.setResponsibility(workHistory.getJobTitle().getResponsibilityLevel());
            hierarchicalPositionsResponseDto2.setCount(1);
            hierarchicalPositionsResponseDto.add(hierarchicalPositionsResponseDto2);
        }
    }

    private void setCommonsRoles(User user, List<CommonsRolesResponseDto> commonsRolesResponseDto,
                                 String startYear, String endYear) {
        List<WorkHistory> workHistories = user.getWorkHistoriesFilteredByYear(startYear, endYear);

        if(workHistories.isEmpty()){
            return;
        }
        setCommonsRolesPerWorkHistory(workHistories.getLast(), commonsRolesResponseDto);
    }

    private void setCommonsRolesPerWorkHistory(WorkHistory workHistory, List<CommonsRolesResponseDto> commonsRolesResponseDto) {
        Optional<CommonsRolesResponseDto> commonsRolesResponseDto1 =
                commonsRolesResponseDto.stream().filter(commonsRolesResponseDto2 ->
                        commonsRolesResponseDto2.getJobTitle().equals(workHistory.getJobTitle().getSector())).findFirst();
        if (commonsRolesResponseDto1.isPresent()) {
            commonsRolesResponseDto1.get().setCount(commonsRolesResponseDto1.get().getCount() + 1);
        } else {
            CommonsRolesResponseDto commonsRolesResponseDto2 = new CommonsRolesResponseDto();
            commonsRolesResponseDto2.setJobTitle(workHistory.getJobTitle().getSector());
            commonsRolesResponseDto2.setCount(1);
            commonsRolesResponseDto.add(commonsRolesResponseDto2);
        }


    }

    private Integer getDifferenceInDays(User user, String hierarchicalPosition) {
        WorkHistory workHistories = user.getWorkHistories().stream().filter(
                workHistory -> workHistory.getJobTitle().getResponsibilityLevel()
                        .equals(Responsibility.valueOf(hierarchicalPosition))).toList().getFirst();
        WorkHistory workHistories2 = user.getWorkHistories().stream().filter(
                workHistory -> workHistory.getJobTitle().getResponsibilityLevel()
                        .equals(Responsibility.Operativo)).toList().getFirst();
        return (int) (workHistories.getStartDate().toEpochDay() - workHistories2.getStartDate().toEpochDay());
    }

    private Boolean filterUsersWithPromotions(User user, String hierarchicalPosition) {
        if(user.getWorkHistories().size()<2 || user.getWorkHistories().stream().noneMatch(
                workHistory -> workHistory.getJobTitle().getResponsibilityLevel()
                        .equals(Responsibility.valueOf(hierarchicalPosition)))) return false;
        WorkHistory workHistories = user.getWorkHistories().stream().filter(
                workHistory -> workHistory.getJobTitle().getResponsibilityLevel()
                        .equals(Responsibility.valueOf(hierarchicalPosition))).toList().getFirst();
        Optional<WorkHistory> workHistories2 = user.getWorkHistories().stream().filter(
                workHistory -> workHistory.getJobTitle().getResponsibilityLevel()
                        .equals(Responsibility.Operativo)).findFirst();
        return workHistories2.isPresent() && workHistories.getStartDate().isAfter(workHistories2.get().getStartDate());

    }

}
