import { CircularProgress, IconButton } from '@mui/material'
import CustomInput from '../../components/TextInput'
import CustomPaper from '../../containers/Paper'
import CustomButton from '../../components/Button'
import { useContext, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { RegisterContext } from '../../context/RegisterContext'
import CustomOutput from '../../components/TextOutput'
import ClearIcon from '@mui/icons-material/Clear'

const RegisterForm = () => {
    const navigate = useNavigate()
    const [pending, setPending] = useState<boolean>(false)
    const {
        personalInfo,
        professionalInfo,
        educationalInfo,
        updatePersonalInfo,
        savePersonalInfo,
        deleteProfessionalInfo,
        deleteEducationalInfo,
    } = useContext(RegisterContext)

    const validInfo = () => {
        return (
            Object.values(personalInfo).every((x) => x !== '') &&
            professionalInfo.length > 0 &&
            educationalInfo.length > 0
        )
    }

    const handleSubmit = () => {
        if (!validInfo()) return

        setPending(true)
        setTimeout(() => {
            savePersonalInfo(personalInfo)
            navigate(AppRoutes.register.page)
            setPending(false)
        }, 2000)
    }

    return (
        <CustomPaper className="flex flex-col absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[50vw] py-6 text-primary max-h-[90vh] overflow-auto">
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
                <CustomInput
                    type="text"
                    label="Fecha de nacimiento"
                    name="birthdate"
                    value={personalInfo.birthdate}
                    onChange={updatePersonalInfo}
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
            <span className="mt-4 text-xl">Información Profesional</span>
            {professionalInfo.length > 0 && (
                <div className="grid grid-cols-[43vw_auto] gap-4 mt-3 items-center">
                    {professionalInfo.map((info) => (
                        <>
                            <CustomOutput
                                key={info.id}
                                primaryText={info.companyName as string}
                                secondaryText={`${info.startDate} - ${info.endingDate}`}
                                route={AppRoutes.register.workForm(info.id)}
                            />
                            <IconButton
                                className="h-[5vh]"
                                onClick={() => deleteProfessionalInfo(info.id)}
                            >
                                <ClearIcon />
                            </IconButton>
                        </>
                    ))}
                </div>
            )}
            <CustomButton
                text="Agregar Información Profesional"
                className="w-full mt-3 h-[36px]"
                onClick={() => navigate(AppRoutes.register.workFormEmpty)}
            />
            <span className="mt-4 text-xl">Información Educativa</span>
            {educationalInfo.length > 0 && (
                <div className="grid grid-cols-[43vw_auto] gap-4 mt-3 items-center">
                    {educationalInfo.map((info) => (
                        <>
                            <CustomOutput
                                key={info.id}
                                primaryText={info.school as string}
                                secondaryText={`${info.startDate} - ${info.endingDate}`}
                                route={AppRoutes.register.educationForm(info.id)}
                            />
                            <IconButton
                                className="h-[5vh]"
                                onClick={() => deleteEducationalInfo(info.id)}
                            >
                                <ClearIcon />
                            </IconButton>
                        </>
                    ))}
                </div>
            )}
            <CustomButton
                text="Agregar Información Educativa"
                className="w-full mt-3 h-[36px]"
                onClick={() => navigate(AppRoutes.register.educationFormEmpty)}
            />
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
