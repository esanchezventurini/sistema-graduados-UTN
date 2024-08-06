import { useEffect, useState } from 'react'
import CustomPaper from '../../containers/Paper'
import UserService from '../../services/UserService'
import CustomButton from '../../components/Button'
import CustomModal from '../../containers/Modal'
import PostModal from './PostModal'
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline'
import { PostDTO } from '../../models/post'
import PostService from '../../services/PostService'
import Post from './Post'

const HomePage = () => {
    const [users, setUsers] = useState<{ email: string; admin: boolean; picture: string }>()
    const [posts, setPosts] = useState<PostDTO[]>([])
    const [isNewPostOpen, setisNewPostOpen] = useState<boolean>(false)
    const [mutate, setMutate] = useState<boolean>(false)

    useEffect(() => {
        new UserService().getCurrentUser().then((response) => {
            setUsers(response.data)
        })
    }, [])

    useEffect(() => {
        new PostService().getPublishedPosts().then((response) => {
            setPosts(response.data)
        })
        console.log('get posts')
    }, [mutate])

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
                    <Post
                        info={post}
                        mutate={mutate}
                        setMutate={setMutate}
                    />
                </CustomPaper>
            ))}

            <CustomModal
                isOpen={isNewPostOpen}
                handleClose={() => setisNewPostOpen(false)}
            >
                <PostModal handleClose={() => setisNewPostOpen(false)} />
            </CustomModal>
        </div>
    )
}

export default HomePage
