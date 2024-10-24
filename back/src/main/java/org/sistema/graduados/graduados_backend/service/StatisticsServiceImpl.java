package org.sistema.graduados.graduados_backend.service;

import lombok.AllArgsConstructor;
import org.sistema.graduados.graduados_backend.dto.statistics.*;
import org.sistema.graduados.graduados_backend.model.Abilities.Responsibility;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.Users.WorkHistory;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AppConfigService;
import org.sistema.graduados.graduados_backend.service.interfaces.StatisticsService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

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
    public List<CommonAreasResponseDto> getTheMostCommonAreas(String startYear, String endYear, String career, Integer amount) {
        List<User> users = userRepository.findAllByAdmin(false);
        List<CommonAreasResponseDto> commonAreasResponseDto = new ArrayList<>();
        if (career != null) {
            users = filterByCareer(users, career);
        }
        users.forEach(user -> setCommonAreas(user, commonAreasResponseDto,startYear,endYear));
        if(amount == null){
            amount = 10;
        }
        return commonAreasResponseDto.stream().sorted((o1, o2) -> o2.getCount().compareTo(o1.getCount())).limit(amount).toList();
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
    public Integer averageTimeInCompany(String startYear,String endYear,String career) {
        List<User> users = userRepository.findAllByAdmin(false);
        if (career != null) {
            users = filterByCareer(users, career);
        }
        return (int) users.stream().mapToDouble(user -> getAverageTimeInCompany(user, startYear, endYear)).average()
                .orElse(0);
    }

    @Override
    public List<WorkPlaceResponseDto> getWorkPlace(String startYear, String endYear, String career) {
        List<User> users = userRepository.findAllByAdmin(false);
        List<WorkPlaceResponseDto> workPlaceResponseDto = new ArrayList<>();
        workPlaceResponseDto.add(new WorkPlaceResponseDto("Argentina",0));
        workPlaceResponseDto.add(new WorkPlaceResponseDto("Exterior",0));
        if (career != null) {
            users = filterByCareer(users, career);
        }
        users.forEach(user -> setWorkPlace(user, workPlaceResponseDto,startYear,endYear));
        return workPlaceResponseDto;
    }

    @Override
    public List<CommonRolesResponseDto> getTheMostCommonRoles(String startYear, String endYear, String career, Integer amount) {
        List<User> users = userRepository.findAllByAdmin(false);
        List<CommonRolesResponseDto> commonRolesResponseDto = new ArrayList<>();
        if (career != null) {
            users = filterByCareer(users, career);
        }
        users.forEach(user -> setCommonRoles(user, commonRolesResponseDto,startYear,endYear));
        if(amount == null){
            amount = 10;
        }
        return commonRolesResponseDto.stream().sorted((o1, o2) -> o2.getAmount().compareTo(o1.getAmount())).limit(amount).toList();
    }


    private void setHierarchicalPositions(User user, List<HierarchicalPositionsResponseDto> hierarchicalPositionsResponseDto,
                                          String startYear, String endYear) {

        List<WorkHistory> workHistories = user.getWorkHistories();
        workHistories.sort(Comparator.comparing(WorkHistory::getStartDate));
        if(startYear !=null){
            LocalDate startDate = LocalDate.of(Integer.parseInt(startYear), 1, 1);
            workHistories = filterByStartedDate(workHistories, startDate);
        }
        if(endYear !=null){
            LocalDate endDate = LocalDate.of(Integer.parseInt(endYear), 12, 31);
            workHistories = filterByEndDate(workHistories, endDate);
        }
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
    private List<WorkHistory> filterByStartedDate(List<WorkHistory> workHistories, LocalDate startDate) {
        workHistories.forEach(workHistory -> {
            if(workHistory.getCurrentJob()){
                workHistory.setEndDate(LocalDate.now());
            }
        });
        return workHistories.stream().filter(workHistory -> workHistory.getEndDate().isAfter(startDate)).toList();
    }
    private List<WorkHistory> filterByEndDate(List<WorkHistory> workHistories, LocalDate endDate) {
        return workHistories.stream().filter(workHistory -> workHistory.getStartDate().isBefore(endDate)).toList();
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

    private void setCommonAreas(User user, List<CommonAreasResponseDto> commonAreasResponseDto,
                                String startYear, String endYear) {
        List<WorkHistory> workHistories = user.getWorkHistories();
        if(startYear !=null){
            LocalDate startDate = LocalDate.of(Integer.parseInt(startYear), 1, 1);
            workHistories = filterByStartedDate(workHistories, startDate);
        }
        if(endYear !=null){
            LocalDate endDate = LocalDate.of(Integer.parseInt(endYear), 12, 31);
            workHistories = filterByEndDate(workHistories, endDate);
        }
        if(workHistories.isEmpty()){
            return;
        }
        setCommonAreasPerWorkHistory(workHistories.getLast(), commonAreasResponseDto);
    }

    private void setCommonAreasPerWorkHistory(WorkHistory workHistory, List<CommonAreasResponseDto> commonAreasResponseDto) {
        Optional<CommonAreasResponseDto> commonsRolesResponseDto1 =
                commonAreasResponseDto.stream().filter(commonAreasResponseDto2 ->
                        commonAreasResponseDto2.getJobTitle().equals(workHistory.getJobTitle().getSector())).findFirst();
        if (commonsRolesResponseDto1.isPresent()) {
            commonsRolesResponseDto1.get().setCount(commonsRolesResponseDto1.get().getCount() + 1);
        } else {
            CommonAreasResponseDto commonAreasResponseDto2 = new CommonAreasResponseDto();
            commonAreasResponseDto2.setJobTitle(workHistory.getJobTitle().getSector());
            commonAreasResponseDto2.setCount(1);
            commonAreasResponseDto.add(commonAreasResponseDto2);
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

    private Double getAverageTimeInCompany(User user, String startYear, String endYear) {
        List<WorkHistory> workHistories = user.getWorkHistories();
        if(startYear !=null){
            LocalDate startDate = LocalDate.of(Integer.parseInt(startYear), 1, 1);
            workHistories = filterByStartedDate(workHistories, startDate);
        }
        if(endYear !=null){
            LocalDate endDate = LocalDate.of(Integer.parseInt(endYear), 12, 31);
            workHistories = filterByEndDate(workHistories, endDate);
        }
        if(workHistories.isEmpty()){
            return 0.0;
        }
        workHistories.forEach(workHistory -> {
            if(workHistory.getCurrentJob()){
                workHistory.setEndDate(LocalDate.now());
            }
        });
        return workHistories.stream().mapToLong(workHistory ->
                workHistory.getEndDate().toEpochDay() - workHistory.getStartDate().toEpochDay()).average().orElse(0.0);
    }

    private void setWorkPlace(User user, List<WorkPlaceResponseDto> workPlaceResponseDto,
                              String startYear, String endYear) {
        List<WorkHistory> workHistories = user.getWorkHistories();
        if(startYear !=null){
            LocalDate startDate = LocalDate.of(Integer.parseInt(startYear), 1, 1);
            workHistories = filterByStartedDate(workHistories, startDate);
        }
        if(endYear !=null){
            LocalDate endDate = LocalDate.of(Integer.parseInt(endYear), 12, 31);
            workHistories = filterByEndDate(workHistories, endDate);
        }
        if(workHistories.isEmpty()){
            return;
        }
        WorkHistory workHistory = workHistories.getLast();
        if (workHistory.getEmployerCountry().toString().equals("Argentina")) {
            workPlaceResponseDto.getFirst().setAmount(workPlaceResponseDto.getFirst().getAmount() + 1);
        } else {
            workPlaceResponseDto.getLast().setAmount(workPlaceResponseDto.getLast().getAmount() + 1);
        }
    }

    private void setCommonRoles(User user, List<CommonRolesResponseDto> commonRolesResponseDto,
                                String startYear, String endYear) {
        List<WorkHistory> workHistories = user.getWorkHistories();
        if(startYear !=null){
            LocalDate startDate = LocalDate.of(Integer.parseInt(startYear), 1, 1);
            workHistories = filterByStartedDate(workHistories, startDate);
        }
        if(endYear !=null){
            LocalDate endDate = LocalDate.of(Integer.parseInt(endYear), 12, 31);
            workHistories = filterByEndDate(workHistories, endDate);
        }
        if(workHistories.isEmpty()){
            return;
        }
        setCommonRolesPerWorkHistory(workHistories.getLast(), commonRolesResponseDto);
    }
    private void setCommonRolesPerWorkHistory(WorkHistory workHistory, List<CommonRolesResponseDto> commonRolesResponseDto) {
        Optional<CommonRolesResponseDto> commonsRolesResponseDto1 =
                commonRolesResponseDto.stream().filter(commonRolesResponseDto2 ->
                        commonRolesResponseDto2.getRole().equals(workHistory.getJobTitle().getPosition())).findFirst();
        if (commonsRolesResponseDto1.isPresent()) {
            commonsRolesResponseDto1.get().setAmount(commonsRolesResponseDto1.get().getAmount() + 1);
        } else {
            CommonRolesResponseDto commonRolesResponseDto2 = new CommonRolesResponseDto();
            commonRolesResponseDto2.setRole(workHistory.getJobTitle().getPosition());
            commonRolesResponseDto2.setAmount(1);
            commonRolesResponseDto.add(commonRolesResponseDto2);
        }
    }
}
