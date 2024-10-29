import StatisticsHeader from '../StatisticsHeader'
import AcademicTimeChart from './AcademicTimeChart'

const StatisticsAcademicPage = () => {
    /*
    Listado de todos los graduados que hicieron posgrados o estudios avanzados (con la info sobre esos estudios). FALTA
    Tiempo promedio para graduarse de la carrera. LISTO
    Ranking de primeros empleos mas comunes (¿uno de jobtitles y otro de empresas?). FALTA
    Tiempo promedio transcurrido desde el inicio de la carrera hasta conseguir el primer empleo. LISTO
    */
    return (
        <div className="w-full flex flex-col gap-6">
            <StatisticsHeader category="Formación académica" />
            <AcademicTimeChart />
        </div>
    )
}

export default StatisticsAcademicPage
