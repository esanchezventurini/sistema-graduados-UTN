import { useSnackbar } from 'notistack'
import { ChangeEvent, Dispatch, SetStateAction, useRef, useState } from 'react'
import PostService from '../../services/PostService'
import CustomInput from '../TextInput'
import { IconButton } from '@mui/material'
import CustomButton from '../Button'
import AddPhotoAlternateIcon from '@mui/icons-material/AddPhotoAlternate'
import HighlightOffIcon from '@mui/icons-material/HighlightOff'
import ClearIcon from '@mui/icons-material/Clear'
import { PostDTO, SimplePostDTO } from '../../models/post'
import CustomCheckbox from '../Checkbox'
import dayjs from 'dayjs'
import CustomDateTimePicker from '../DateTimePicker'
import CommunitiesService from '../../services/CommunitiesService'
import { isAdmin } from '../../helpers/utils'

interface Props {
    info?: PostDTO
    setMutate?: Dispatch<SetStateAction<boolean>>
    handleClose: () => void
    admin?: boolean
    communityId?: string
    isBenefit?: boolean
    communityAdmin?: boolean
}

const DEFAULT_POST: SimplePostDTO = {
    title: '',
    content: '',
    image: '',
    dayOfEvent: '',
    event: false,
    link: '',
}

const DEFAULT_ERRORS = {
    title: '',
    content: '',
    image: '',
    dayOfEvent: '',
    event: '',
    link: '',
}

const PostModal = ({
    info,
    setMutate = () => {},
    handleClose,
    admin = false,
    communityId,
    isBenefit = false,
    communityAdmin = false,
}: Props) => {
    const [post, setPost] = useState<SimplePostDTO>(info ? new SimplePostDTO(info) : DEFAULT_POST)
    const fileInputRef = useRef<HTMLInputElement>(null)
    const [errors, setErrors] = useState<typeof DEFAULT_ERRORS>(DEFAULT_ERRORS)
    const { enqueueSnackbar } = useSnackbar()
    const [inputKey, setInputKey] = useState(0)
    const [loading, setLoading] = useState<boolean>(false)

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
            event: '',
            link: '',
            dayOfEvent: post.event && post.dayOfEvent.trim() === '' ? 'Completá este campo' : '',
            title: post.title.trim() === '' ? 'Completá este campo' : '',
            content: post.content.trim() === '' ? 'Completá este campo' : '',
        }

        setErrors(newErrors)

        return Object.values(newErrors).every((x) => x === '')
    }

    const handleSubmit = async () => {
        if (!validateInfo()) return

        setLoading(true)
        let response
        if (!!communityId) {
            response = await new CommunitiesService().createCommunityPost(communityId, post)
        } else if (info) {
            if (post.event) response = await new PostService().editEvent(info.id, post)
            else response = await new PostService().editPost(info.id, post)
        } else {
            if (post.event) response = await new PostService().createEvent(post)
            else if (isBenefit) response = await new PostService().createBenefit(post)
            else response = await new PostService().createPost(post)
        }

        if (response.status === 200) {
            let message
            if (info) {
                message = isBenefit
                    ? 'Beneficio editado'
                    : admin
                      ? 'Novedad editada'
                      : 'Publicación editada'
            } else if (isBenefit || admin) {
                message = isBenefit
                    ? 'Beneficio creado'
                    : admin
                      ? 'Novedad creada'
                      : 'Publicación creada'
            } else {
                message = communityAdmin
                    ? 'Publicación creada'
                    : 'Publicación creada. Esperá a que un administrador la apruebe para verla'
            }

            enqueueSnackbar(message, {
                variant: 'success',
                autoHideDuration: 6000,
            })
            setMutate((prev) => !prev)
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

    const handleCheckbox = (value: boolean) => {
        setPost((prevState) => ({ ...prevState, event: value }))
    }

    const getModalTitle = () => {
        if (isBenefit) return info ? 'Editar Beneficio' : 'Crear Beneficio'
        if (admin) return info ? 'Editar Novedad' : 'Crear Novedad'
        return info ? 'Editar Publicación' : 'Crear Publicación'
    }

    return (
        <div className="flex flex-col w-[70vw] overflow-auto max-h-[50vh] gap-2 md:gap-4 text-error md:px-2 md:w-[35vw] md:max-h-[80vh]">
            <div className="flex justify-between items-center">
                <label
                    className="text-secondary font-semibold"
                    htmlFor="postInput"
                >
                    {getModalTitle()}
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
                label={isBenefit ? 'Detalles' : 'Descripción'}
                name="content"
                onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                value={post.content}
                errorText={errors.content}
                error={errors.content !== ''}
                className="w-full border"
                multiline
                minRows={3}
            />
            {admin && !info && (
                <div className="flex flex-col md:flex-row gap-2 md:gap-4 md:h-[56px]">
                    <div className="flex gap-2 ml-4 items-center text-[#777777] w-[20%]">
                        Evento
                        <CustomCheckbox
                            checked={post.event}
                            className="text-[#666666] p-0"
                            onChange={(e) => handleCheckbox(e.target.checked)}
                        />
                    </div>
                    {post.event && (
                        <CustomDateTimePicker
                            label="Fecha y hora del evento"
                            name="dayOfEvent"
                            value={post.dayOfEvent}
                            onChange={handleOnChange}
                            minValue={dayjs()}
                            maxValue={dayjs().add(1, 'year')}
                        />
                    )}
                </div>
            )}
            {admin && info && info.event && (
                <CustomDateTimePicker
                    label="Fecha y hora del evento"
                    name="dayOfEvent"
                    value={post.dayOfEvent}
                    onChange={handleOnChange}
                    minValue={dayjs()}
                    maxValue={dayjs().add(1, 'year')}
                />
            )}
            {isBenefit && (
                <CustomInput
                    label="Enlace externo (opcional)"
                    name="link"
                    onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                    value={post.link}
                    errorText={errors.link}
                    error={errors.link !== ''}
                />
            )}
            {post.image && (
                <div className="flex gap-2 ">
                    <div>
                        <img
                            alt="post"
                            src={post.image}
                            className="overflow-y-auto max-h-[250px] max-w-[225px] md:max-w-full"
                        />
                    </div>
                    <IconButton
                        onClick={handleImageRemove}
                        className="text-white bg-black p-0 rounded-full h-6"
                    >
                        <HighlightOffIcon />
                    </IconButton>
                </div>
            )}
            <CustomButton
                className={post.image ?? 'mt-4'}
                text={info ? 'Editar' : 'Publicar'}
                onClick={handleSubmit}
                disabled={!post.title || !post.content || (post.event && !post.dayOfEvent)}
                loading={loading}
            />
        </div>
    )
}

export default PostModal
