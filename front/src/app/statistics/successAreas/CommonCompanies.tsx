import { useContext, useEffect, useState } from 'react'
import { StatisticsContext } from '../../../context/StatisticsContext'
import StatisticsService from '../../../services/StatisticsService'
import { statisticsColors } from '../StatisticsPage'
import CustomPaper from '../../../containers/Paper'
import { Bar, PolarArea } from 'react-chartjs-2'
import { CircularProgress } from '@mui/material'
import CustomDropdown from '../../../components/Dropdown'
import { formatDaysToYearsAndMonths } from '../../../helpers/utils'

interface DataType {
    companyName: string
    count: number
    averageTimeInCompany: number
}

const CommonCompanies = ({ type }: { type: 'count' | 'time' }) => {
    const { startDate, endDate, carreer } = useContext(StatisticsContext)
    const [data, setData] = useState<DataType[]>()
    const [roleNumbers, setRoleNumbers] = useState<string>('10')

    useEffect(() => {
        new StatisticsService()
            .getCommonCompanies(carreer, startDate, endDate, roleNumbers)
            .then((response) => {
                if (response.status !== 200) return
                setData(response.data)
            })
    }, [carreer, startDate, endDate, roleNumbers])

    const getChartData = () => {
        return {
            labels: data?.map((x) => x.companyName),
            datasets: [
                {
                    label:
                        type === 'count'
                            ? 'Cantidad de graduados'
                            : 'Tiempo de permanencia promedio',
                    data:
                        type === 'count'
                            ? data?.map((x) => x.count ?? 0)
                            : data?.map((x) => x.averageTimeInCompany ?? 0),
                    backgroundColor: statisticsColors.background,
                    borderColor: statisticsColors.border,
                    borderWidth: 1,
                },
            ],
        }
    }

    const options = {
        scales:
            type === 'count'
                ? {
                      y: {
                          beginAtZero: true,
                          ticks: { stepSize: 5 },
                      },
                      x: {
                          ticks: {
                              callback: function (index: any) {
                                  const label = data?.at(index)?.companyName ?? ''
                                  return label.length > 15 ? label.slice(0, 12) + '...' : label
                              },
                          },
                      },
                  }
                : undefined,
        maintainAspectRatio: false,
        plugins: {
            legend: { display: type === 'time', labels: { boxWidth: 13 } },
            tooltip: {
                callbacks: {
                    label(context: any) {
                        const label: string = context.dataset.label
                        const value =
                            type === 'count' ? context.raw : formatDaysToYearsAndMonths(context.raw)
                        return `${label}: ${value}`
                    },
                },
            },
        },
    }

    return (
        <CustomPaper className={`flex flex-col gap-2 h-full md:h-[400px] text-primary`}>
            <div className="flex w-full items-start gap-2 md:gap-0 justify-between">
                <span className="w-[calc(100vw-175px)] md:w-fit text-lg font-semibold max-w-[60%]">
                    {type === 'count'
                        ? 'Empresas con mayor cantidad de graduados'
                        : 'Permanencia en las empresas frecuentes'}
                </span>
                <CustomDropdown
                    className="w-[100px] h-[40px]"
                    label="Cantidad"
                    value={roleNumbers}
                    onChange={(e) => setRoleNumbers(e.target.value as string)}
                    data={['5', '10', '15', '20']}
                />
            </div>
            <div className="flex-1 flex justify-center items-center">
                {data ? (
                    type === 'count' ? (
                        <Bar
                            data={getChartData()}
                            options={options}
                        />
                    ) : (
                        <PolarArea
                            data={getChartData()}
                            options={options}
                            className="min-h-[300px]"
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

export default CommonCompanies
