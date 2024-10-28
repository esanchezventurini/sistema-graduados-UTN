import CustomPaper from '../../../containers/Paper'
import AccessTimeIcon from '@mui/icons-material/AccessTime'
import PlaceOutlinedIcon from '@mui/icons-material/PlaceOutlined'
import LightbulbOutlinedIcon from '@mui/icons-material/LightbulbOutlined'
import { useContext, useEffect, useState } from 'react'
import { CircularProgress } from '@mui/material'
import { StatisticsContext } from '../../../context/StatisticsContext'
import StatisticsService from '../../../services/StatisticsService'
import { formatDaysToYearsAndMonths } from '../../../helpers/utils'
import CustomIconButton from '../../../components/IconButton'
import DownloadIcon from '@mui/icons-material/Download'
import { PDFDownloadLink } from '@react-pdf/renderer'
import TendenciesNumericInfoPDF from './TendenciesNumericInfoPDF'

interface WorkPlaceCountType {
    employerCountry: string
    amount: number
}

export interface WorkingAbroadUserType {
    firstName: string
    lastName: string
    country: string
    phone: string
    email: string
    currentEmployer: string
}

const TendenciesNumericInfo = () => {
    const { startDate, endDate, carreer } = useContext(StatisticsContext)
    const [averageTime, setAverageTime] = useState<number>()
    const [freelance, setFreelance] = useState<number | undefined>(0)
    const [placeInfo, setPlaceInfo] = useState<WorkPlaceCountType[]>()
    const [abroadusers, setAbroadusers] = useState<WorkingAbroadUserType[]>()

    useEffect(() => {
        const service = new StatisticsService()
        service.getAverageTimeInCompany(carreer, startDate, endDate).then((response) => {
            if (response.status !== 200) return
            setAverageTime(response.data)
        })
        service.getWorkPlacePercentage(carreer, startDate, endDate).then((response) => {
            if (response.status !== 200) return
            setPlaceInfo(response.data.workPlaceCount)
            setAbroadusers(response.data.workingAbroadUsers)
        })
    }, [carreer, startDate, endDate])

    const downloadReport = () => {
        console.log(abroadusers)
    }

    return (
        <CustomPaper className="h-full flex flex-col gap-1 text-primary">
            <div className="flex justify-center gap-2 font-semibold text-2xl">
                Otros datos
                {abroadusers && (
                    <PDFDownloadLink
                        document={
                            <TendenciesNumericInfoPDF
                                abroadUsers={abroadusers}
                                freelanceUsers={abroadusers}
                            />
                        }
                        fileName="Reporte_Graduados_Particulares.pdf"
                    >
                        <CustomIconButton
                            icon={<DownloadIcon />}
                            className="-mt-[2px]"
                            onClick={() => downloadReport()}
                        />
                    </PDFDownloadLink>
                )}
            </div>
            {averageTime && placeInfo && freelance !== undefined ? (
                <div className="flex flex-col justify-around h-full">
                    <div className="flex flex-col gap-1">
                        <span className="text-secondary text-lg flex items-center gap-1">
                            <AccessTimeIcon />
                            Tiempo medio de permanencia en un empleo:
                        </span>
                        <span className="text-lg font-semibold">
                            {formatDaysToYearsAndMonths(averageTime)}
                        </span>
                    </div>
                    <div className="flex flex-col gap-1">
                        <span className="text-secondary text-lg flex items-center gap-1">
                            <PlaceOutlinedIcon />
                            Lugar de trabajo (Argentina o el exterior):
                        </span>
                        <span className="text-lg font-semibold">
                            Empleos en Argentina:{' '}
                            {placeInfo.find((info) => info.employerCountry === 'Argentina')
                                ?.amount ?? 0}
                            <br />
                            Empleos en el exterior:{' '}
                            {placeInfo.find((info) => info.employerCountry === 'Exterior')
                                ?.amount ?? 0}
                        </span>
                    </div>
                    <div className="flex flex-col gap-1">
                        <span className="text-secondary text-lg flex items-center gap-1">
                            <LightbulbOutlinedIcon className="text-secondary" />
                            Graduados emprendedores o freelance:
                        </span>
                        <span className="text-lg font-semibold">
                            {freelance} graduados son emprendedores o freelance
                        </span>
                    </div>
                </div>
            ) : (
                <div className="w-full h-full flex justify-center items-center">
                    <CircularProgress
                        className="m-5 text-primary"
                        size={64}
                    />
                </div>
            )}
        </CustomPaper>
    )
}

export default TendenciesNumericInfo
