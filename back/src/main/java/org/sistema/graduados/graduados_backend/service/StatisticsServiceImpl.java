package org.sistema.graduados.graduados_backend.service;

import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.statistics.CommonsAbilitiesResponseDto;
import org.sistema.graduados.graduados_backend.dto.statistics.HierarchicalPositionsResponseDto;
import org.sistema.graduados.graduados_backend.dto.statistics.*;
import org.sistema.graduados.graduados_backend.dto.user.EducationalHistoryDTO;
import org.sistema.graduados.graduados_backend.model.Abilities.Responsibility;
import org.sistema.graduados.graduados_backend.model.Users.EducationalHistory;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.Users.WorkHistory;
import org.sistema.graduados.graduados_backend.model.statistics.UserCompany;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AppConfigService;
import org.sistema.graduados.graduados_backend.service.interfaces.StatisticsService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StatisticsServiceImpl implements StatisticsService {

    private static final Logger log = LoggerFactory.getLogger(StatisticsServiceImpl.class);
    private final UserRepository userRepository;

    private final AppConfigService appConfigService;

    private final UserMapper userMapper;

    private final ModelMapper mapper;

    @Autowired
    public StatisticsServiceImpl(AppConfigService appConfigService,
                                 UserRepository userRepository,
                                 UserMapper userMapper) {
        this.appConfigService = appConfigService;
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.mapper = new ModelMapper();
    }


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
    public List<CommonsAbilitiesResponseDto> getCommonAbilities(String career, Integer amount) {
        var users = getUsersFilteredByCareer(career);

        amount = getAmountOrDefault(amount);

        users.forEach(User::calculateAllAbilities);

        var allAbilities = users.stream().map(User::getAllAbilities).flatMap(Set::stream).toList();

        return getCommonsAbilitiesResponseDto(amount, allAbilities);
    }

    @Override
    public List<CommonsAbilitiesResponseDto> getCommonWorkAbilities(String career, Integer amount, String startYear, String endYear) {
        var users = getUsersFilteredByCareer(career);

        amount = getAmountOrDefault(amount);

        var allAbilities = users.stream().map(x -> x.getWorkAbilities(startYear, endYear)).flatMap(Set::stream).toList();

        return getCommonsAbilitiesResponseDto(amount, allAbilities);
    }

    @Override
    public List<CommonsAbilitiesResponseDto> getCommonAbilitiesUnemployedGraduates(String career, Integer amount) {
        var users = getUsersFilteredByCareer(career);

        users = users.stream().filter(user -> user.getWorkHistories().stream().noneMatch(WorkHistory::getCurrentJob)).toList();

        amount = getAmountOrDefault(amount);

        users.forEach(User::calculateAllAbilities);

        var allAbilities = users.stream().map(User::getAllAbilities).flatMap(Set::stream).toList();

        return getCommonsAbilitiesResponseDto(amount, allAbilities);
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
    public WorkPlaceResponseDto getWorkPlace(String startYear, String endYear, String career) {
        List<User> users = userRepository.findAllByAdmin(false);
        List<WorkPlaceCount> workPlaceCount = new ArrayList<>();

        if (career != null) {
            users = filterByCareer(users, career);
        }

        ArrayList<WorkingAbroadUser> workingAbroadUsers = new ArrayList<>();

        users.forEach(user -> setWorkPlace(user, startYear, endYear, workingAbroadUsers));

        var workingAbroadUsersCount = workingAbroadUsers.size();

        workPlaceCount.add(new WorkPlaceCount("Exterior", workingAbroadUsersCount));
        workPlaceCount.add(new WorkPlaceCount("Argentina", users.size() - workingAbroadUsersCount));

        return new WorkPlaceResponseDto(workPlaceCount, workingAbroadUsers);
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

    @Override
    public List<CommonCompaniesResponseDto> getCommonCompanies(String startYear, String endYear, String career, Integer amount) {
        var users = getUsersFilteredByCareer(career);

        amount = getAmountOrDefault(amount);

        var userCompanies = users.stream().map(user -> user.getUserCompaniesFilteredByYear(startYear, endYear)).flatMap(List::stream).toList();

        List<CommonCompaniesResponseDto> commonCompaniesResponseDto = new ArrayList<>();

        var userCompaniesGroupedByEmployer = userCompanies.stream().collect(Collectors.groupingBy(UserCompany::getCompanyName));

        for (var entry : userCompaniesGroupedByEmployer.entrySet()) {
            var groupedUserCompany = entry.getValue();
            var amountOfTimes = groupedUserCompany.size();
            var timeInCompany = (int) (groupedUserCompany.stream().mapToLong(UserCompany::getTimeInCompany).sum()) / amountOfTimes;

            commonCompaniesResponseDto.add(new CommonCompaniesResponseDto(entry.getKey(), amountOfTimes, timeInCompany));
        }

        return commonCompaniesResponseDto.stream().sorted((o1, o2) -> o2.getCount().compareTo(o1.getCount())).limit(amount).toList();
    }

    @Override
    public List<CommonSectorsPerResponsabilityLevelDto> getMostCommonSectorHierarchicalPosition(String career, Integer amount, String startYear, String endYear) {
        List<User> users = userRepository.findAllByAdmin(false);

        List<CommonSectorsPerResponsabilityLevelDto> commonAreasPerResponsibilityLevelDTOS = new ArrayList<>();

        if (career != null) {
            users = filterByCareer(users, career);
        }

        Integer finalAmount = getAmountOrDefault(amount);

        var works = users.stream().map(x -> x.getWorkHistoriesFilteredByYear(startYear, endYear)).flatMap(List::stream).toList();

        works.stream().collect(Collectors.groupingBy(workHistory -> workHistory.getJobTitle().getResponsibilityLevel().toString()))
                .forEach((responsibilityLevel, workHistories) -> {
                    if(!Objects.equals(responsibilityLevel, Responsibility.Operativo.toString())) {
                        var commonAreasPerResponsibilityLevelDto = new CommonSectorsPerResponsabilityLevelDto(responsibilityLevel);

                        workHistories.stream().collect(Collectors.groupingBy(workHistory -> workHistory.getJobTitle().getSector()))
                                .forEach((sector, workHistoriesBySector) -> {
                                    var commonSectorDto = new CommonSectorDto(sector, workHistoriesBySector.size());
                                    commonAreasPerResponsibilityLevelDto.getMostCommonSector().add(commonSectorDto);
                                });

                        commonAreasPerResponsibilityLevelDto.setMostCommonSector(commonAreasPerResponsibilityLevelDto.getMostCommonSector().stream()
                                .sorted((o1, o2) -> o2.getCount().compareTo(o1.getCount()))
                                .limit(finalAmount)
                                .toList());

                        commonAreasPerResponsibilityLevelDTOS.add(commonAreasPerResponsibilityLevelDto);
                    }
                });

        return commonAreasPerResponsibilityLevelDTOS;
    }

    @Override
    public UsersWithoutWorkResponseDTO getUsersWithoutWork(String career){
        List<User> users = userRepository.findAllByAdmin(false);
        if (career != null) {
            users = filterByCareer(users, career);
        }
        double totalUsers= users.size();
        UsersWithoutWorkResponseDTO usersWithoutWorkResponseDTO = new UsersWithoutWorkResponseDTO();
        users = users.stream().filter(user -> user.getWorkHistories().stream().noneMatch(WorkHistory::getCurrentJob)).toList();

        usersWithoutWorkResponseDTO.setUsersWithoutWork(users.size());

        var averageTimeUnemployed = users.stream().mapToDouble(this::getDaysUnemployedPerUser).average().orElse(0);
        usersWithoutWorkResponseDTO.setAverageDaysUnemployed((int) averageTimeUnemployed);

        double percentage = (users.size()*100)/totalUsers;
        BigDecimal bd = new BigDecimal(Double.toString(percentage));
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        percentage = bd.doubleValue();
        usersWithoutWorkResponseDTO.setPercentage(percentage);

        var usersWithoutWorkList = userMapper.mapToUnemployedUserList(users);

        usersWithoutWorkResponseDTO.setUsersWithoutWorkList(usersWithoutWorkList);

        return usersWithoutWorkResponseDTO;
    }

    @Override
    public DaysToGraduateDTO getDaysToGraduate(String career, String startYear, String endYear, Integer years) {
        List<User> users = userRepository.findAllByAdmin(false);
        if (career != null) {
            users = filterByCareer(users, career);
        }
        users = users.stream().filter(user -> user.getEducationalHistories().stream().anyMatch(history ->
                history.getSchool().equals(appConfigService.getCurrentConfig().getUniversity()) &&
                (startYear == null || history.getEndDate().getYear() >= Integer.parseInt(startYear)) &&
                (endYear == null || history.getEndDate().getYear() <= Integer.parseInt(endYear)))).toList();
        DaysToGraduateDTO daysToGraduateDTO = new DaysToGraduateDTO();
        daysToGraduateDTO.setTotalAverage(
                (int) users.stream().mapToDouble(user -> getDaysToGraduatePerUser(user, startYear, endYear))
                        .average().orElse(0.0));
        this.setDaysToGraduatePerYear(users, daysToGraduateDTO, years, startYear, endYear);
        return daysToGraduateDTO;
    }

    @Override
    public List<GraduatesWithPostGraduateDegreesResponseDTO> getGraduatesWithPostGraduateDegrees(String career) {
        List<User> users = userRepository.findAllByAdmin(false);
        if (career != null) {
            users = filterByCareer(users, career);
        }
        List<GraduatesWithPostGraduateDegreesResponseDTO> graduatesWithPostGraduateDegreesResponseDTOS = new ArrayList<>();
        users.forEach(user -> this.setGraduatesWithPostGraduateDegrees(user, graduatesWithPostGraduateDegreesResponseDTOS));

        return graduatesWithPostGraduateDegreesResponseDTOS;
    }

    @Override
    public FreelancerOrEntrepreneurGraduatesDTO getFreelancerOrEntrepreneurGraduates(String career, String startYear, String endYear) {
        var users = userRepository.findAllByAdmin(false);
        if (career != null) {
            users = filterByCareer(users, career);
        }

        var graduatesGenericStatistics = new ArrayList<GraduatesGenericStatistic>();

        var entrepreneurs = users.stream().filter(x -> x.isEntrepreneur()).toList();
        var entrepreneursSize = entrepreneurs.size();
        graduatesGenericStatistics.add(new GraduatesGenericStatistic("Emprendedor", entrepreneursSize));

        var freelancers = users.stream().filter(x -> x.isFreelancer()).toList();
        var freelancersSize = freelancers.size();
        graduatesGenericStatistics.add(new GraduatesGenericStatistic("Freelancer", freelancersSize));

        graduatesGenericStatistics.add(new GraduatesGenericStatistic("Otros", (users.size() - freelancersSize) - entrepreneursSize));

        var mappedEntrepreneurs = userMapper.mapToWorkingAbroadUserList(entrepreneurs);
        var mappedFreelancers = userMapper.mapToWorkingAbroadUserList(freelancers);

        return new FreelancerOrEntrepreneurGraduatesDTO(graduatesGenericStatistics, mappedEntrepreneurs, mappedFreelancers);
    }

    @Override
    public AverageToGetFirstJobResponseDTO getAverageToGetFirstJob(String career, String startYear, String endYear,
                                                                   Integer years) {
        List<User> users = userRepository.findAllByAdmin(false);
        if (career != null) {
            users = filterByCareer(users, career);
        }
        AverageToGetFirstJobResponseDTO averageToGetFirstJobResponseDTO = new AverageToGetFirstJobResponseDTO();

        users = users.stream().filter(user -> isFirstJob(user, startYear, endYear)).toList();
        this.setAverageToGetFirstJobPerYear(users, averageToGetFirstJobResponseDTO, years, startYear, endYear);
        averageToGetFirstJobResponseDTO.setTotalAverage(
                (int) users.stream().mapToDouble(user->this.getDaysToGetFirstJob(user,null)).average()
                        .orElse(0.0));

        return averageToGetFirstJobResponseDTO;
    }

    @Override
    public List<FirstJobCommonCompaniesResponseDTO> getTopFirstJobCommonCompanies(String career,String startYear,
                                                                                  String endYear, Integer amount){
        List<User> users = userRepository.findAllByAdmin(false);
        if (career != null) {
            users = filterByCareer(users, career);
        }
        double totalUsers = users.size();
        List<FirstJobCommonCompaniesResponseDTO> firstJobCommonCompaniesResponseDTOS = new ArrayList<>();
        List<String> companies = new ArrayList<>();
        users.forEach(user -> {
            String company = this.setFirstJobCompany(user, startYear, endYear);
            if (company != null) {
                companies.add(company);
            }
        });
        HashMap<String,Integer> companiesCount = new HashMap<>();
        companies.forEach(company -> companiesCount.merge(company, 1, Integer::sum));
        companiesCount.forEach((company,amountC)-> {
            FirstJobCommonCompaniesResponseDTO firstJobCommonCompaniesResponseDTO = new FirstJobCommonCompaniesResponseDTO();
            firstJobCommonCompaniesResponseDTO.setCompanyName(company);
            firstJobCommonCompaniesResponseDTO.setAmount(amountC);
            firstJobCommonCompaniesResponseDTO.setPercentage( amountC*100/totalUsers);
            // Redondear el valor a 2 decimales
            BigDecimal bd = new BigDecimal(Double.toString( firstJobCommonCompaniesResponseDTO.getPercentage()));
            bd = bd.setScale(2, RoundingMode.HALF_UP);
            firstJobCommonCompaniesResponseDTO.setPercentage(bd.doubleValue());
            firstJobCommonCompaniesResponseDTOS.add(firstJobCommonCompaniesResponseDTO);
        });
        if(amount == null){
            amount = 10;
        }
        return firstJobCommonCompaniesResponseDTOS.stream().sorted((o1, o2) -> o2.getAmount().compareTo(o1.getAmount())).limit(amount).toList();
    }

    @Override
    public List<FirstJobCommonJobTitleResponseDTO> getTopFirstJobCommonJobTitles(String career,String startYear,
                                                                                 String endYear, Integer amount){
        List<User> users = userRepository.findAllByAdmin(false);
        if (career != null) {
            users = filterByCareer(users, career);
        }
        double totalUsers = users.size();
        List<FirstJobCommonJobTitleResponseDTO> firstJobCommonJobTitles = new ArrayList<>();
        List<String> jobTitles = new ArrayList<>();
        users.forEach(user -> {
            String jobTitle = this.setFirstJobTitle(user, startYear, endYear);
            if (jobTitle != null) {
                jobTitles.add(jobTitle);
            }
        });
        HashMap<String,Integer> jobTitlesCount = new HashMap<>();
        jobTitles.forEach(company -> jobTitlesCount.merge(company, 1, Integer::sum));
        jobTitlesCount.forEach((jobTitle,amountC)-> {
            FirstJobCommonJobTitleResponseDTO firstJobCommonJobTitle = new FirstJobCommonJobTitleResponseDTO();
            firstJobCommonJobTitle.setJobTitle(jobTitle);
            firstJobCommonJobTitle.setAmount(amountC);
            firstJobCommonJobTitle.setPercentage( amountC*100/totalUsers);
            // Redondear el valor a 2 decimales
            BigDecimal bd = new BigDecimal(Double.toString( firstJobCommonJobTitle.getPercentage()));
            bd = bd.setScale(2, RoundingMode.HALF_UP);
            firstJobCommonJobTitle.setPercentage(bd.doubleValue());
            firstJobCommonJobTitles.add(firstJobCommonJobTitle);
        });
        if(amount == null){
            amount = 10;
        }
        return firstJobCommonJobTitles.stream().sorted((o1, o2) -> o2.getAmount().compareTo(o1.getAmount())).limit(amount).toList();
    }

    @Override
    public List<GraduateWithAptitudeResponseDTO> getGraduatesWithAptitudes(List<String> aptitudes,String career){
        List<User> users = userRepository.findAllByAdmin(false);
        if (career != null) {
            users = filterByCareer(users, career);
        }
        double totalUsers = users.size();
        List<GraduateWithAptitudeResponseDTO> graduateWithAptitudeResponseDTOS = new ArrayList<>();
        List<User> finalUsers = users;
        aptitudes.forEach(aptitude->setGraduateWithAptitude(finalUsers,aptitude,totalUsers,graduateWithAptitudeResponseDTOS));
        return graduateWithAptitudeResponseDTOS;
    }

    @Override
    public List<GraduateInCompanyResponseDTO> getGraduatesInCompanies(List<String> companies,String career){
        List<User> users = userRepository.findAllByAdmin(false);
        if (career != null) {
            users = filterByCareer(users, career);
        }
        double totalUsers = users.size();
        List<GraduateInCompanyResponseDTO> graduateInCompanyResponseDTOS = new ArrayList<>();
        List<User> finalUsers = users;
        companies.forEach(company->setGraduatesInCompany(finalUsers,company,totalUsers,graduateInCompanyResponseDTOS));
        return graduateInCompanyResponseDTOS;
    }

    @Override
    public List<GraduateInJobTitleResponseDTO> getGraduatesInJobTitles(List<String> jobTitles,String career){
        List<User> users = userRepository.findAllByAdmin(false);
        if (career != null) {
            users = filterByCareer(users, career);
        }
        double totalUsers = users.size();
        List<GraduateInJobTitleResponseDTO> graduateInJobTitles = new ArrayList<>();
        List<User> finalUsers = users;
        jobTitles.forEach(jobTitle->setGraduatesInJobTitle(finalUsers,jobTitle,totalUsers,graduateInJobTitles));
        return graduateInJobTitles;
    }

    private void setGraduatesInJobTitle(List<User> users, String jobTitle, double totalUsers,
                                        List<GraduateInJobTitleResponseDTO> graduateInJobTitles) {
        List<User> usersWithJobTitle = users.stream().filter(user -> user.getWorkHistories().stream().anyMatch(
                workHistory -> workHistory.getJobTitle().getPosition().equals(jobTitle))).toList();
        GraduateInJobTitleResponseDTO graduateInJobTitleResponseDTO = new GraduateInJobTitleResponseDTO();
        graduateInJobTitleResponseDTO.setJobTitle(jobTitle);
        graduateInJobTitleResponseDTO.setAmount(usersWithJobTitle.size());
        graduateInJobTitleResponseDTO.setPercentage(usersWithJobTitle.size()*100/totalUsers);
        // Redondear el valor a 2 decimales
        BigDecimal bd = new BigDecimal(Double.toString(graduateInJobTitleResponseDTO.getPercentage()));
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        graduateInJobTitleResponseDTO.setPercentage(bd.doubleValue());
        graduateInJobTitles.add(graduateInJobTitleResponseDTO);
    }

    private void setHierarchicalPositions(User user,
                                          List<HierarchicalPositionsResponseDto> hierarchicalPositionsResponseDto,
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

    private void setHierarchicalPositionsPerWorkHistory(WorkHistory workHistory, List<HierarchicalPositionsResponseDto>
            hierarchicalPositionsResponseDto) {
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
        List<WorkHistory> workHistories = user.getWorkHistoriesFilteredByYear(startYear, endYear);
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
        var workHistories = user.getWorkHistoriesFilteredByYear(startYear, endYear);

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

    private void setWorkPlace(User user, String startYear, String endYear, ArrayList<WorkingAbroadUser> workingAbroadUsers) {
        var workHistories = user.getWorkHistoriesFilteredByYear(startYear, endYear);

        if(workHistories.isEmpty()){
            return;
        }
        WorkHistory workHistory = workHistories.getLast();

        if (!workHistory.getEmployerCountry().toString().equals("Argentina")) {
            workingAbroadUsers.add(new WorkingAbroadUser(user.getFirstName(),
                    user.getLastName(),
                    workHistory.getEmployerCountry().toString(),
                    user.getPhone(),
                    user.getEmail(),
                    workHistory.getEmployerName()));
        }
    }

    private void setCommonRoles(User user, List<CommonRolesResponseDto> commonRolesResponseDto,
                                String startYear, String endYear) {
        var workHistories = user.getWorkHistoriesFilteredByYear(startYear, endYear);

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

    private List<User> getUsersFilteredByCareer(String career) {
        List<User> users = userRepository.findAllByAdmin(false);

        if (career != null) {
            users = filterByCareer(users, career);
        }

        return users;
    }

    private Integer getAmountOrDefault(Integer amount) {
        return amount == null ? 10 : amount;
    }

    private void setDaysToGraduatePerYear(List<User> users, DaysToGraduateDTO daysToGraduateDTO, Integer years,
                                          String startYear, String endYear) {
        String university = appConfigService.getCurrentConfig().getUniversity();
        List<DaysToGraduatePerYearDTO> daysToGraduatePerYearDTOS = new ArrayList<>();
        int currentYear = endYear == null ? LocalDate.now().getYear() : Integer.parseInt(endYear);
        var startYearNumber = startYear == null ? 0 : Integer.parseInt(startYear);
        for (int i = 0; i < years && currentYear - i >= startYearNumber; i++) {
            int year = currentYear - i;
            List<User> usersPerYear = users.stream().filter(user -> user.getEducationalHistories().stream().anyMatch(
                    educationalHistory -> educationalHistory.getSchool().equals(university) && educationalHistory.getEndDate().getYear() == year)).toList();
            double average = usersPerYear.stream().mapToDouble(user -> getDaysToGraduatePerUser(user, startYear, endYear)).average().orElse(0.0);
            DaysToGraduatePerYearDTO daysToGraduatePerYearDTO = new DaysToGraduatePerYearDTO();
            daysToGraduatePerYearDTO.setYear(year);
            daysToGraduatePerYearDTO.setAverageDays((int) average);
            daysToGraduatePerYearDTOS.add(daysToGraduatePerYearDTO);
        }
        daysToGraduateDTO.setDaysToGraduatePerYears(daysToGraduatePerYearDTOS);
    }

    private Double getDaysToGraduatePerUser(User user, String startYear, String endYear) {
        String university = appConfigService.getCurrentConfig().getUniversity();

        var histories = user.getEducationalHistories();
        if (startYear != null) histories = histories.stream().filter(history -> history.getEndDate().getYear() >= Integer.parseInt(startYear)).toList();
        if (endYear != null) histories = histories.stream().filter(history -> history.getEndDate().getYear() <= Integer.parseInt(endYear)).toList();

        Optional<EducationalHistory> educationalHistory = histories.stream().filter(
                educationalHistory1 -> educationalHistory1.getSchool().equals(university)).findFirst();
        return educationalHistory.map(history ->
                (double) (history.getEndDate().toEpochDay() - history.getStartDate().toEpochDay())).orElse(0.0);
    }

    private void setGraduatesWithPostGraduateDegrees(User user, List<GraduatesWithPostGraduateDegreesResponseDTO>
            graduatesWithPostGraduateDegreesResponseDTOS) {
        Optional<EducationalHistory> educationalHistory = user.getEducationalHistories().stream()
                .filter(educationalHistory1 -> educationalHistory1.getDegree().equals("Posgrado")).findFirst();
        if (educationalHistory.isEmpty()) {
            return;
        }
        GraduatesWithPostGraduateDegreesResponseDTO graduatesWithPostGraduateDegreesResponseDTO =
                new GraduatesWithPostGraduateDegreesResponseDTO();
        graduatesWithPostGraduateDegreesResponseDTO.setEducationalHistory(
                mapper.map(educationalHistory.get(), EducationalHistoryDTO.class));
        graduatesWithPostGraduateDegreesResponseDTO.setWorkingAbroadUser(
                new WorkingAbroadUser(user.getFirstName(), user.getLastName(),
                        user.getWorkHistories().getLast().getEmployerCountry().toString(),
                        user.getPhone(), user.getEmail(),
                        user.getWorkHistories().getLast().getEmployerName()));
        graduatesWithPostGraduateDegreesResponseDTOS.add(graduatesWithPostGraduateDegreesResponseDTO);
    }

    private void setAverageToGetFirstJobPerYear(List<User> users,
                                                AverageToGetFirstJobResponseDTO averageToGetFirstJobResponseDTO,
                                                Integer years, String startYear, String endYear) {
        List<AverageToGetFirstJobPerYearDTO> averageToGetFirstJobPerYearDTOS = new ArrayList<>();
        int currentYear = endYear == null ? LocalDate.now().getYear() : Integer.parseInt(endYear);
        var startYearNumber = startYear == null ? 0 : Integer.parseInt(startYear);
        for (int i = 0; i < years && currentYear - i >= startYearNumber; i++) {
            int year = currentYear - i;
            var thisYearUsers = users.stream().filter(user -> user.getWorkHistories().stream().min(
                    Comparator.comparing((WorkHistory::getStartDate))).orElseThrow().getStartDate().getYear() == year);
            double average = thisYearUsers.mapToDouble(user->this.getDaysToGetFirstJob(user,year)).average()
                    .orElse(0.0);
            AverageToGetFirstJobPerYearDTO averageToGetFirstJobPerYearDTO = new AverageToGetFirstJobPerYearDTO();
            averageToGetFirstJobPerYearDTO.setYear(year);
            averageToGetFirstJobPerYearDTO.setAverageDays((int) average);
            averageToGetFirstJobPerYearDTOS.add(averageToGetFirstJobPerYearDTO);
        }
        averageToGetFirstJobResponseDTO.setAverageToGetFirstJobPerYears(averageToGetFirstJobPerYearDTOS);
    }

    private Double getDaysToGetFirstJob(User user,Integer year){
        List<WorkHistory> workHistories = user.getWorkHistories();
        workHistories.sort(Comparator.comparing(WorkHistory::getStartDate));
        Optional<EducationalHistory> educationalHistory = user.getEducationalHistories().stream().filter(
                educationalHistory1 -> educationalHistory1.getSchool().equals(appConfigService.getCurrentConfig().getUniversity())).findFirst();
        if(educationalHistory.isEmpty()){
            return 0.0;
        }
        Optional<WorkHistory> workHistory =workHistories.stream().filter(workHistory1 -> workHistory1.getStartDate().isAfter(educationalHistory.get().getStartDate())).findFirst();
        if(year!=null && workHistory.isPresent() && workHistory.get().getStartDate().getYear() != year){
            return 0.0;
        }
        return workHistory.map(history -> (double) (history.getStartDate().toEpochDay() - educationalHistory.get().getStartDate().toEpochDay())).orElse(0.0);
    }

    private Boolean isFirstJob(User user, String startYear, String endYear){
        var workHistories = user.getWorkHistoriesFilteredByYear(startYear, endYear);
        Optional<EducationalHistory> educationalHistory = user.getEducationalHistories().stream().filter(
                educationalHistory1 -> educationalHistory1.getSchool().equals(appConfigService.getCurrentConfig().getUniversity())).findFirst();
        return educationalHistory.filter(history ->
                        workHistories.stream().noneMatch(workHistory1 -> workHistory1.getStartDate().isBefore(history.getStartDate())) &&
                                workHistories.stream().anyMatch(workHistory2 -> workHistory2.getStartDate().isAfter(history.getStartDate())))
                .isPresent();
    }

    private Double getDaysUnemployedPerUser(User user) {
        if (user.getWorkHistories().size() == 1) return (double) LocalDate.now().toEpochDay() - user.getWorkHistories().getFirst().getEndDate().toEpochDay();

        var unemployedDays = user.getWorkHistories().stream().map(work -> (int) (LocalDate.now().toEpochDay() - work.getEndDate().toEpochDay()));
        return (double)(unemployedDays.min((q1, q2) -> (int) (q1 - q2)).orElse(0));
    }

    private String setFirstJobCompany(User user,String startYear,String endYear) {
        List<WorkHistory> workHistories = user.getWorkHistoriesFilteredByYear(startYear, endYear);
        if(workHistories.isEmpty()){
            return null;
        }
        return workHistories.getFirst().getEmployerName();
    }

    private String setFirstJobTitle(User user,String startYear,String endYear) {
        List<WorkHistory> workHistories = user.getWorkHistoriesFilteredByYear(startYear, endYear);
        if(workHistories.isEmpty()){
            return null;
        }

        return workHistories.getFirst().getJobTitleName();
    }

    private void setGraduateWithAptitude(List<User> users,String aptitude,double totalUsers,
                                         List<GraduateWithAptitudeResponseDTO> graduateWithAptitudeResponseDTOS){
        GraduateWithAptitudeResponseDTO graduateWithAptitude = new GraduateWithAptitudeResponseDTO();
        graduateWithAptitude.setAptitude(aptitude);
        graduateWithAptitude.setAmount(this.getUsersWithAptitude(users,aptitude));
        graduateWithAptitude.setPercentage(graduateWithAptitude.getAmount()*100/totalUsers);
        // Redondear el valor a 2 decimales
        BigDecimal bd = new BigDecimal(Double.toString( graduateWithAptitude.getPercentage()));
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        graduateWithAptitude.setPercentage(bd.doubleValue());
        graduateWithAptitudeResponseDTOS.add(graduateWithAptitude);
    }
    private Integer getUsersWithAptitude(List<User> users,String aptitude){
        return users.stream().filter(user -> getUserWithAptitude(user,aptitude)).toList().size();
    }
    private Boolean getUserWithAptitude(User user,String aptitude){
        Boolean aptitudeInEdu= user.getEducationalHistories().stream().anyMatch(educationalHistory ->
                educationalHistory.getAbilities().stream().anyMatch(ability -> ability.getAbility().equals(aptitude)));
        Boolean aptitudeInWork= user.getWorkHistories().stream().anyMatch(workHistory -> workHistory.getAbilities()
                .stream().anyMatch(ability -> ability.getAbility().equals(aptitude)));
        Boolean aptitudeInAll= user.getAllAbilities().stream().anyMatch(ability -> ability.equals(aptitude));

        return aptitudeInEdu || aptitudeInWork || aptitudeInAll;
    }


    private void setGraduatesInCompany(List<User> users, String company, double totalUsers,
                                       List<GraduateInCompanyResponseDTO> graduateInCompanyResponseDTOS) {
        List<User> usersInCompany = users.stream().filter(user -> user.getWorkHistories().stream().anyMatch(workHistory -> workHistory.getEmployerName().equals(company))).toList();
        GraduateInCompanyResponseDTO graduateInCompany = new GraduateInCompanyResponseDTO();
        double percentage = (usersInCompany.size()*100)/totalUsers;
        BigDecimal bd = new BigDecimal(Double.toString(percentage));
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        percentage = bd.doubleValue();
        graduateInCompany.setCompanyName(company);
        graduateInCompany.setPercentage(percentage);
        graduateInCompany.setAmount(usersInCompany.size());
        graduateInCompanyResponseDTOS.add(graduateInCompany);
    }

}
