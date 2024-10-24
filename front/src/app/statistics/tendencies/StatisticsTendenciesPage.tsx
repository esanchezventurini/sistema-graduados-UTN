import StatisticsHeader from '../StatisticsHeader'
import CommonRoles from './CommonRoles'
import DaysToReachHierarchicalPosition from './DaysToReachHierarchicalPosition'
import HierarchicalPositions from './HierarchicalPositions'
import TendenciesNumericInfo from './TendenciesNumericInfo'

const StatisticsTendenciesPage = () => {
    /*
    Distribución de los cargos/roles actuales de los graduados. LISTO
    Porcentaje de graduados en puestos jerárquicos (líder, manager, gerente). LISTO
    Tiempo medio para llegar al puesto jerárquico. LISTO
    Tiempo medio de permanencia en un trabajo. LISTO
    Lugar de trabajo (Argentina o el exterior). LISTO
    Cantidad de graduados que deciden ser emprendedores o freelance. (FALTA, VA AL COMPONENTE TENDENCIES NUMERIC INFO)
    */
    return (
        <div className="w-full flex flex-col gap-6">
            <StatisticsHeader category="Tendencias" />
            <div className="grid grid-cols-2 gap-8">
                <div className="col-span-1">
                    <CommonRoles type="bar" />
                </div>
                <div className="col-span-1">
                    <CommonRoles type="pie" />
                </div>
            </div>
            <div className="grid grid-cols-3 gap-8">
                <div className="col-span-1">
                    <HierarchicalPositions type="pie" />
                </div>
                <div className="col-span-2">
                    <HierarchicalPositions type="bar" />
                </div>
            </div>
            <div className="grid grid-cols-3 gap-8">
                <div className="col-span-2">
                    <DaysToReachHierarchicalPosition />
                </div>
                <div className="col-span-1 h-full">
                    <TendenciesNumericInfo />
                </div>
            </div>
        </div>
    )
}

export default StatisticsTendenciesPage
