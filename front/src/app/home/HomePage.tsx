import { useEffect, useState } from 'react'
import CustomPaper from '../../containers/Paper'
import ExampleSelectObject from '../examples/ExampleSelects'
import ExampleTable from '../examples/ExampleTable'
import UserService from '../../services/UserService'
import ExampleUserTable from '../examples/ExampleUserTable'
import CustomButton from '../../components/Button'
import CustomModal from '../../containers/Modal'
import CreatePost from './CreatePost'
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline'
import { UserDTO } from '../../models/users'
import { PostDTO } from '../../models/post'
import PostService from '../../services/PostService'
import Post from './Post'

export interface NewPost {
    title: string
    content: string
    image: null | string
}

const HomePage = () => {
    const [users, setUsers] = useState<{ email: string; admin: boolean; picture: string }>()
    const [posts, setPosts] = useState<PostDTO[]>([])
    const [isNewPostOpen, setisNewPostOpen] = useState<boolean>(false)

    useEffect(() => {
        new UserService().getCurrentUser().then((response) => {
            setUsers(response.data)
        })

        new PostService().getPublishedPosts().then((response) => {
            setPosts(response.data)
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

            {posts.map((post) => (
                <CustomPaper key={post.id}>
                    <Post info={post} />
                </CustomPaper>
            ))}

            <CustomModal
                isOpen={isNewPostOpen}
                handleClose={() => setisNewPostOpen(false)}
            >
                <CreatePost handleClose={() => setisNewPostOpen(false)} />
            </CustomModal>
        </div>
    )
}

export default HomePage
