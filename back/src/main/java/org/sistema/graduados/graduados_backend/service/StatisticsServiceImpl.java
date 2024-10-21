package org.sistema.graduados.graduados_backend.service;

import lombok.AllArgsConstructor;
import org.sistema.graduados.graduados_backend.dto.statistics.HierarchicalPositionsResponseDto;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.Users.WorkHistory;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.StatisticsService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class StatisticsServiceImpl implements StatisticsService {

    private UserRepository userRepository;


    @Override
    public List<HierarchicalPositionsResponseDto> getHierarchicalPositions(LocalDate startDate, LocalDate endDate) {
        List<User> users = userRepository.findAll();
        List<HierarchicalPositionsResponseDto> hierarchicalPositionsResponseDto = new ArrayList<>();

        users.forEach(user -> setHierarchicalPositions(user, hierarchicalPositionsResponseDto,startDate,endDate));
        return hierarchicalPositionsResponseDto;
    }

    private void setHierarchicalPositions(User user, List<HierarchicalPositionsResponseDto> hierarchicalPositionsResponseDto,
                                          LocalDate startDate, LocalDate endDate) {
        Optional<WorkHistory> workHistory = user.getWorkHistories().stream().filter(workHistory1 -> workHistory1.getStartDate().isAfter(startDate) &&
                workHistory1.getEndDate().isBefore(endDate)).findFirst();
        if (workHistory.isPresent()) {
            Optional<HierarchicalPositionsResponseDto> hierarchicalPositionsResponseDto1 =
                    hierarchicalPositionsResponseDto.stream().filter(hierarchicalPositionsResponseDto2 ->
                            hierarchicalPositionsResponseDto2.getResponsibility().
                                    equals(workHistory.get().getJobTitle().getResponsibilityLevel())).findFirst();
            if (hierarchicalPositionsResponseDto1.isPresent()) {
                hierarchicalPositionsResponseDto1.get().setCount(hierarchicalPositionsResponseDto1.get().getCount() + 1);
            } else {
                HierarchicalPositionsResponseDto hierarchicalPositionsResponseDto2 = new HierarchicalPositionsResponseDto();
                hierarchicalPositionsResponseDto2.setResponsibility(workHistory.get().getJobTitle().getResponsibilityLevel());
                hierarchicalPositionsResponseDto2.setCount(1);
                hierarchicalPositionsResponseDto.add(hierarchicalPositionsResponseDto2);
            }
        }
    }

}
