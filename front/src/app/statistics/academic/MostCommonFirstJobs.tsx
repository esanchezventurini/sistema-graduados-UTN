import { CircularProgress } from '@mui/material'
import { Bar } from 'react-chartjs-2'
import CustomPaper from '../../../containers/Paper'
import CustomDropdown from '../../../components/Dropdown'
import { StatisticsContext } from '../../../context/StatisticsContext'
import { useContext, useEffect, useState } from 'react'
import StatisticsService from '../../../services/StatisticsService'
import { statisticsColors } from '../StatisticsPage'

interface CompanyType {
    companyName: string
    amount: number
    percentage: number
}

interface JobType {
    jobTitle: string
    amount: number
    percentage: number
}

const MostCommonFirstJobs = () => {
    const { startDate, endDate, carreer } = useContext(StatisticsContext)
    const [companies, setCompanies] = useState<CompanyType[]>()
    const [jobs, setJobs] = useState<JobType[]>()
    const [roleNumbers, setRoleNumbers] = useState<string>('10')

    useEffect(() => {
        const statisticsService = new StatisticsService()
        statisticsService
            .getMostCommonFirstJobsByCompany(carreer, startDate, endDate, roleNumbers)
            .then((response) => {
                if (response.status !== 200) return
                setCompanies(response.data)
            })
        statisticsService
            .getMostCommonFirstJobsByJob(carreer, startDate, endDate, roleNumbers)
            .then((response) => {
                if (response.status !== 200) return
                setJobs(response.data)
            })
    }, [carreer, startDate, endDate, roleNumbers])

    const getChartData = (data: Array<{ name: string; amount: number }>) => ({
        labels: data.map((item) => item.name),
        datasets: [
            {
                label: 'Cantidad de empleados',
                data: data.map((item) => item.amount ?? 0),
                backgroundColor: statisticsColors.background,
                borderColor: statisticsColors.border,
                borderWidth: 1,
            },
        ],
    })

    const getChartOptions = (data: Array<{ name: string; amount: number }>, axisLabel: string) => ({
        scales: {
            y: {
                beginAtZero: true,
                ticks: { stepSize: 5 },
            },
            x: {
                ticks: {
                    callback: function (index: any) {
                        const label = data?.[index]?.name ?? ''
                        return label.length > 15 ? label.slice(0, 12) + '...' : label
                    },
                },
            },
            customGroups: {
                axis: 'x' as 'x',
                labels: [axisLabel],
                reverse: true,
                grid: {
                    drawOnChartArea: false,
                    lineWidth: 2,
                },
            },
        },
        maintainAspectRatio: false,
        plugins: {
            legend: { display: false },
            tooltip: {
                callbacks: {
                    label(context: any) {
                        const label: string = context.dataset.label
                        const value = context.raw
                        const percentage = Number(
                            (
                                (100 * value) /
                                data!.map((x) => x.amount).reduce((a, b) => a + b, 0)
                            ).toFixed(1),
                        )
                        return `${label}: ${value} (${percentage}%)`
                    },
                },
            },
        },
    })

    return (
        <CustomPaper className={`flex flex-col gap-2 h-full md:h-[400px] text-primary`}>
            <div className="flex w-full items-start gap-2 md:gap-0 justify-between">
                <span className="w-[calc(100vw-175px)] md:w-fit text-lg font-semibold">
                    Primeros empleos más comunes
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
                {companies ? (
                    <Bar
                        data={getChartData(
                            companies.map((c) => ({ name: c.companyName, amount: c.amount })),
                        )}
                        options={getChartOptions(
                            companies.map((c) => ({
                                name: c.companyName,
                                amount: c.amount,
                            })),
                            'Por Compañía',
                        )}
                    />
                ) : (
                    <div className="w-full h-full flex justify-center items-center">
                        <CircularProgress
                            className="m-2 md:m-5 text-primary"
                            size={64}
                        />
                    </div>
                )}
            </div>
            <div className="flex-1 flex justify-center items-center">
                {jobs ? (
                    <Bar
                        data={getChartData(
                            jobs.map((j) => ({ name: j.jobTitle, amount: j.amount })),
                        )}
                        options={getChartOptions(
                            jobs.map((j) => ({ name: j.jobTitle, amount: j.amount })),
                            'Por Puesto de Trabajo',
                        )}
                    />
                ) : (
                    <div className="w-full h-full flex justify-center items-center">
                        <CircularProgress
                            className="m-5 text-primary"
                            size={64}
                        />
                    </div>
                )}
            </div>
        </CustomPaper>
    )
}

export default MostCommonFirstJobs
