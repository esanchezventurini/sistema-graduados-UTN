import StatisticsHeader from '../StatisticsHeader'
import CompareAbilities from './CompareAbilities'
import CompareCompanies from './CompareCompanies'
import CompareJobTitles from './CompareJobTitles'
import UnemployedGraduates from './UnemployedGraduates'

const StatisticsImprovementAreasPage = () => {
    return (
        <div className="w-full flex flex-col gap-6">
            <StatisticsHeader category="Areas de mejora" />
            <div className="grid grid-cols-5 gap-8">
                <div className="col-span-2">
                    <UnemployedGraduates />
                </div>
                <div className="col-span-3">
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
