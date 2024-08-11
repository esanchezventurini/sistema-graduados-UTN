import { PostDTO } from '../../models/post'
import AvatarEditor from 'react-avatar-editor'
import { getDate, isCurrentUser } from '../../helpers/utils'
import ThumbUpAltIcon from '@mui/icons-material/ThumbUpAlt'
import CommentIcon from '@mui/icons-material/Comment'
import { IconButton } from '@mui/material'
import EditIcon from '@mui/icons-material/Edit'
import DeleteIcon from '@mui/icons-material/Delete'
import useAuthUser from 'react-auth-kit/hooks/useAuthUser'
import { AuthenticatedUserData } from '../../models/auth'
import MenuDropdown, { MenuOption } from '../../components/MenuDropdown'
import PostService from '../../services/PostService'
import { useSnackbar } from 'notistack'
import CustomModal from '../../containers/Modal'
import PostModal from '../../components/Modal/PostModal'
import { useState } from 'react'
import TextModal from '../../components/Modal/TextModal'
import CommentModal from '../../components/Modal/CommentModal'
import { LikesTooltip } from '../../components/Tooltip'
import { Tooltip } from 'react-tooltip'
import LikesModal from '../../components/Modal/LikesModal'

interface Props {
    info: PostDTO
    mutate: boolean
    setMutate: (arg: boolean) => void
}

const Post = ({ info, mutate, setMutate }: Props) => {
    const userData: AuthenticatedUserData | null = useAuthUser()
    const { enqueueSnackbar } = useSnackbar()
    const [isNewPostOpen, setIsNewPostOpen] = useState<boolean>(false)
    const [isDeletePostOpen, setIsDeletePostOpen] = useState<boolean>(false)
    const [isCommentPostOpen, setIsCommentPostOpen] = useState<boolean>(false)
    const [isLikesPostOpen, setIsLikesPostOpen] = useState<boolean>(false)

    const isLikedByCurrentUser = info.likes.some((like) => isCurrentUser(userData, like.user))

    const handleDeletePost = async () => {
        const response = await new PostService().deletePost(info.id)
        if (response.status === 200) {
            enqueueSnackbar('Publicación eliminada', {
                variant: 'success',
                autoHideDuration: 6000,
            })
            setMutate(!mutate)
        } else {
            enqueueSnackbar('Error inesperado', {
                variant: 'error',
                autoHideDuration: 6000,
            })
        }
    }

    const options: MenuOption[] = [
        {
            title: 'Editar',
            icon: (
                <IconButton className="pointer-events-none">
                    <EditIcon />
                </IconButton>
            ),
            action: () => setIsNewPostOpen(true),
        },
        {
            title: 'Eliminar',
            icon: (
                <IconButton className="pointer-events-none">
                    <DeleteIcon />
                </IconButton>
            ),
            action: () => setIsDeletePostOpen(true),
        },
    ]

    const handleLike = async (like: boolean) => {
        let response

        if (like) {
            response = await new PostService().likePost(info.id)
        } else {
            response = await new PostService().dislikePost(info.id)
        }

        if (response.status === 200) {
            setMutate(!mutate)
        } else {
            enqueueSnackbar('Error inesperado', {
                variant: 'error',
                autoHideDuration: 6000,
            })
        }
    }

    return (
        <>
            <div className="flex flex-col gap-4">
                <div className="flex gap-4 justify-between">
                    <div className="flex gap-4 items-center">
                        <div>
                            <AvatarEditor
                                image={info.author.picture}
                                height={40}
                                width={40}
                                border={0}
                                className="z-1 rounded-full pointer-events-none"
                            />
                        </div>
                        <div className="flex flex-col">
                            <span>{info.author.firstName + ' ' + info.author.lastName}</span>
                            <span className="text-xs">{getDate(info.dateCreated)}</span>
                        </div>
                    </div>
                    {isCurrentUser(userData, info.author) && <MenuDropdown options={options} />}
                </div>
                <span>{info.title}</span>
                {info.image && (
                    <img
                        alt="Post"
                        src={info.image}
                    />
                )}
                <span>{info.content}</span>
                <div className="flex gap-4">
                    <div className="flex items-center">
                        <IconButton
                            className={isLikedByCurrentUser ? 'text-primary' : ''}
                            onClick={() => handleLike(!isLikedByCurrentUser)}
                        >
                            <ThumbUpAltIcon />
                        </IconButton>
                        <span
                            className={
                                info.likes.length > 0
                                    ? `tooltip-${info.id} hover:underline cursor-pointer`
                                    : ''
                            }
                            onClick={() => {
                                info.likes.length > 0 && setIsLikesPostOpen(true)
                            }}
                        >
                            {info.likes.length} Me gusta
                        </span>
                    </div>
                    <div className="flex items-center">
                        <IconButton onClick={() => setIsCommentPostOpen(true)}>
                            <CommentIcon />
                        </IconButton>
                        <span>{info.comments.length} Comentarios</span>
                    </div>
                </div>
            </div>
            <CustomModal
                isOpen={isNewPostOpen}
                handleClose={() => setIsNewPostOpen(false)}
            >
                <PostModal
                    info={info}
                    mutate={mutate}
                    setMutate={setMutate}
                    handleClose={() => setIsNewPostOpen(false)}
                />
            </CustomModal>
            <CustomModal
                isOpen={isDeletePostOpen}
                handleClose={() => setIsDeletePostOpen(false)}
            >
                <TextModal
                    title={'Eliminar Publicación'}
                    content={'¿Estás seguro que deseas eliminar esta publicación?'}
                    onAction={handleDeletePost}
                    onClose={() => setIsDeletePostOpen(false)}
                />
            </CustomModal>
            <CustomModal
                isOpen={isCommentPostOpen}
                handleClose={() => setIsCommentPostOpen(false)}
            >
                <CommentModal
                    comments={info.comments}
                    postId={info.id}
                    handleClose={() => setIsCommentPostOpen(false)}
                    mutate={mutate}
                    setMutate={setMutate}
                />
            </CustomModal>
            <CustomModal
                isOpen={isLikesPostOpen}
                handleClose={() => setIsLikesPostOpen(false)}
            >
                <LikesModal
                    likes={info.likes}
                    onClose={() => setIsLikesPostOpen(false)}
                />
            </CustomModal>
            {info.likes.length > 0 && (
                <Tooltip
                    anchorSelect={`.tooltip-${info.id}`}
                    place="right"
                    className="shadow-custom bg-secondary text-white rounded-md"
                >
                    <LikesTooltip likes={info.likes} />
                </Tooltip>
            )}
        </>
    )
}

export default Post
