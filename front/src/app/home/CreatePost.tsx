import { useSnackbar } from 'notistack'
import { ChangeEvent, useRef, useState } from 'react'
import PostService from '../../services/PostService'
import CustomInput from '../../components/TextInput'
import { IconButton } from '@mui/material'
import CustomButton from '../../components/Button'
import AddPhotoAlternateIcon from '@mui/icons-material/AddPhotoAlternate'
import HighlightOffIcon from '@mui/icons-material/HighlightOff'
import ClearIcon from '@mui/icons-material/Clear'

export interface Post {
    title: string
    content: string
    image: null | string
}

interface Props {
    handleClose: () => void
}

const DEFAULT_POST: Post = {
    title: '',
    content: '',
    image: null,
}

const CreatePost = ({ handleClose }: Props) => {
    const [post, setPost] = useState<Post>(DEFAULT_POST)
    const fileInputRef = useRef<HTMLInputElement>(null)
    const [errors, setErrors] = useState<typeof DEFAULT_POST>(DEFAULT_POST)
    const { enqueueSnackbar } = useSnackbar()

    const handleOnChange = (name: string, value: string, files?: FileList) => {
        if (files && files[0]) {
            setPost((prev) => ({
                ...prev,
                image: URL.createObjectURL(files[0]),
            }))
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
        console.log(Object.values(newErrors).every((x) => x === ''))
        setErrors(newErrors)

        return Object.values(newErrors).every((x) => x === '')
    }

    const handleSubmit = async () => {
        if (!validateInfo()) return

        const response = await new PostService().createPost(post)
        if (response.status === 200) {
            enqueueSnackbar('Publicación creada. Espera a que un admin la apruebe para verla', {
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
        setPost((prevState) => ({ ...prevState, image: null }))

        if (fileInputRef.current) {
            fileInputRef.current.value = ''
        }
    }

    return (
        <div className="flex flex-col w-[35vw] gap-4 text-error">
            <div className="flex h-8 justify-between items-center">
                <label
                    className="text-secondary font-semibold"
                    htmlFor="postInput"
                >
                    Nueva Publicación
                </label>
                <div className="flex items-center">
                    <CustomInput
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
                type="text"
                label="Título"
                name="title"
                onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                title={post.title}
                errorText={errors.title}
                error={errors.title !== ''}
            />
            <CustomInput
                value={post.content}
                className="w-full h-16 border mb-10"
                label="Descripción"
                name="content"
                onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                multiline
                rows={3}
                errorText={errors.content}
                error={errors.content !== ''}
            />
            {post.image && (
                <div className="relative mt-4 max-w-full max-h-32 overflow-y-auto">
                    <img
                        src={post.image}
                        alt="Selected"
                        className="relative max-w-full rounded-md"
                    />
                    <IconButton
                        onClick={handleImageRemove}
                        className="absolute top-2 right-2 text-white p-1 rounded-full"
                    >
                        <HighlightOffIcon />
                    </IconButton>
                </div>
            )}
            <CustomButton
                className={post.image ?? 'mt-4'}
                text="Publicar"
                onClick={handleSubmit}
            />
        </div>
    )
}

export default CreatePost
