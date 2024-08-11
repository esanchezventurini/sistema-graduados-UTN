import { useSnackbar } from 'notistack'
import { ChangeEvent, useRef, useState } from 'react'
import PostService from '../../services/PostService'
import CustomInput from '../TextInput'
import { IconButton } from '@mui/material'
import CustomButton from '../Button'
import AddPhotoAlternateIcon from '@mui/icons-material/AddPhotoAlternate'
import HighlightOffIcon from '@mui/icons-material/HighlightOff'
import ClearIcon from '@mui/icons-material/Clear'
import { PostDTO, SimplePostDTO } from '../../models/post'

interface Props {
    info?: PostDTO
    mutate?: boolean
    setMutate?: (arg: boolean) => void
    handleClose: () => void
}

const DEFAULT_POST: SimplePostDTO = {
    title: '',
    content: '',
    image: '',
}

const PostModal = ({ info, mutate = false, setMutate = () => {}, handleClose }: Props) => {
    const [post, setPost] = useState<SimplePostDTO>(info ?? DEFAULT_POST)
    const fileInputRef = useRef<HTMLInputElement>(null)
    const [errors, setErrors] = useState<typeof DEFAULT_POST>(DEFAULT_POST)
    const { enqueueSnackbar } = useSnackbar()
    const [inputKey, setInputKey] = useState(0)

    const handleOnChange = (name: string, value: string, files?: FileList) => {
        if (files && files[0]) {
            const file = files[0]
            const reader = new FileReader()

            reader.onloadend = () => {
                const base64String = reader.result as string

                setPost((prev) => ({
                    ...prev,
                    image: base64String,
                }))
            }

            reader.readAsDataURL(file)
        } else {
            setPost((prev) => ({ ...prev, [name]: value }))
        }
    }

    const validateInfo = () => {
        const newErrors = {
            image: '',
            title: post.title === '' ? 'Complete este campo' : '',
            content: post.content === '' ? 'Complete este campo' : '',
        }

        setErrors(newErrors)

        return Object.values(newErrors).every((x) => x === '')
    }

    const handleSubmit = async () => {
        if (!validateInfo()) return

        let response
        if (info) {
            response = await new PostService().editPost(info.id, post)
        } else {
            response = await new PostService().createPost(post)
        }

        if (response.status === 200) {
            let message
            if (info) {
                message = 'Publicación editada'
                setMutate(!mutate)
            } else {
                message = 'Publicación creada. Espera a que un admin la apruebe para verla'
            }

            enqueueSnackbar(message, {
                variant: 'success',
                autoHideDuration: 6000,
            })
        } else {
            enqueueSnackbar('Error inesperado', {
                variant: 'error',
                autoHideDuration: 6000,
            })
        }

        handleClose()
    }

    const handleImageRemove = () => {
        setPost((prevState) => ({ ...prevState, image: '' }))
        setInputKey((prevKey) => prevKey + 1)
    }

    return (
        <div className="flex flex-col w-[35vw] gap-4 text-error">
            <div className="flex h-8 justify-between items-center">
                <label
                    className="text-secondary font-semibold"
                    htmlFor="postInput"
                >
                    {info ? 'Editar Publicación' : 'Nueva Publicación'}
                </label>
                <div className="flex items-center">
                    <CustomInput
                        key={inputKey}
                        id="image"
                        name="image"
                        type="file"
                        ref={fileInputRef}
                        onChange={(e: ChangeEvent<HTMLInputElement>) =>
                            handleOnChange(
                                e.target.name,
                                e.target.value,
                                e.target.files as FileList,
                            )
                        }
                        className="hidden"
                        inputProps={{ accept: 'image/*' }}
                    />
                    <label htmlFor="image">
                        <IconButton
                            className="text-primary"
                            component="span"
                        >
                            <AddPhotoAlternateIcon />
                        </IconButton>
                    </label>
                    <IconButton
                        className="text-primary"
                        onClick={handleClose}
                    >
                        <ClearIcon />
                    </IconButton>
                </div>
            </div>
            <CustomInput
                label="Título"
                name="title"
                onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                value={post.title}
                errorText={errors.title}
                error={errors.title !== ''}
                multiline
            />
            <CustomInput
                label="Descripción"
                name="content"
                onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                value={post.content}
                errorText={errors.content}
                error={errors.content !== ''}
                className="w-full h-16 border mb-10"
                multiline
                rows={3}
            />
            {post.image && (
                <div className="relative mt-4 max-w-full max-h-32 overflow-y-auto">
                    <img
                        src={post.image}
                        alt="Selected"
                        className="max-w-full rounded-md"
                    />
                    <IconButton
                        onClick={handleImageRemove}
                        className="absolute top-2 right-2 text-white bg-black p-0 rounded-full"
                    >
                        <HighlightOffIcon />
                    </IconButton>
                </div>
            )}
            <CustomButton
                className={post.image ?? 'mt-4'}
                text={info ? 'Editar' : 'Publicar'}
                onClick={handleSubmit}
            />
        </div>
    )
}

export default PostModal
