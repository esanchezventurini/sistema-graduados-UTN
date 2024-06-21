import CustomPaper from '../../components/CustomPaper'

const HomePage = () => {
    return (
        <div className="flex flex-col gap-4 w-full pr-10">
            {[...Array(10).keys()].map((x) => (
                <CustomPaper key={x}>
                    <div className="text-secondary font-bold text-3xl flex flex-col gap-4 text-center">
                        <span>Sistema de seguimiento de graduados</span>
                        <span className="text-primary">Home</span>
                    </div>
                </CustomPaper>
            ))}
        </div>
    )
}

export default HomePage
