import { Bar, Pie } from 'react-chartjs-2'
import CustomPaper from '../../../containers/Paper'
import { useContext, useEffect, useState } from 'react'
import StatisticsService from '../../../services/StatisticsService'
import { StatisticsContext } from '../../../context/StatisticsContext'
import { CircularProgress } from '@mui/material'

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
                    backgroundColor:
                        type === 'bar'
                            ? '#3d488a99'
                            : [
                                  'rgba(255, 99, 132, 0.5)',
                                  'rgba(255, 159, 64, 0.5)',
                                  'rgba(255, 205, 86, 0.5)',
                                  'rgba(75, 192, 192, 0.5)',
                              ],
                    borderColor:
                        type === 'bar'
                            ? '#3d488a'
                            : [
                                  'rgba(255, 99, 132)',
                                  'rgba(255, 159, 64)',
                                  'rgba(255, 205, 86)',
                                  'rgba(75, 192, 192)',
                              ],
                    borderWidth: 1,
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
            legend: { display: type === 'pie' },
            tooltip: {
                callbacks: {
                    label(context: any) {
                        const label: string = context.dataset.label
                        const value = context.raw
                        const percentage = Number(
                            (
                                (100 * value) /
                                data!.map((x) => x.count).reduce((a, b) => a + b, 0)
                            ).toFixed(1),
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
        <CustomPaper
            className={`flex flex-col gap-2 h-[400px] ${type === 'bar' ? 'pb-12' : 'pb-14'} text-primary`}
        >
            <span className="text-lg font-semibold">
                {type === 'bar'
                    ? 'Cantidad de graduados por nivel jerárquico'
                    : 'Distribución de los graduados según jerarquía'}
            </span>
            {data ? (
                type === 'bar' ? (
                    <Bar
                        data={getChartData()}
                        options={options}
                    />
                ) : (
                    <Pie
                        data={getChartData()}
                        options={options}
                    />
                )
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

export default HierarchicalPositions
