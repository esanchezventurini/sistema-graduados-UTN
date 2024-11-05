import CustomPaper from '../../containers/Paper'
import CustomModal from '../../containers/Modal'
import { PostDTO } from '../../models/post'
import PostService from '../../services/PostService'
import Post from '../home/Post'
import { useContext, useEffect, useState } from 'react'
import CancelIcon from '@mui/icons-material/Cancel'
import CheckCircleIcon from '@mui/icons-material/CheckCircle'
import CustomTable from '../../containers/Table'
import { ColumnDef, createColumnHelper } from '@tanstack/react-table'
import CustomIconButton from '../../components/IconButton'
import VisibilityIcon from '@mui/icons-material/Visibility'
import TextModal from '../../components/Modal/TextModal'
import RejectModal from '../../components/Modal/RejectModal'
import { FetchResponse } from '../../models/shared'
import { useSnackbar } from 'notistack'
import CustomTabs, { CustomTab } from '../../containers/Tabs'
import { dateFormatter } from '../../helpers/utils'
import { CircularProgress, Tooltip } from '@mui/material'
import NoResults from '../../containers/NoResults'
import { PageContext } from '../../context/PageContext'

const PostsPage = () => {
    const [pendingPosts, setPendingPosts] = useState<PostDTO[]>()
    const [publishedPosts, setPublishedPosts] = useState<PostDTO[]>()
    const [rejectedPosts, setRejectedPosts] = useState<PostDTO[]>()
    const [isPostOpen, setIsPostOpen] = useState<boolean>(false)
    const [mutate, setMutate] = useState<boolean>(false)
    const [selectedTab, setSelectedTab] = useState<string>('Pendientes')
    const [selectedPost, setSelectedPost] = useState<PostDTO>()
    const [isAprovePostOpen, setIsAprovePostOpen] = useState<boolean>(false)
    const [isRejectPostOpen, setIsRejectPostOpen] = useState<boolean>(false)
    const [loading, setLoading] = useState<boolean>(false)
    const { enqueueSnackbar } = useSnackbar()
    const { smallScreen } = useContext(PageContext)

    useEffect(() => {
        new PostService().getPendingPosts().then((response) => {
            setPendingPosts(response.data)
        })
        new PostService().getPublishedPosts().then((response) => {
            setPublishedPosts(response.data)
        })
        new PostService().getRejectedPosts().then((response) => {
            setRejectedPosts(response.data)
        })
    }, [mutate])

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

    const columnHelper = createColumnHelper<PostDTO>()
    const columns: ColumnDef<PostDTO, any>[] = [
        columnHelper.accessor('dateCreated', {
            header: 'Fecha',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary w-fit md:w-[80px]">
                    {dateFormatter(new Date(getValue<string>()))}
                </div>
            ),
        }),
        columnHelper.accessor('author', {
            header: 'Autor',
            cell: ({ row }) => (
                <div className="text-sm text-secondary w-fit md:w-[200px]">
                    {row.original.author.firstName + ' ' + row.original.author.lastName}
                </div>
            ),
        }),
    ]

    if (!smallScreen) {
        columns.push(
            columnHelper.accessor('title', {
                header: 'Título de la publicación',
                cell: ({ getValue }) => (
                    <Tooltip title={getValue<string>()}>
                        <div
                            className={`break-words line-clamp-2 text-sm text-secondary ${selectedTab === 'Rechazadas' ? 'w-[292px]' : 'w-[600px]'}`}
                        >
                            {getValue<string>()}
                        </div>
                    </Tooltip>
                ),
            }),
            ...(selectedTab === 'Rechazadas'
                ? [
                      columnHelper.accessor('rejectionReason', {
                          header: 'Razón del rechazo',
                          cell: ({ getValue }) => (
                              <Tooltip title={getValue<string>()}>
                                  <div
                                      className={`break-words line-clamp-2 text-sm text-secondary w-[292px]`}
                                  >
                                      {getValue<string>()}
                                  </div>
                              </Tooltip>
                          ),
                      }),
                  ]
                : []),
            columnHelper.accessor('image', {
                header: 'Imagen',
                cell: ({ getValue }) => (
                    <div className={`text-sm text-secondary w-[60px]`}>
                        {getValue<string>() !== '' ? 'Sí' : 'No'}
                    </div>
                ),
            }),
            columnHelper.accessor('id', {
                header: 'Acciones',
                cell: ({ row }) => (
                    <div className="flex justify-start w-[110px] -ml-2">
                        <CustomIconButton
                            icon={<VisibilityIcon />}
                            onClick={() => {
                                setSelectedPost(row.original)
                                setIsPostOpen(true)
                            }}
                            title="Ver detalles"
                        />
                        {selectedTab !== 'Aprobadas' && (
                            <CustomIconButton
                                icon={<CheckCircleIcon />}
                                onClick={() => {
                                    setSelectedPost(row.original)
                                    setIsAprovePostOpen(true)
                                }}
                                title="Aprobar"
                                className="text-success"
                            />
                        )}
                        {selectedTab !== 'Rechazadas' && (
                            <CustomIconButton
                                icon={<CancelIcon />}
                                onClick={() => {
                                    setSelectedPost(row.original)
                                    setIsRejectPostOpen(true)
                                }}
                                title="Rechazar"
                                className="text-error"
                            />
                        )}
                    </div>
                ),
            }),
        )
    } else {
        columns.push(
            columnHelper.accessor('id', {
                header: 'Acciones',
                cell: ({ row }) => (
                    <div className="flex justify-start w-fit md:w-[110px] ml-2">
                        <CustomIconButton
                            icon={<VisibilityIcon />}
                            onClick={() => {
                                setSelectedPost(row.original)
                                setIsPostOpen(true)
                            }}
                            title="Ver detalles"
                        />
                        {selectedTab !== 'Aprobadas' && (
                            <CustomIconButton
                                icon={<CheckCircleIcon />}
                                onClick={() => {
                                    setSelectedPost(row.original)
                                    setIsAprovePostOpen(true)
                                }}
                                title="Aprobar"
                                className="text-success"
                            />
                        )}
                        {selectedTab !== 'Rechazadas' && (
                            <CustomIconButton
                                icon={<CancelIcon />}
                                onClick={() => {
                                    setSelectedPost(row.original)
                                    setIsRejectPostOpen(true)
                                }}
                                title="Rechazar"
                                className="text-error"
                            />
                        )}
                    </div>
                ),
            }),
        )
    }

    const tabs: CustomTab[] = [
        {
            value: 'Pendientes',
            label: <div className="flex gap-1 items-center">Pendientes</div>,
            content: pendingPosts ? (
                pendingPosts.length > 0 ? (
                    <CustomTable
                        data={pendingPosts}
                        columns={columns}
                    />
                ) : (
                    <NoResults
                        title="No hay publicaciones pendientes de aprobación"
                        subtitle="Acá aparecerán las publicaciones de los graduados luego de ser creadas"
                    />
                )
            ) : (
                <div className="flex w-full justify-center">
                    <CircularProgress
                        className="m-2 md:m-5 text-primary"
                        size={64}
                    />
                </div>
            ),
        },
        {
            value: 'Aprobadas',
            label: <div className="flex gap-1 items-center">Aprobadas</div>,
            content: publishedPosts ? (
                publishedPosts.length > 0 ? (
                    <CustomTable
                        data={publishedPosts}
                        columns={columns}
                    />
                ) : (
                    <NoResults
                        title="No hay publicaciones aprobadas"
                        subtitle="Acá aparecerán las publicaciones de los graduados ya visibles"
                    />
                )
            ) : (
                <div className="flex w-full justify-center">
                    <CircularProgress
                        className="m-2 md:m-5 text-primary"
                        size={64}
                    />
                </div>
            ),
        },
        {
            value: 'Rechazadas',
            label: <div className="flex gap-1 items-center">Rechazadas</div>,
            content: rejectedPosts ? (
                rejectedPosts.length > 0 ? (
                    <CustomTable
                        data={rejectedPosts}
                        columns={columns}
                    />
                ) : (
                    <NoResults
                        title="No hay publicaciones rechazadas"
                        subtitle="Acá aparecerán las publicaciones que hayan sido descartadas y sus motivos"
                    />
                )
            ) : (
                <div className="flex w-full justify-center">
                    <CircularProgress
                        className="m-2 md:m-5 text-primary"
                        size={64}
                    />
                </div>
            ),
        },
    ]

    return (
        <div className="flex flex-col gap-2 md:gap-4 w-full">
            <CustomPaper className="flex gap-2 md:gap-4 text-error">
                <CustomTabs
                    tabs={tabs}
                    value={selectedTab}
                    setValue={setSelectedTab}
                    type="buttons"
                    gap={4}
                    fullWidth
                />
            </CustomPaper>
            <CustomModal
                isOpen={isPostOpen}
                handleClose={() => setIsPostOpen(false)}
            >
                <div className="w-[50vw] max-h-[70vh]">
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
                    content={'¿Estás seguro de que querés aprobar esta publicación?'}
                    onAction={async () => {
                        setLoading(true)
                        await handleActionPost(true)
                        setLoading(false)
                    }}
                    onClose={() => setIsAprovePostOpen(false)}
                    loading={loading}
                />
            </CustomModal>
            <CustomModal
                isOpen={isRejectPostOpen}
                handleClose={() => setIsRejectPostOpen(false)}
            >
                <RejectModal
                    title={'Rechazar Publicación'}
                    content={'¿Por qué motivo querés rechazar esta publicación?'}
                    onAction={async (object) => {
                        setLoading(true)
                        await handleActionPost(false, object)
                        setLoading(false)
                    }}
                    onClose={() => setIsRejectPostOpen(false)}
                    loading={loading}
                />
            </CustomModal>
        </div>
    )
}

export default PostsPage
