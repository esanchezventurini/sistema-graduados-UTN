import { useContext, useEffect, useState } from 'react'
import { StatisticsContext } from '../../../context/StatisticsContext'
import StatisticsService from '../../../services/StatisticsService'
import { statisticsColors } from '../StatisticsPage'
import CustomPaper from '../../../containers/Paper'
import { Pie } from 'react-chartjs-2'
import { CircularProgress } from '@mui/material'
import CustomDropdown from '../../../components/Dropdown'

interface DataType {
    jobTitle: string
    count: number
}

const CommonRoles = () => {
    const { startDate, endDate, carreer, roleNumbers, setRoleNumbers } =
        useContext(StatisticsContext)
    const [data, setData] = useState<DataType[]>()

    useEffect(() => {
        new StatisticsService()
            .getCommonsRoles(carreer, startDate, endDate, roleNumbers)
            .then((response) => {
                if (response.status !== 200) return
                setData(response.data)
            })
    }, [carreer, startDate, endDate, roleNumbers])

    const getChartData = () => {
        return {
            labels: data?.map((x) => x.jobTitle),
            datasets: [
                {
                    label: 'Roles según su popularidad',
                    data: data?.map((x) => x.count ?? 0),
                    backgroundColor: statisticsColors.background,
                    borderColor: statisticsColors.border,
                    borderWidth: 1,
                },
            ],
        }
    }

    const options = {
        maintainAspectRatio: false,
        plugins: {
            legend: { display: true },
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
                        return `${label}: ${percentage}% (${value})`
                    },
                },
            },
        },
    }

    return (
        <CustomPaper className={`flex flex-col gap-2 h-[400px] text-primary`}>
            <div className="flex items-center justify-between">
                <span className="text-lg font-semibold">
                    Distribución de los roles su popularidad
                </span>
                <CustomDropdown
                    className="w-[150px]"
                    label="Cantidad de roles"
                    value={roleNumbers}
                    onChange={(e) => setRoleNumbers(e.target.value as string)}
                    data={['5', '10', '15', '20']}
                />
            </div>
            <div className="flex-1 flex justify-center items-center">
                {data ? (
                    <Pie
                        data={getChartData()}
                        options={options}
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

export default CommonRoles
