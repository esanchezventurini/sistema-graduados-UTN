import CustomPaper from '../../containers/Paper'
import ExampleSelectObject from '../examples/ExampleSelects'
import ExampleTable from '../examples/ExampleTable'

const HomePage = () => {
    return (
        <div className="flex flex-col gap-4 w-full pr-10">
            <CustomPaper>
                <div className="text-secondary font-bold text-3xl flex flex-col gap-4 text-center">
                    <span>Sistema de seguimiento de graduados</span>
                    <span className="text-primary">Home</span>
                </div>
                <ExampleTable />
                <ExampleSelectObject />
            </CustomPaper>
        </div>
    )
}

export default HomePage
