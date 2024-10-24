import CustomPaper from '../../../containers/Paper'
import StatisticsHeader from '../StatisticsHeader'
import DaysToReachHierarchicalPosition from './DaysToReachHierarchicalPosition'
import CommonRoles from './CommonRoles'
import HierarchicalPositions from './HierarchicalPositions'

const StatisticsTendenciesPage = () => {
    return (
        <div className="w-full flex flex-col gap-6">
            <StatisticsHeader category="Tendencias" />
            <div className="grid grid-cols-3 gap-8">
                <div className="col-span-2">
                    <HierarchicalPositions type="bar" />
                </div>
                <div className="col-span-1">
                    <HierarchicalPositions type="pie" />
                </div>
            </div>
            <div className="grid grid-cols-3 gap-8">
                <div className="col-span-1 h-full">
                    <CustomPaper className="h-full flex items-center justify-center">
                        Acá podemos poner algo chiquito
                    </CustomPaper>
                </div>
                <div className="col-span-2">
                    <DaysToReachHierarchicalPosition />
                </div>
            </div>
            <div className="grid grid-cols-3 gap-8">
                <div className="col-span-2">
                    <CommonRoles />
                </div>
            </div>
        </div>
    )
}

export default StatisticsTendenciesPage
