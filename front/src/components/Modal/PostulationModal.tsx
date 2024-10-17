import { CircularProgress, IconButton } from '@mui/material'
import ClearIcon from '@mui/icons-material/Clear'
import { Dispatch, SetStateAction, useState } from 'react'
import CustomInput from '../TextInput'
import CustomButton from '../Button'
import JobService from '../../services/JobService'
import { useSnackbar } from 'notistack'

interface Props {
    postId: string
    handleClose: () => void
    setMutate: Dispatch<SetStateAction<boolean>>
}

const DEFAULT_FILE_NAME = 'Ningún archivo seleccionado'

const PostulationModal = ({ postId, handleClose, setMutate }: Props) => {
    const [salary, setSalary] = useState<string>()
    const [fileName, setFileName] = useState({
        profile: DEFAULT_FILE_NAME,
        cv: DEFAULT_FILE_NAME,
    })
    const [files, setFiles] = useState<{ profile: File | null; cv: File | null }>({
        profile: null,
        cv: null,
    })
    const [errors, setErrors] = useState<{ cv: string; profile: string }>({ cv: '', profile: '' })
    const { enqueueSnackbar } = useSnackbar()
    const [pending, setPending] = useState<boolean>(false)

    const handleFileChange = (name: string, value: string, file: File) => {
        if (file) {
            setFiles((prev) => ({ ...prev, [name]: file }))
            setFileName((prev) => ({ ...prev, [name]: file.name }))
        } else {
            setFileName((prev) => ({ ...prev, [name]: value }))
        }
    }

    const validateInfo = () => {
        const newErrors = {
            cv: fileName.cv === DEFAULT_FILE_NAME ? 'Complete este campo' : '',
            profile: fileName.profile === DEFAULT_FILE_NAME ? 'Complete este campo' : '',
        }

        setErrors(newErrors)

        return Object.values(newErrors).every((x) => x === '')
    }

    const handleSubmit = async () => {
        if (!validateInfo()) return
        setPending(true)

        const response = await new JobService().postulateJob(
            postId,
            files as { cv: File; profile: File },
            salary as string,
        )

        setPending(false)

        if (response.status === 200) {
            setMutate((prevMutate) => !prevMutate)

            enqueueSnackbar('Postulación enviada', {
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

    const disableSubmit = () => files.cv === null || files.profile === null

    return (
        <div className="flex flex-col w-[60vw] md:w-[35vw] overflow-auto max-h-[50vh] md:max-h-[65vh] px-1 md:px-2 gap-2 md:gap-4 text-error">
            <div className="flex justify-between items-center">
                <label
                    className="text-secondary font-semibold"
                    htmlFor="postInput"
                >
                    Postulación
                </label>
                <div className="flex items-center">
                    <IconButton
                        className="text-primary"
                        onClick={handleClose}
                    >
                        <ClearIcon />
                    </IconButton>
                </div>
            </div>
            <div className="flex flex-col gap-2 md:gap-4">
                <div className="flex flex-col gap-1">
                    <div className="flex items-center gap-1">
                        <input
                            type="file"
                            name="profile"
                            id="profile-upload"
                            accept="application/pdf"
                            onChange={(e) => {
                                const files = e.target.files
                                if (files && files.length > 0) {
                                    handleFileChange(e.target.name, e.target.value, files[0])
                                }
                            }}
                            hidden
                            className="hidden"
                        />
                        <label
                            htmlFor="profile-upload"
                            className="px-2 py-2 bg-primary text-white text-sm md:text-base rounded cursor-pointer items-center whitespace-nowrap"
                        >
                            Subir perfil
                        </label>
                        <span
                            id="file-name"
                            className="text-primary text-xs md:text-sm"
                        >
                            {fileName.profile}
                        </span>
                    </div>
                    {errors.profile !== '' && (
                        <span className="text-error text-sm md:text-base">{errors.profile}</span>
                    )}
                    <span className="text-primary text-xs md:text-sm">
                        {
                            '(Podras descargar tu información cargada en la aplicación desde tu perfil)'
                        }
                    </span>
                </div>
                <div className="flex flex-col gap-1">
                    <div className="flex items-center gap-1">
                        <input
                            type="file"
                            name="cv"
                            id="cv-upload"
                            accept="application/pdf"
                            onChange={(e) => {
                                const files = e.target.files
                                if (files && files.length > 0) {
                                    handleFileChange(e.target.name, e.target.value, files[0])
                                }
                            }}
                            hidden
                            className="hidden"
                        />
                        <label
                            htmlFor="cv-upload"
                            className="px-2 py-2 bg-primary text-white text-sm md:text-base rounded cursor-pointer items-center whitespace-nowrap"
                        >
                            Subir CV
                        </label>
                        <span
                            id="file-name"
                            className="text-primary text-xs md:text-sm"
                        >
                            {fileName.cv}
                        </span>
                    </div>
                    {errors.profile !== '' && (
                        <span className="text-error text-sm md:text-base">{errors.profile}</span>
                    )}
                </div>
                <CustomInput
                    label="Salario (opcional)"
                    placeholder="Ingrese un monto pretendido"
                    name="salary"
                    onChange={(e) => setSalary(e.target.value)}
                    value={salary}
                />
                <CustomButton
                    onClick={handleSubmit}
                    disabled={disableSubmit() || pending}
                >
                    {!pending ? (
                        'Enviar'
                    ) : (
                        <CircularProgress
                            className="text-primary"
                            size={24}
                        />
                    )}
                </CustomButton>
            </div>
        </div>
    )
}

export default PostulationModal
