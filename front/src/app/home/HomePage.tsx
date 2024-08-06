import CustomPaper from '../../containers/Paper'

const HomePage = () => {
    return (
        <div className="flex flex-col gap-4 w-full">
            <CustomPaper>Crear publicacion</CustomPaper>
            <CustomPaper>publicacion 1</CustomPaper>
            <CustomPaper>publicacion 2</CustomPaper>
            <CustomPaper>publicacion 3</CustomPaper>
        </div>
    )
}

export default HomePage
