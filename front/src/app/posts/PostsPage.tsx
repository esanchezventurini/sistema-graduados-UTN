import CustomPaper from '../../containers/Paper'
import CustomButton from '../../components/Button'
import CustomModal from '../../containers/Modal'
import { CommentDTO, LikeDTO, PostDTO } from '../../models/post'
import PostService from '../../services/PostService'
import Post from '../home/Post'
import { useEffect, useState } from 'react'
import { Tab } from '../../components/Sidebar'
import CancelIcon from '@mui/icons-material/Cancel'
import CheckCircleIcon from '@mui/icons-material/CheckCircle'
import PendingIcon from '@mui/icons-material/Pending'
import CustomTable from '../../containers/Table'
import { ColumnDef, createColumnHelper } from '@tanstack/react-table'
import CustomIconButton from '../../components/IconButton'
import VisibilityIcon from '@mui/icons-material/Visibility'
import TextModal from '../../components/Modal/TextModal'
import RejectPostModal from '../../components/Modal/RejectPostModal'
import { UserDTO } from '../../models/users'
import { CommunityDTO } from '../../models/community'
import { FetchResponse } from '../../models/shared'
import { useSnackbar } from 'notistack'

interface TableType {
    id: string
    title: string
    content: string
    image: string
    author: UserDTO
    dateCreated: string
    comments: CommentDTO[]
    likes: LikeDTO[]
    status: number
    rejectionReason: string
    edited: boolean
    createdByAdmin: boolean
    community: CommunityDTO
    options: ''
}

const tabs: Tab[] = [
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

const PostsPage = () => {
    const [posts, setPosts] = useState<PostDTO[]>([])
    const [isPostOpen, setIsPostOpen] = useState<boolean>(false)
    const [mutate, setMutate] = useState<boolean>(false)
    const [selectedTab, setSelectedTab] = useState<number>(0)
    const [selectedPost, setSelectedPost] = useState<PostDTO>()
    const [isAprovePostOpen, setIsAprovePostOpen] = useState<boolean>(false)
    const [isRejectPostOpen, setIsRejectPostOpen] = useState<boolean>(false)
    const { enqueueSnackbar } = useSnackbar()

    useEffect(() => {
        new PostService().getPendingPosts().then((response) => {
            setPosts(response.data)
        })
    }, [mutate])

    const tabStyle = (selected: number) => selected === selectedTab && 'bg-secondary text-white'

    const tableData: Array<TableType> = posts.map((post) => {
        return { id: post.id, title: post.title } as TableType
    })

    const handleActionPost = async (approve: boolean, object?: { rejectionReason: string }) => {
        let response
        let message
        let closeModal

        if (approve) {
            response = await new PostService().approvePost(selectedPost?.id as string)
            message = 'Publicación aprobada'
            closeModal = setIsAprovePostOpen
        } else {
            response = await new PostService().rejectPost(selectedPost?.id as string, object!)
            message = 'Publicación rechazada'
            closeModal = setIsRejectPostOpen
        }

        if ((response as FetchResponse).status === 200) {
            enqueueSnackbar(message, {
                variant: 'success',
                autoHideDuration: 6000,
            })
            setMutate(!mutate)
            closeModal(false)
        } else {
            enqueueSnackbar('Error inesperado', {
                variant: 'error',
                autoHideDuration: 6000,
            })
        }
    }

    const columnHelper = createColumnHelper<TableType>()
    const columns: ColumnDef<TableType, any>[] = [
        columnHelper.accessor('id', {
            header: 'Id',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary">{getValue<string>()}</div>
            ),
        }),
        columnHelper.accessor('title', {
            header: 'Título',
            cell: ({ getValue }) => (
                <div className={`block break-words text-sm text-secondary max-w-[550px]`}>
                    {getValue<string>()}
                </div>
            ),
        }),
        columnHelper.accessor('options', {
            header: 'Acciones',
            cell: ({ row }) => (
                <div className="flex justify-center w-[100px]">
                    <CustomIconButton
                        icon={<VisibilityIcon />}
                        onClick={() => {
                            const selected = posts.find((post) => post.id === row.original.id)
                            setSelectedPost(selected)
                            setIsPostOpen(true)
                        }}
                        title="Ver detalles"
                    />
                    <CustomIconButton
                        icon={<CheckCircleIcon />}
                        onClick={() => {
                            const selected = posts.find((post) => post.id === row.original.id)
                            setSelectedPost(selected)
                            setIsAprovePostOpen(true)
                        }}
                        title="Aprobar"
                    />
                    <CustomIconButton
                        icon={<CancelIcon />}
                        onClick={() => {
                            const selected = posts.find((post) => post.id === row.original.id)
                            setSelectedPost(selected)
                            setIsRejectPostOpen(true)
                        }}
                        title="Rechazar"
                    />
                </div>
            ),
        }),
    ]

    return (
        <div className="flex flex-col gap-4 w-full">
            <CustomPaper className="flex mt-2 gap-4 text-error">
                {tabs.map((tab) => (
                    <CustomButton
                        key={tab.label}
                        text={tab.label}
                        onClick={() => setSelectedTab(tab.id as number)}
                        className={`w-full h-[36px] ${tabStyle(tab.id as number)}`}
                        startIcon={tab.icon}
                        secondary
                    />
                ))}
            </CustomPaper>
            <CustomPaper>
                <CustomTable
                    data={tableData}
                    columns={columns}
                />
            </CustomPaper>
            <CustomModal
                isOpen={isPostOpen}
                handleClose={() => setIsPostOpen(false)}
            >
                <div className="w-[500px] max-h-80">
                    <Post
                        info={selectedPost as PostDTO}
                        handleClose={() => setIsPostOpen(false)}
                    />
                </div>
            </CustomModal>
            <CustomModal
                isOpen={isAprovePostOpen}
                handleClose={() => setIsAprovePostOpen(false)}
            >
                <TextModal
                    title={'Aprobar Publicación'}
                    content={'¿Estás seguro que deseas aprobar esta publicación?'}
                    onAction={() => {
                        handleActionPost(true)
                    }}
                    onClose={() => setIsAprovePostOpen(false)}
                />
            </CustomModal>
            <CustomModal
                isOpen={isRejectPostOpen}
                handleClose={() => setIsRejectPostOpen(false)}
            >
                <RejectPostModal
                    title={'Rechazar Publicación'}
                    content={'¿Por qué motivo quieres rechazar esta publicación?'}
                    onAction={(object) => handleActionPost(false, object)}
                    onClose={() => setIsRejectPostOpen(false)}
                />
            </CustomModal>
        </div>
    )
}

export default PostsPage
