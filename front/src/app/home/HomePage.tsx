import { useEffect, useState } from 'react'
import CustomPaper from '../../containers/Paper'
import ExampleSelectObject from '../examples/ExampleSelects'
import ExampleTable from '../examples/ExampleTable'
import UserService from '../../services/UserService'
import ExampleUserTable from '../examples/ExampleUserTable'

const HomePage = () => {
    const [users, setUsers] = useState<{ email: string; admin: boolean; picture: string }>()

    useEffect(() => {
        new UserService().getCurrentUser().then((response) => {
            setUsers(response.data)
        })
    }, [])

    return (
        <div className="flex flex-col gap-4 w-full">
            <CustomPaper className="flex flex-col mt-2 gap-1 text-error">
                <span className="text-2xl">
                    Usuario logeado: (usando el /me, si aparece algo es que funciona bien)
                </span>
                <span className="font-semibold text-3xl">{users?.email}</span>
                <span className="font-semibold text-3xl">{users?.admin}</span>
            </CustomPaper>
            <CustomPaper>
                <ExampleUserTable />
            </CustomPaper>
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
