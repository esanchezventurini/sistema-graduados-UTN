import { CircularProgress } from '@mui/material'
import CustomInput from '../../components/TextInput'
import CustomPaper from '../../containers/Paper'
import CustomButton from '../../components/Button'
import { useContext, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { RegisterContext } from '../../context/RegisterContext'
import CustomDatePicker from '../../components/DatePicker'
import AvatarUploader, { AvatarPlaceholder } from './imageUploader/AvatarUploader'
import CustomModal from '../../containers/Modal'
import FormList from './FormList'
import {
    RegisterFormInfoTypes,
    TEducationalInfo,
    TProfessionalInfo,
} from '../../hooks/useFormRegister'

const RegisterForm = () => {
    const navigate = useNavigate()
    const [pending, setPending] = useState<boolean>(false)
    const { personalInfo, professionalInfo, educationalInfo, saveInfo, deleteInfo } =
        useContext(RegisterContext)
    const [isAvatarUploadOpen, setIsAvatarUploadOpen] = useState<boolean>(false)

    const validInfo = () => {
        return (
            Object.values(personalInfo).every((x) => x !== '') &&
            professionalInfo.length > 0 &&
            educationalInfo.length > 0
        )
    }

    const handleOnChange = (name: string, value: string) => {
        const newInfo = { ...personalInfo, [name]: value }
        saveInfo(RegisterFormInfoTypes.Personal, newInfo)
    }

    const handleSubmit = () => {
        if (!validInfo()) return

        setPending(true)
        setTimeout(() => {
            console.log(personalInfo)
            navigate(AppRoutes.login)
            setPending(false)
        }, 2000)
    }

    return (
        <div className="w-full min-h-full flex justify-center items-center">
            <CustomPaper className="flex flex-col w-[50vw] py-6 text-primary overflow-auto">
                <span className="text-2xl">Registro de usuario</span>
                <span className="my-3 text-xl">Información personal</span>
                <div className="h-[140px]">
                    <div className="flex items-center gap-4 h-full">
                        <div
                            className="ml-2 h-full aspect-square rounded-full outline
                             outline-primary -outline-offset-1 outline-[2px] cursor-pointer"
                            onClick={() => setIsAvatarUploadOpen(true)}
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
                            />
                            <CustomInput
                                type="text"
                                label="Apellidos"
                                name="lastName"
                                value={personalInfo.lastName}
                                onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                            />
                        </div>
                    </div>
                </div>
                <div className="grid grid-cols-2 gap-4 mt-3">
                    <CustomInput
                        type="text"
                        label="DNI"
                        name="dni"
                        value={personalInfo.dni}
                        onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                    />
                    <CustomDatePicker
                        label="Fecha de nacimiento"
                        name="birthdate"
                        value={personalInfo.birthdate}
                        onChange={handleOnChange}
                    />
                    <CustomInput
                        type="text"
                        label="Teléfono"
                        name="phone"
                        value={personalInfo.phone}
                        onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                    />
                    <CustomInput
                        type="text"
                        label="Lugar de residencia"
                        name="residence"
                        value={personalInfo.residence}
                        onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                    />
                </div>
                <FormList<TProfessionalInfo>
                    title="Información Profesional"
                    infoArray={professionalInfo}
                    handleDeleteItem={(id: string) =>
                        deleteInfo(RegisterFormInfoTypes.Professional, id)
                    }
                    type={RegisterFormInfoTypes.Professional}
                />
                <FormList<TEducationalInfo>
                    title="Información Educacional"
                    infoArray={educationalInfo}
                    handleDeleteItem={(id: string) =>
                        deleteInfo(RegisterFormInfoTypes.Educational, id)
                    }
                    type={RegisterFormInfoTypes.Educational}
                />
                <CustomButton
                    className="w-full mt-6 h-[36px]"
                    onClick={handleSubmit}
                    disabled={!validInfo() || pending}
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

export default RegisterForm
