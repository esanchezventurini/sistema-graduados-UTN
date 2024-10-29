import StatisticsHeader from '../StatisticsHeader'
import UnemployedGraduates from './UnemployedGraduates'

const StatisticsImprovementAreasPage = () => {
    /*
    Buscador de presencia de aptitudes. FALTA
    Buscador de presencia de empresas. FALTA
    Cantidad y porcentaje de graduados sin empleo actual. LISTO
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
        </div>
    )
}

export default StatisticsImprovementAreasPage
