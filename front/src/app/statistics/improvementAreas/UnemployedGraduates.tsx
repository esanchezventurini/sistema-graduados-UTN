import { useContext, useEffect, useState } from 'react'
import CustomPaper from '../../../containers/Paper'
import StatisticsService from '../../../services/StatisticsService'
import { StatisticsContext } from '../../../context/StatisticsContext'
import { CircularProgress } from '@mui/material'
import { Bar, Pie } from 'react-chartjs-2'
import { statisticsColors } from '../StatisticsPage'
import { formatDaysToYearsAndMonths } from '../../../helpers/utils'

interface DataType {
    usersWithoutWork: number
    percentage: number
    averageDaysUnemployed: number
}

const UnemployedGraduates = ({ chart = false }: { chart?: boolean }) => {
    const { startDate, endDate, carreer } = useContext(StatisticsContext)
    const [data, setData] = useState<DataType>()

    useEffect(() => {
        new StatisticsService()
            .getUsersWithoutWork(carreer, startDate, endDate)
            .then((response) => {
                if (response.status !== 200) return
                setData(response.data)
            })
    }, [carreer, startDate, endDate])

    const getChartData = () => {
        return {
            labels: ['Con empleo', 'Desempleados'],
            datasets: [
                {
                    label: 'Cantidad de graduados',
                    data: [
                        Math.round(((data?.usersWithoutWork ?? 1) * 100) / (data?.percentage ?? 1)),
                        data?.usersWithoutWork,
                    ],
                    backgroundColor: statisticsColors.background,
                    borderColor: statisticsColors.border,
                },
            ],
        }
    }

    const getOptions = (type: 'bar' | 'pie') => ({
        maintainAspectRatio: false,
        plugins: {
            legend: { display: true },
            tooltip: {
                callbacks: {
                    label(context: any) {
                        const label: string = context.dataset.label
                        const value = context.raw
                        const percentage =
                            value === data?.usersWithoutWork
                                ? data?.percentage
                                : 100 - (data?.percentage ?? 0)
                        return type === 'pie'
                            ? `${label}: ${percentage}% (${value})`
                            : `${label}: ${value} (${percentage}%)`
                    },
                },
            },
        },
    })

    return (
        <CustomPaper className={`flex flex-col gap-2 h-full text-primary`}>
            {!chart && <span className="text-2xl font-semibold">Graduados desempleados</span>}
            <div className="flex-1 flex">
                {data ? (
                    chart ? (
                        <div className="flex flex-col md:flex-row gap-5 md:gap-10 ">
                            <div>
                                <Pie
                                    data={getChartData()}
                                    options={getOptions('pie')}
                                />
                            </div>
                            <div>
                                <Bar
                                    data={getChartData()}
                                    options={getOptions('bar')}
                                />
                            </div>
                        </div>
                    ) : (
                        <div className="flex flex-col gap-2 text-sm md:text-lg">
                            <div className="flex flex-col gap-1 border-2 border-solid border-primary rounded-lg p-1">
                                <span className="font-semibold">
                                    Cantidad de graduados desempleados:
                                </span>
                                <span>
                                    {`${data.usersWithoutWork} graduados (${data.percentage}% del total)`}
                                </span>
                            </div>
                            <div className="flex flex-col gap-1 border-2 border-solid border-primary rounded-lg p-1">
                                <span className="font-semibold">
                                    Tiempo promedio estando desempleados:
                                </span>
                                <span>
                                    {formatDaysToYearsAndMonths(data.averageDaysUnemployed)}
                                </span>
                            </div>
                        </div>
                    )
                ) : (
                    <div className="w-full h-full flex justify-center items-center">
                        <CircularProgress
                            className="m-2 md:m-5 text-primary"
                            size={64}
                        />
                    </div>
                )}
            </div>
        </CustomPaper>
    )
}

export default UnemployedGraduates
