import StatisticsHeader from '../StatisticsHeader'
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
        </div>
    )
}

export default StatisticsTendenciesPage
