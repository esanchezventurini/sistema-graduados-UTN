package org.sistema.graduados.graduados_backend.service;

import lombok.AllArgsConstructor;
import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.sistema.graduados.graduados_backend.model.Abilities.Area;
import org.sistema.graduados.graduados_backend.repository.interfaces.AbilityRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AbilitiesService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
@Profile("!test")
@AllArgsConstructor
public class AbilitiesServiceImpl implements AbilitiesService {

    private AbilityRepository abilityRepository;

    private final RedisSearcherImpl redisSearcher;

    @Override
    public void readAndSaveAbilitiesFromExcel() throws IOException {
        InputStream excelFile = getClass().getResourceAsStream("/aptitudes.xlsx");
        assert excelFile != null;
        Workbook workbook = new XSSFWorkbook(excelFile);
        Sheet sheet = workbook.getSheetAt(2); // Read the third sheet

        List<Ability> abilities = new ArrayList<>();
        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // Skip header row
            if(row.getCell(0)==null || row.getCell(0).getStringCellValue().isEmpty()){
                break;
            }

            Ability ability = new Ability();
            ability.setArea(mapArea(row.getCell(0).getStringCellValue()));
            ability.setAbility(row.getCell(1).getStringCellValue());
            abilities.add(ability);
        }

        workbook.close();
        abilityRepository.saveAll(abilities);
    }

    @Override
    public void deleteAllAbilities() {
        abilityRepository.deleteAll();
    }

    @Override
    public Boolean abilityExist(String abilityName){
        return abilityRepository.findByAbility(abilityName).isPresent();
    }

    @Override
    public void addAbility(String ability) {
        if(this.abilityExist(ability)){
            return;
        }
        Ability newAbility = new Ability();
        newAbility.setAbility(ability);
        newAbility.setArea(Area.Otros);
        abilityRepository.save(newAbility);
        redisSearcher.updateSetToRedisAbilities();
    }

    private Area mapArea(String area) {
        return switch (area) {
            case "Agricultura y Medio Ambiente" -> Area.AgriculturaYMedioAmbiente;
            case "Arte y Cultura" -> Area.ArteYCultura;
            case "Automoción e Industria Automotriz" -> Area.AutomocionEIndustriaAutomotriz;
            case "Ciencias y Tecnología" -> Area.CienciasYTecnologia;
            case "Construcción e Infraestructura" -> Area.ConstruccionEInfraestructura;
            case "Derecho y Cumplimiento Normativo" -> Area.DerechoYCumplimientoNormativo;
            case "Diseño y Creatividad" -> Area.DisenioYCreatividad;
            case "Educación y Capacitación" -> Area.EducacionYCapacitacion;
            case "Emprendimiento y Gestión Empresarial" -> Area.EmprendimientoYGestionEmpresarial;
            case "Finanzas y Contabilidad" -> Area.FinanzasYContabilidad;
            case "Habilidades Blandas (Soft Skills)" -> Area.SoftSkills;
            case "Hospitalidad y Turismo" -> Area.HospitalidadYTurismo;
            case "Ingeniería" -> Area.Ingenieria;
            case "Logística y Operaciones" -> Area.LogisticaYOperaciones;
            case "Marketing y Ventas" -> Area.MarketingYVentas;
            case "Medios y Comunicación" -> Area.MediosYComunicacion;
            case "Recursos Humanos" -> Area.RecursosHumanos;
            case "Salud y Medicina" -> Area.SaludYMedicina;
            case "Tecnología de la Información (IT)" -> Area.TecnologiaDeLaInformacion;
            case "Idiomas" -> Area.Idiomas;
            case "Nuevas PO" -> Area.NuevasPo;
            default -> null;
        };
    }

}