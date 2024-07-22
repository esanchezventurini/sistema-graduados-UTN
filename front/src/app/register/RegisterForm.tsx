import { CircularProgress } from '@mui/material'
import CustomInput from '../../components/TextInput'
import CustomPaper from '../../containers/Paper'
import CustomButton from '../../components/Button'
import { useContext, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { RegisterContext } from '../../context/RegisterContext'
import FormList from './FormList'
import { TEducationalInfo, TProfessionalInfo } from '../../hooks/useFormRegister'
import CustomDatePicker from '../../components/DatePicker'

const RegisterForm = () => {
    const navigate = useNavigate()
    const [pending, setPending] = useState<boolean>(false)
    const {
        personalInfo,
        professionalInfo,
        educationalInfo,
        updatePersonalInfo,
        savePersonalInfo,
        deleteInfo,
    } = useContext(RegisterContext)

    const validInfo = () => {
        return (
            Object.values(personalInfo).every((x) => x !== '') &&
            professionalInfo.length > 0 &&
            educationalInfo.length > 0
        )
    }

    const handleBirthdateChange = (name: string, value: string) => {
        const newInfo = { ...personalInfo, [name]: value }
        savePersonalInfo(newInfo)
    }

    const handleSubmit = () => {
        if (!validInfo()) return

        setPending(true)
        setTimeout(() => {
            savePersonalInfo(personalInfo)
            navigate(AppRoutes.login)
            setPending(false)
        }, 2000)
    }

    return (
        <div className="w-full min-h-full flex justify-center items-center">
            <CustomPaper className="flex flex-col w-[50vw] py-6 text-primary overflow-auto">
                <span className="text-2xl">Registro de usuario</span>
                <span className="my-3 text-xl">Información personal</span>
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
                            onChange={updatePersonalInfo}
                        />
                        <CustomInput
                            type="text"
                            label="Apellidos"
                            name="lastName"
                            value={personalInfo.lastName}
                            onChange={updatePersonalInfo}
                        />
                    </div>
                </div>
                <div className="grid grid-cols-2 gap-4 mt-3">
                    <CustomInput
                        type="text"
                        label="DNI"
                        name="dni"
                        value={personalInfo.dni}
                        onChange={updatePersonalInfo}
                    />
                    <CustomDatePicker
                        label="Fecha de nacimiento"
                        name="birthdate"
                        value={personalInfo.birthdate}
                        onChange={handleBirthdateChange}
                    />
                    <CustomInput
                        type="text"
                        label="Teléfono"
                        name="phone"
                        value={personalInfo.phone}
                        onChange={updatePersonalInfo}
                    />
                    <CustomInput
                        type="text"
                        label="Lugar de residencia"
                        name="residence"
                        value={personalInfo.residence}
                        onChange={updatePersonalInfo}
                    />
                </div>
                <FormList<TProfessionalInfo>
                    title="Información Profesional"
                    infoArray={professionalInfo}
                    handleDeleteItem={deleteInfo}
                    type="work"
                />
                <FormList<TEducationalInfo>
                    title="Información Educacional"
                    infoArray={educationalInfo}
                    handleDeleteItem={deleteInfo}
                    type="education"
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
        </div>
    )
}

export default RegisterForm
