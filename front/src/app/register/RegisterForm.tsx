import { CircularProgress } from '@mui/material'
import CustomInput from '../../components/TextInput'
import CustomPaper from '../../containers/Paper'
import CustomButton from '../../components/Button'
import { ChangeEvent, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'

const DEFAULT_PERSONAL_INFO = {
    firstName: '',
    lastName: '',
    dni: '',
    birthdate: '',
    phone: '',
    residence: '',
}
type TPersonalInfo = typeof DEFAULT_PERSONAL_INFO

const DEFAULT_PROFESSIONAL_INFO = {
    firstName: '',
    lastName: '',
    dni: '',
    birthdate: '',
    phone: '',
    residence: '',
}
type TProfessionalInfo = typeof DEFAULT_PROFESSIONAL_INFO

const RegisterForm = () => {
    const navigate = useNavigate()
    const [pending, setPending] = useState<boolean>(false)
    const [personalInfo, setPersonalInfo] = useState<TPersonalInfo>(DEFAULT_PERSONAL_INFO)
    const [professionalInfo, setProfessionalInfo] =
        useState<TProfessionalInfo>(DEFAULT_PROFESSIONAL_INFO)

    const handlePersonalInfoChange = (event: ChangeEvent<HTMLInputElement>) => {
        setPersonalInfo((prev) => ({
            ...prev,
            [event.target.name]: event.target.value,
        }))
    }

    const handleProfessionallInfoChange = (event: ChangeEvent<HTMLInputElement>) => {
        setProfessionalInfo((prev) => ({
            ...prev,
            [event.target.name]: event.target.value,
        }))
    }

    const validInfo = () => {
        return (
            Object.values(personalInfo).every((x) => x !== '') &&
            Object.values(professionalInfo).every((x) => x !== '')
        )
    }

    const handleSubmit = () => {
        if (!validInfo()) return

        setPending(true)
        setTimeout(() => {
            navigate(AppRoutes.register.page)
            setPending(false)
        }, 2000)
    }

    return (
        <CustomPaper className="flex flex-col absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[50vw] py-6 text-primary">
            <span className="text-2xl">Registro de usuario</span>
            <span className="my-4 text-xl">Información personal</span>
            <div className="flex gap-5 items-center">
                <div className="ml-2 aspect-square w-40">
                    <img
                        width="100%"
                        height="100%"
                        alt="userImage"
                        src="/user.jpg"
                        className="rounded-full border-solid border-2 border-primary"
                    />
                </div>
                <div className="flex flex-col gap-4 w-full">
                    <CustomInput
                        type="text"
                        label="Nombres"
                        name="firstName"
                        value={personalInfo.firstName}
                        onChange={handlePersonalInfoChange}
                    />
                    <CustomInput
                        type="text"
                        label="Apellidos"
                        name="lastName"
                        value={personalInfo.lastName}
                        onChange={handlePersonalInfoChange}
                    />
                </div>
            </div>
            <div className="grid grid-cols-2 gap-4 mt-3">
                <CustomInput
                    type="text"
                    label="DNI"
                    name="dni"
                    value={personalInfo.dni}
                    onChange={handlePersonalInfoChange}
                />
                <CustomInput
                    type="text"
                    label="Fecha de nacimiento"
                    name="birthdate"
                    value={personalInfo.birthdate}
                    onChange={handlePersonalInfoChange}
                />
                <CustomInput
                    type="text"
                    label="Teléfono"
                    name="phone"
                    value={personalInfo.phone}
                    onChange={handlePersonalInfoChange}
                />
                <CustomInput
                    type="text"
                    label="Lugar de residencia"
                    name="residence"
                    value={personalInfo.residence}
                    onChange={handlePersonalInfoChange}
                />
            </div>
            <span className="mt-6 text-xl">Información profesional</span>
            <div className="grid grid-cols-2 gap-4 mt-4">
                <CustomInput
                    type="text"
                    label="Nombres"
                    name="firstName"
                    value={professionalInfo.firstName}
                    onChange={handleProfessionallInfoChange}
                />
                <CustomInput
                    type="text"
                    label="Apellidos"
                    name="lastName"
                    value={professionalInfo.lastName}
                    onChange={handleProfessionallInfoChange}
                />
                <CustomInput
                    type="text"
                    label="DNI"
                    name="dni"
                    value={professionalInfo.dni}
                    onChange={handleProfessionallInfoChange}
                />
                <CustomInput
                    type="text"
                    label="Fecha de nacimiento"
                    name="birthdate"
                    value={professionalInfo.birthdate}
                    onChange={handleProfessionallInfoChange}
                />
                <CustomInput
                    type="text"
                    label="Teléfono"
                    name="phone"
                    value={professionalInfo.phone}
                    onChange={handleProfessionallInfoChange}
                />
                <CustomInput
                    type="text"
                    label="Lugar de residencia"
                    name="residence"
                    value={professionalInfo.residence}
                    onChange={handleProfessionallInfoChange}
                />
            </div>
            {!pending ? (
                <CustomButton
                    text="Enviar"
                    className="w-full mt-6 h-[36px]"
                    onClick={handleSubmit}
                    disabled={!validInfo()}
                />
            ) : (
                <CustomButton
                    className="w-full mt-6 h-[36px]"
                    disabled
                >
                    <CircularProgress
                        className="text-primary"
                        size={24}
                    />
                </CustomButton>
            )}
        </CustomPaper>
    )
}

export default RegisterForm
