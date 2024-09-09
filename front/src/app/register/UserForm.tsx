import { CircularProgress } from '@mui/material'
import CustomInput from '../../components/TextInput'
import CustomPaper from '../../containers/Paper'
import CustomButton from '../../components/Button'
import { useContext, useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { RegisterContext } from '../../context/RegisterContext'
import CustomDatePicker from '../../components/DatePicker'
import AvatarUploader, { AvatarPlaceholder } from './avatarUploader/AvatarUploader'
import CustomModal from '../../containers/Modal'
import FormList from './FormList'
import { TEducationalInfo, TProfessionalInfo, TRegisterFullInfo } from '../../hooks/useFormRegister'
import { Country, RegisterFormInfoTypes } from '../../helpers/enums'
import AuthService from '../../services/AuthService'
import { useSnackbar } from 'notistack'
import CustomDropdown from '../../components/Dropdown'
import CustomRadioButton from '../../components/RadioButton'
import { UserDTO } from '../../models/users'
import { FetchResponse } from '../../models/shared'
import UserService from '../../services/UserService'
import dayjs from 'dayjs'
import 'react-phone-input-2/lib/style.css'
import CustomPhoneInput from '../../components/PhoneInput'
import useSignIn from 'react-auth-kit/hooks/useSignIn'
import { AuthenticatedUserData } from '../../models/auth'

const DEFAULT_ERRORS = {
    firstName: '',
    lastName: '',
    birthdate: '',
    phone: '',
    image: '',
}

interface Props {
    linkedInUser?: UserDTO
}
const UserForm = ({ linkedInUser }: Props) => {
    const navigate = useNavigate()
    const { enqueueSnackbar } = useSnackbar()
    const [pending, setPending] = useState<boolean>(false)
    const [errors, setErrors] = useState<typeof DEFAULT_ERRORS>(DEFAULT_ERRORS)
    const [isAvatarUploadOpen, setIsAvatarUploadOpen] = useState<boolean>(false)
    const { registerInfo, personalInfo, professionalInfo, educationalInfo, saveInfo } =
        useContext(RegisterContext)
    const signIn = useSignIn()

    useEffect(() => {
        if (linkedInUser) {
            const newInfo = {
                ...personalInfo,
                firstName: linkedInUser.firstName,
                lastName: linkedInUser.lastName,
                image: linkedInUser.picture,
            }
            saveInfo(RegisterFormInfoTypes.Personal, newInfo)
        }
    }, [linkedInUser, saveInfo, personalInfo])

    const validateInfo = () => {
        const newErrors = {
            ...errors,
            phone:
                personalInfo.phone.length < 6 || personalInfo.phone.length > 20
                    ? 'El teléfono debe tener entre 6 y 20 caracteres'
                    : '',
        }

        setErrors(newErrors)
        return Object.values(newErrors).every((x) => x === '')
    }

    const disableSubmit = () =>
        Object.entries(personalInfo).some((x) => x[0] !== 'image' && x[1] === '') ||
        professionalInfo.length === 0 ||
        educationalInfo.length === 0

    const handleOnChange = (name: string, value: string) => {
        const newInfo = { ...personalInfo, [name]: value }
        saveInfo(RegisterFormInfoTypes.Personal, newInfo)
    }

    const handleSubmit = async () => {
        if (!validateInfo()) return
        let response: FetchResponse
        let pendingApprove: boolean

        setPending(true)
        const userResponse = await new UserService().validateDocumentIdentifier(registerInfo)

        if (!userResponse.data) {
            pendingApprove = true
            if (!linkedInUser) {
                await new AuthService().registerUser({
                    registerInfo,
                    personalInfo,
                    professionalInfo,
                    educationalInfo,
                    pendingApprove,
                } as TRegisterFullInfo)
            } else {
                await new UserService().updateUser({
                    registerInfo,
                    personalInfo,
                    professionalInfo,
                    educationalInfo,
                    pendingApprove,
                } as TRegisterFullInfo)
            }
            navigate(AppRoutes.pendingUser)
        } else {
            pendingApprove = false
            if (!linkedInUser) {
                response = await new AuthService().registerUser({
                    registerInfo,
                    personalInfo,
                    professionalInfo,
                    educationalInfo,
                    pendingApprove,
                } as TRegisterFullInfo)
            } else {
                response = await new UserService().updateUser({
                    registerInfo,
                    personalInfo,
                    professionalInfo,
                    educationalInfo,
                    pendingApprove,
                } as TRegisterFullInfo)
            }

            const userData = response.data

            if (response.status !== 200) {
                enqueueSnackbar('Error en la solicitud.', {
                    variant: 'error',
                    autoHideDuration: 6000,
                })
            } else {
                enqueueSnackbar(
                    `Usuario registrado correctamente.${!linkedInUser ? ' Verifique su correo para activarlo.' : ''}`,
                    {
                        variant: 'success',
                        autoHideDuration: 6000,
                    },
                )

                if (linkedInUser) {
                    signIn({
                        auth: {
                            token: localStorage.getItem('linkedinToken') ?? '',
                            type: 'Bearer',
                        },
                        userState: {
                            picture: userData.picture,
                            fullName: userData.firstName + ' ' + userData.lastName,
                        } as AuthenticatedUserData,
                    })
                    localStorage.removeItem('linkedinToken')
                    navigate(AppRoutes.home)
                }

                navigate(AppRoutes.login)
            }
        }

        setPending(false)
    }

    return (
        <div className="w-full min-h-full flex justify-center items-center">
            <CustomPaper className="flex flex-col w-[50vw] py-6 text-primary overflow-auto">
                <span className="text-2xl">Registro de usuario</span>
                <span className="my-3 text-xl">Información personal</span>
                <div className="h-[140px]">
                    <div className="flex items-center gap-4 h-full">
                        <div
                            className={`ml-2 h-full aspect-square rounded-full outline outline-primary -outline-offset-1 outline-[2px] ${!linkedInUser ? 'cursor-pointer' : ''}`}
                            onClick={() => {
                                if (!linkedInUser) setIsAvatarUploadOpen(true)
                            }}
                        >
                            {personalInfo.image !== '' ? (
                                <img
                                    width="100%"
                                    height="100%"
                                    alt="userImage"
                                    src={personalInfo.image}
                                    className="rounded-full"
                                />
                            ) : (
                                <AvatarPlaceholder />
                            )}
                        </div>
                        <div className="flex flex-col gap-4 w-full">
                            <CustomInput
                                type="text"
                                label="Nombres"
                                name="firstName"
                                value={personalInfo.firstName}
                                onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                                disabled={Boolean(linkedInUser)}
                            />
                            <CustomInput
                                type="text"
                                label="Apellidos"
                                name="lastName"
                                value={personalInfo.lastName}
                                onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                                disabled={Boolean(linkedInUser)}
                            />
                        </div>
                    </div>
                </div>
                <div className="grid grid-cols-2 gap-4 mt-3">
                    <CustomPhoneInput
                        value={personalInfo.phone}
                        onChange={(e) => handleOnChange('phone', e)}
                    />
                    <CustomDatePicker
                        label="Fecha de nacimiento"
                        name="birthdate"
                        value={personalInfo.birthdate}
                        onChange={handleOnChange}
                        maxValue={dayjs().subtract(22, 'year')}
                    />
                    <CustomDropdown
                        label="Nacionalidad"
                        name="nationality"
                        data={Object.keys(Country)}
                        value={personalInfo.nationality}
                        onChange={(e) => handleOnChange(e.target.name, e.target.value as string)}
                    />
                    <CustomRadioButton
                        name="livesAbroad"
                        value={personalInfo.livesAbroad}
                        onChange={(e) =>
                            saveInfo(RegisterFormInfoTypes.Personal, {
                                ...personalInfo,
                                livesAbroad: e.target.value === 'true',
                            })
                        }
                        label="¿Vivís en el extranjero?"
                        className="ml-1 text-[#777777]"
                    />
                </div>
                <FormList<TProfessionalInfo>
                    infoArray={professionalInfo}
                    title="Información Profesional"
                    type={RegisterFormInfoTypes.Professional}
                    dateRef={personalInfo.birthdate}
                />
                <FormList<TEducationalInfo>
                    infoArray={educationalInfo}
                    title="Información Educacional"
                    type={RegisterFormInfoTypes.Educational}
                    dateRef={personalInfo.birthdate}
                />
                <CustomButton
                    className="w-full mt-6 h-[36px]"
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
            </CustomPaper>
            <CustomModal
                isOpen={isAvatarUploadOpen}
                handleClose={() => setIsAvatarUploadOpen(false)}
            >
                <AvatarUploader
                    handleClose={() => setIsAvatarUploadOpen(false)}
                    setAvatarImage={(image?: string) => handleOnChange('image', image!)}
                />
            </CustomModal>
        </div>
    )
}

export default UserForm
