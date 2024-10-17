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
import { Navigate } from 'react-router-dom'
import { isAdmin } from '../../helpers/utils'
import { AppRoutes } from '../../helpers/routes'
import NoResults from '../../containers/NoResults'
import { CircularProgress } from '@mui/material'

const tabs: Tab[] = [
    {
        label: 'Crear Publicación',
        icon: <AddCircleOutlineIcon />,
        id: 1,
    },
]

const HomePage = () => {
    const [posts, setPosts] = useState<PostDTO[]>()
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
                    {posts ? (
                        posts.length > 0 ? (
                            posts.map((post) => (
                                <CustomPaper
                                    id={post.id}
                                    key={post.id}
                                >
                                    <Post
                                        info={post}
                                        setMutate={setMutate}
                                    />
                                </CustomPaper>
                            ))
                        ) : (
                            <CustomPaper>
                                <NoResults
                                    title="No se encontraron publicaciones"
                                    subtitle="¡Sé el primero en crear una!"
                                />
                            </CustomPaper>
                        )
                    ) : (
                        <CircularProgress
                            className="my-5 text-primary w-full flex justify-center"
                            size={64}
                        />
                    )}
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
