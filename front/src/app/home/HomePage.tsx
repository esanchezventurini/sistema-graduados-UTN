import CustomPaper from '../../containers/Paper'
import CustomButton from '../../components/Button'
import CustomModal from '../../containers/Modal'
import PostModal from '../../components/Modal/PostModal'
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline'
import { PostDTO } from '../../models/post'
import PostService from '../../services/PostService'
import Post from './Post'
import { useEffect, useState } from 'react'
import { isAdmin } from '../../helpers/utils'
import { Tab } from '../../components/Sidebar'
import CancelIcon from '@mui/icons-material/Cancel'
import CheckCircleIcon from '@mui/icons-material/CheckCircle'
import PendingIcon from '@mui/icons-material/Pending'

const adminTabs: Tab[] = [
    {
        label: 'Pendientes',
        icon: <PendingIcon />,
        id: 0,
    },
    {
        label: 'Aprobadas',
        icon: <CheckCircleIcon />,
        id: 1,
    },
    {
        label: 'Rechazadas',
        icon: <CancelIcon />,
        id: 2,
    },
]

const userTabs: Tab[] = [
    {
        label: 'Crear Publicación',
        icon: <AddCircleOutlineIcon />,
        id: 1,
    },
]

const HomePage = () => {
    const [posts, setPosts] = useState<PostDTO[]>([])
    const [tabs, setTabs] = useState<Tab[]>([])
    const [isNewPostOpen, setIsNewPostOpen] = useState<boolean>(false)
    const [mutate, setMutate] = useState<boolean>(false)
    const [selectedTab, setSelectedTab] = useState<number>(0)

    useEffect(() => {
        if (isAdmin()) {
            setTabs(adminTabs)
            new PostService().getPendingPosts().then((response) => {
                setPosts(response.data)
            })
        } else {
            setTabs(userTabs)
            new PostService().getPublishedPosts().then((response) => {
                setPosts(response.data)
            })
        }
    }, [mutate])

    const tabStyle = (selected: number) => selected === selectedTab && 'bg-secondary text-white'

    return (
        <div className="flex flex-col gap-4 w-full">
            <CustomPaper className="flex mt-2 gap-4 text-error">
                {tabs.map((tab) => (
                    <CustomButton
                        key={tab.label}
                        text={tab.label}
                        onClick={() =>
                            isAdmin() ? setSelectedTab(tab.id as number) : setIsNewPostOpen(true)
                        }
                        className={`w-full h-[36px] ${tabStyle(tab.id as number)}`}
                        startIcon={tab.icon}
                        secondary
                    />
                ))}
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
        </div>
    )
}

export default HomePage
