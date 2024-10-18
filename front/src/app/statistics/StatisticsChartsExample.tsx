import { Bar, Doughnut, Line, Pie, PolarArea, Radar } from 'react-chartjs-2'
import CustomPaper from '../../containers/Paper'
import GoBackButton from '../../components/GoBackButton'
import { AppRoutes } from '../../helpers/routes'
import { useNavigate } from 'react-router-dom'

const StatisticsChartsExample = () => {
    const navigate = useNavigate()

    const chartData = (type: string) => ({
        labels: ['Enero', 'Febrero', 'Marzo', 'Abril', 'Mayo', 'Junio', 'Julio'],
        datasets: [
            {
                label: 'Graduados registrados',
                data: [65, 59, 80, 81, 56, 55, 40],
                backgroundColor: [
                    'rgba(255, 99, 132, 0.5)',
                    'rgba(255, 159, 64, 0.5)',
                    'rgba(255, 205, 86, 0.5)',
                    'rgba(75, 192, 192, 0.5)',
                    'rgba(54, 162, 235, 0.5)',
                    'rgba(153, 102, 255, 0.5)',
                    'rgba(201, 203, 207, 0.5)',
                ],
                borderColor: [
                    'rgb(255, 99, 132)',
                    'rgb(255, 159, 64)',
                    'rgb(255, 205, 86)',
                    'rgb(75, 192, 192)',
                    'rgb(54, 162, 235)',
                    'rgb(153, 102, 255)',
                    'rgb(201, 203, 207)',
                ],
                borderWidth: 1,
                fill: type === 'area' || type === 'radar',
                tension: type === 'area' ? 0.3 : undefined,
            },
            ...(type === 'bar' || type === 'area' || type === 'line'
                ? [
                      {
                          label: 'Graduados con publicaciones',
                          data: [27, 42, 33, 66, 48, 21, 15],
                          backgroundColor: [
                              'rgba(255, 99, 132, 0.5)',
                              'rgba(255, 159, 64, 0.5)',
                              'rgba(255, 205, 86, 0.5)',
                              'rgba(75, 192, 192, 0.5)',
                              'rgba(54, 162, 235, 0.5)',
                              'rgba(153, 102, 255, 0.5)',
                              'rgba(201, 203, 207, 0.5)',
                          ],
                          borderColor: [
                              'rgb(255, 99, 132)',
                              'rgb(255, 159, 64)',
                              'rgb(255, 205, 86)',
                              'rgb(75, 192, 192)',
                              'rgb(54, 162, 235)',
                              'rgb(153, 102, 255)',
                              'rgb(201, 203, 207)',
                          ],
                          borderWidth: 1,
                          fill: type === 'area',
                          tension: type === 'area' ? 0.3 : undefined,
                      },
                  ]
                : []),
        ],
    })

    return (
        <div className="text-primary flex flex-col gap-5 w-full">
            <div className="flex gap-4 items-center">
                <GoBackButton navigate={() => navigate(AppRoutes.statistics.main)} />
                <span className="text-2xl font-semibold">Prueba de gráficos</span>
            </div>
            <CustomPaper className="flex flex-col gap-2 h-[400px] pb-12">
                <span className="text-lg font-semibold">Barras</span>
                <Bar
                    data={chartData('bar')}
                    options={{
                        scales: {
                            y: {
                                beginAtZero: true,
                            },
                        },
                        maintainAspectRatio: false,
                    }}
                />
            </CustomPaper>
            <div className="grid grid-cols-2 gap-5">
                <CustomPaper className="flex flex-col gap-2 h-[400px] pb-14">
                    <span className="text-lg font-semibold">Torta</span>
                    <Pie
                        data={chartData('pie')}
                        options={{ maintainAspectRatio: false }}
                    />
                </CustomPaper>
                <CustomPaper className="flex flex-col gap-2 h-[400px] pb-14">
                    <span className="text-lg font-semibold">Dona</span>
                    <Doughnut
                        data={chartData('doughnut')}
                        options={{ maintainAspectRatio: false }}
                    />
                </CustomPaper>
            </div>
            <CustomPaper className="flex flex-col gap-2 h-[400px] pb-12">
                <span className="text-lg font-semibold">Líneas (en este caso rectas)</span>
                <Line
                    data={chartData('line')}
                    options={{ maintainAspectRatio: false }}
                />
            </CustomPaper>
            <CustomPaper className="flex flex-col gap-2 h-[400px] pb-12">
                <span className="text-lg font-semibold">Áreas (en este caso curvas)</span>
                <Line
                    data={chartData('area')}
                    options={{ maintainAspectRatio: false }}
                />
            </CustomPaper>
            <div className="grid grid-cols-2 gap-5">
                <CustomPaper className="flex flex-col gap-2 h-[400px] pb-12">
                    <span className="text-lg font-semibold">Polar</span>
                    <PolarArea
                        data={chartData('polar')}
                        options={{ maintainAspectRatio: false }}
                    />
                </CustomPaper>
                <CustomPaper className="flex flex-col gap-2 h-[400px] pb-12">
                    <span className="text-lg font-semibold">Radar</span>
                    <Radar
                        data={chartData('radar')}
                        options={{
                            scales: {
                                r: {
                                    beginAtZero: true,
                                },
                            },
                            maintainAspectRatio: false,
                        }}
                    />
                </CustomPaper>
            </div>
        </div>
    )
}

export default StatisticsChartsExample
