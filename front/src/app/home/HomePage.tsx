import CustomPaper from '../../containers/Paper'
import CustomButton from '../../components/Button'
import CustomModal from '../../containers/Modal'
import PostModal from '../../components/Modal/PostModal'
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline'
import { PostDTO } from '../../models/post'
import PostService from '../../services/PostService'
import Post from './Post'
import { useEffect, useState } from 'react'
import { Tab } from '../../components/Sidebar'
import { Navigate, useLocation } from 'react-router-dom'
import { isAdmin } from '../../helpers/utils'
import { AppRoutes } from '../../helpers/routes'

const tabs: Tab[] = [
    {
        label: 'Crear Publicación',
        icon: <AddCircleOutlineIcon />,
        id: 1,
    },
]

const HomePage = () => {
    const [posts, setPosts] = useState<PostDTO[]>([])
    const [isNewPostOpen, setIsNewPostOpen] = useState<boolean>(false)
    const [mutate, setMutate] = useState<boolean>(false)
    const location = useLocation()

    useEffect(() => {
        new PostService().getPublishedPosts().then((response) => {
            setPosts(response.data)
        })
    }, [mutate])

    /* useEffect(() => {
        if (posts.length > 0) {
            const params = new URLSearchParams(location.search)
            const postId = params.get('post')

            if (postId) {
                setTimeout(() => {
                    const element = document.getElementById(postId)
                    if (element) {
                        element.scrollIntoView({ behavior: 'smooth' })
                    }
                }, 2000)
            }
        }
    }, [location, posts]) */

    return (
        <div className="flex flex-col gap-4 w-full">
            {isAdmin() ? (
                <Navigate to={AppRoutes.news} />
            ) : (
                <>
                    <CustomPaper className="flex mt-2 gap-4 text-error">
                        {tabs.map((tab) => (
                            <CustomButton
                                key={tab.label}
                                text={tab.label}
                                onClick={() => setIsNewPostOpen(true)}
                                className={`w-full h-[36px] bg-secondary text-white`}
                                startIcon={tab.icon}
                                secondary
                            />
                        ))}
                    </CustomPaper>
                    {posts.map((post) => (
                        <CustomPaper
                            id={post.id}
                            key={post.id}
                        >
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
