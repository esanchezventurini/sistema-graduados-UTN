import { useEffect, useState } from 'react'
import CustomPaper from '../../containers/Paper'
import ExampleSelectObject from '../examples/ExampleSelects'
import ExampleTable from '../examples/ExampleTable'
import UserService from '../../services/UserService'
import ExampleUserTable from '../examples/ExampleUserTable'
import CustomButton from '../../components/Button'
import CustomModal from '../../containers/Modal'
import NewPost from './NewPost'
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline'

export interface Post {
    title: string
    content: string
    image: null | string
}

const HomePage = () => {
    const [users, setUsers] = useState<{ email: string; admin: boolean; picture: string }>()
    const [isNewPostOpen, setisNewPostOpen] = useState<boolean>(false)

    useEffect(() => {
        new UserService().getCurrentUser().then((response) => {
            setUsers(response.data)
        })
    }, [])

    return (
        <div className="flex flex-col gap-4 w-full">
            <CustomPaper className="flex flex-col mt-2 gap-4 text-error">
                <CustomButton
                    text={`Crear Publicación`}
                    className="w-full h-[36px]"
                    onClick={() => setisNewPostOpen(true)}
                    startIcon={<AddCircleOutlineIcon />}
                    secondary
                />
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
            <CustomModal
                isOpen={isNewPostOpen}
                handleClose={() => setisNewPostOpen(false)}
            >
                <NewPost />
            </CustomModal>
        </div>
    )
}

export default HomePage
