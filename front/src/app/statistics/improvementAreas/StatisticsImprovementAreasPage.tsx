import StatisticsHeader from '../StatisticsHeader'
import CompareAbilities from './CompareAbilities'
import CompareCompanies from './CompareCompanies'
import CompareJobTitles from './CompareJobTitles'
import UnemployedGraduates from './UnemployedGraduates'

const StatisticsImprovementAreasPage = () => {
    /*
    Cantidad y porcentaje de graduados sin empleo actual. LISTO
    Buscador de presencia de aptitudes. FALTA
    Buscador de presencia de empresas. FALTA
    (OPCIONAL) Buscador de presencia de jobTitles. FALTA
    */
    return (
        <div className="w-full flex flex-col gap-6">
            <StatisticsHeader category="Areas de mejora" />
            <div className="grid grid-cols-2 gap-8">
                <div className="col-span-1">
                    <UnemployedGraduates />
                </div>
                <div className="col-span-1">
                    <UnemployedGraduates chart />
                </div>
            </div>
            <CompareAbilities />
            <CompareCompanies />
            <CompareJobTitles />
        </div>
    )
}

export default StatisticsImprovementAreasPage
