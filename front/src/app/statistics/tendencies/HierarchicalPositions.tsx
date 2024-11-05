import { Doughnut, Line } from 'react-chartjs-2'
import CustomPaper from '../../../containers/Paper'
import { useContext, useEffect, useState } from 'react'
import StatisticsService from '../../../services/StatisticsService'
import { StatisticsContext } from '../../../context/StatisticsContext'
import { CircularProgress } from '@mui/material'
import { statisticsColors } from '../StatisticsPage'

interface DataType {
    responsibility: string
    count: number
}

const HierarchicalPositions = ({ type }: { type: 'bar' | 'pie' }) => {
    const { startDate, endDate, carreer } = useContext(StatisticsContext)
    const [data, setData] = useState<DataType[]>()

    useEffect(() => {
        new StatisticsService()
            .getHierarchicalPositions(carreer, startDate, endDate)
            .then((response) => {
                if (response.status !== 200) return
                setData(response.data)
            })
    }, [carreer, startDate, endDate])

    const getChartData = () => {
        return {
            labels: ['Operativo', 'Liderazgo', 'Gerencial', 'Directivo'],
            datasets: [
                {
                    label: 'Graduados por nivel jerárquico',
                    data: [
                        data?.find((x) => x.responsibility === 'Operativo')?.count ?? 0,
                        data?.find((x) => x.responsibility === 'Liderazgo')?.count ?? 0,
                        data?.find((x) => x.responsibility === 'Gerencial')?.count ?? 0,
                        data?.find((x) => x.responsibility === 'Directivo')?.count ?? 0,
                    ],
                    backgroundColor: statisticsColors.background,
                    borderColor: statisticsColors.border,
                    borderWidth: 2,
                    pointRadius: 8,
                    pointHoverRadius: 12,
                    tension: 0.3,
                    fill: true,
                },
            ],
        }
    }

    const options = {
        scales:
            type === 'bar'
                ? {
                      y: {
                          beginAtZero: true,
                          ticks: { stepSize: 1 },
                      },
                  }
                : undefined,
        maintainAspectRatio: false,
        plugins: {
            legend: { display: type === 'pie', labels: { boxWidth: 13 } },
            tooltip: {
                callbacks: {
                    label(context: any) {
                        const label: string = context.dataset.label
                        const value = context.raw
                        const percentage = Number(
                            (
                                (100 * value) /
                                data!.map((x) => x.count).reduce((a, b) => a + b, 0)
                            ).toFixed(2),
                        )
                        return type === 'bar'
                            ? `${label}: ${value} (${percentage}%)`
                            : `${label}: ${percentage}% (${value})`
                    },
                },
            },
        },
    }

    return (
        <CustomPaper className={`flex flex-col gap-2 h-full md:h-[400px] text-primary`}>
            <span className="text-lg font-semibold">
                {type === 'bar'
                    ? 'Cantidad de graduados por nivel jerárquico'
                    : 'Distribución de niveles jerárquicos'}
            </span>
            <div className="flex-1 flex justify-center items-center">
                {data ? (
                    type === 'bar' ? (
                        <Line
                            data={getChartData()}
                            options={options}
                        />
                    ) : (
                        <Doughnut
                            data={getChartData()}
                            options={options}
                        />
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

export default HierarchicalPositions
