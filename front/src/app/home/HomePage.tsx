import CustomPaper from '../../containers/Paper'
import CustomButton from '../../components/Button'
import CustomModal from '../../containers/Modal'
import PostModal from '../../components/Modal/PostModal'
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline'
import { PostDTO } from '../../models/post'
import PostService from '../../services/PostService'
import Post from './Post'
import { useEffect, useState } from 'react'
import { Navigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { isAdmin } from '../../helpers/utils'

const HomePage = () => {
    const [posts, setPosts] = useState<PostDTO[]>([])
    const [isNewPostOpen, setIsNewPostOpen] = useState<boolean>(false)
    const [mutate, setMutate] = useState<boolean>(false)

    useEffect(() => {
        new PostService().getPublishedPosts().then((response) => {
            setPosts(response.data)
        })
    }, [mutate])

    return (
        <div className="flex flex-col gap-4 w-full">
            {isAdmin() ? (
                <Navigate to={AppRoutes.news} />
            ) : (
                <>
                    <CustomPaper className="flex flex-col mt-2 gap-4 text-error">
                        <CustomButton
                            text={`Crear Publicación`}
                            className="w-full h-[36px]"
                            onClick={() => setIsNewPostOpen(true)}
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
                        handleClose={() => setIsNewPostOpen(false)}
                    >
                        <PostModal handleClose={() => setIsNewPostOpen(false)} />
                    </CustomModal>
                </>
            )}
        </div>
    )
}

export default HomePage
