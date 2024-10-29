import StatisticsHeader from '../StatisticsHeader'
import CommonAbilities from '../successAreas/CommonAbilities'
import CommonAreas from '../successAreas/CommonAreas'
import CommonAreasByHierarchy from '../successAreas/CommonAreasByHierarchy'
import CommonCompanies from '../successAreas/CommonCompanies'
import WorkAbilities from '../successAreas/WorkAbilities'

const StatisticsAcademicPage = () => {
    /*
    Listado de todos los graduados que hicieron posgrados o estudios avanzados (con la info sobre esos estudios). FALTA
    Tiempo promedio para graduarse de la carrera. FALTA
    Ranking de primeros empleos mas comunes (¿uno de jobtitles y otro de empresas?). FALTA
    Tiempo promedio transcurrido desde el inicio de la carrera hasta conseguir el primer empleo. FALTA
    */
    return (
        <div className="w-full flex flex-col gap-6">
            <StatisticsHeader category="Formación académica" />
            <div className="grid grid-cols-3 gap-8">
                <div className="col-span-1">
                    <CommonAreas type="pie" />
                </div>
                <div className="col-span-2">
                    <CommonAreas type="bar" />
                </div>
            </div>
            <div className="grid grid-cols-2 gap-8">
                <div className="col-span-1">
                    <CommonAbilities />
                </div>
                <div className="col-span-1">
                    <WorkAbilities />
                </div>
            </div>
            <div className="grid grid-cols-3 gap-8">
                <div className="col-span-2">
                    <CommonCompanies type="count" />
                </div>
                <div className="col-span-1">
                    <CommonCompanies type="time" />
                </div>
            </div>
            <CommonAreasByHierarchy />
        </div>
    )
}

export default StatisticsAcademicPage
