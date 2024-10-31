package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class FreelancerOrEntrepreneurGraduatesDTO {
    private List<GraduatesGenericStatistic> freelancerOrEntrepreneurGraduates;
    private List<WorkingAbroadUser> freelancerGraduates;
    private List<WorkingAbroadUser> entrepreneurGraduates;

    public FreelancerOrEntrepreneurGraduatesDTO(List<GraduatesGenericStatistic> freelancerOrEntrepreneurGraduates,
                                                List<WorkingAbroadUser> freelancerGraduates,
                                                List<WorkingAbroadUser> entrepreneurGraduates) {
        this.freelancerOrEntrepreneurGraduates = freelancerOrEntrepreneurGraduates;
        this.freelancerGraduates = freelancerGraduates;
        this.entrepreneurGraduates = entrepreneurGraduates;
    }
}
