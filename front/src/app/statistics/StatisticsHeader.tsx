import { useContext } from 'react'
import CustomDatePicker from '../../components/DatePicker'
import { StatisticsContext } from '../../context/StatisticsContext'
import dayjs from 'dayjs'
import CustomDropdown from '../../components/Dropdown'
import { formatDateStringToLocalDate } from '../../helpers/utils'
import GoBackButton from '../../components/GoBackButton'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'

const StatisticsHeader = ({ category }: { category?: string }) => {
    const navigate = useNavigate()
    const { startDate, setStartDate, endDate, setEndDate, carreer, setCarreer, allCarreers } =
        useContext(StatisticsContext)

    return (
        <div className="flex justify-between items-center -mt-2">
            <div className="flex gap-4 items-center">
                {!!category && (
                    <GoBackButton navigate={() => navigate(AppRoutes.statistics.main)} />
                )}
                <div className="flex gap-2 items-end">
                    <span className="text-3xl font-semibold text-primary">Estadísticas</span>
                    <span className="text-2xl font-semibold text-primary">
                        {category ? '/ ' + category : ''}
                    </span>
                </div>
            </div>
            <div className="flex gap-5 items-center">
                <div className="min-w-[400px] flex flex-col mt-1">
                    <CustomDropdown
                        label="Carrera"
                        name="carrer"
                        value={carreer ?? ''}
                        onChange={(e) => setCarreer(e.target.value as string)}
                        data={allCarreers}
                    />
                </div>
                <div className="w-[220px] flex flex-col">
                    <CustomDatePicker
                        name="startDate"
                        label="Fecha límite inferior"
                        value={startDate}
                        onChange={(_, value) => setStartDate(value)}
                        onlyMonthAndYear
                        maxValue={endDate ? dayjs(formatDateStringToLocalDate(endDate)) : dayjs()}
                    />
                </div>
                <div className="w-[220px] flex flex-col">
                    <CustomDatePicker
                        name="endDate"
                        label="Fecha límite superior"
                        value={endDate}
                        onChange={(_, value) => setEndDate(value)}
                        onlyMonthAndYear
                        minValue={
                            startDate ? dayjs(formatDateStringToLocalDate(startDate)) : undefined
                        }
                        maxValue={dayjs()}
                    />
                </div>
            </div>
        </div>
    )
}

export default StatisticsHeader
