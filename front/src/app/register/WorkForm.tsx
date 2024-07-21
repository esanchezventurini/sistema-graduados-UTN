import { ChangeEvent, useContext, useState } from 'react'
import CustomInput from '../../components/TextInput'
import CustomPaper from '../../containers/Paper'
import { RegisterContext } from '../../context/RegisterContext'
import CustomButton from '../../components/Button'
import { useNavigate, useParams } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { DEFAULT_PROFESSIONAL_INFO, TProfessionalInfo } from '../../hooks/useFormRegister'
import { CircularProgress } from '@mui/material'

const WorkForm = () => {
    const { id } = useParams()
    const { professionalInfo, saveProfessionalInfo } = useContext(RegisterContext)
    const navigate = useNavigate()
    const index = parseInt(id as string) - 1
    const [info, setInfo] = useState<TProfessionalInfo>(
        id ? professionalInfo[index] : DEFAULT_PROFESSIONAL_INFO,
    )
    const [pending, setPending] = useState<boolean>(false)

    const updateProfessionalInfo = (event: ChangeEvent<HTMLInputElement>) => {
        setInfo((prev) => ({ ...prev, [event.target.name]: event.target.value }))
    }

    const validateInfo = (info: TProfessionalInfo) => {
        const fieldsNonEmpty = Object.entries(info).every(([key, value]) => {
            if (key === 'id') return true
            return value !== ''
        })

        return fieldsNonEmpty
    }

    const handleSubmit = (info: TProfessionalInfo, id: string | undefined) => {
        if (!validateInfo(info)) return

        setPending(true)
        setTimeout(() => {
            saveProfessionalInfo(info, id)
            navigate(AppRoutes.register.form)
            setPending(false)
        }, 2000)
    }

    return (
        <CustomPaper className="flex flex-col absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[50vw] py-6 text-primary">
            <span className="text-xl">Información Profesional</span>
            <div className="grid gap-4 mt-4">
                <CustomInput
                    type="text"
                    label="Empresa"
                    name="companyName"
                    value={info.companyName}
                    onChange={updateProfessionalInfo}
                />
                <CustomInput
                    type="text"
                    label="Rol"
                    name="job"
                    value={info.job}
                    onChange={updateProfessionalInfo}
                />
                <div className="grid grid-cols-2 gap-4">
                    <CustomInput
                        type="text"
                        label="Fecha de Inicio"
                        name="startDate"
                        value={info.startDate}
                        onChange={updateProfessionalInfo}
                    />
                    <CustomInput
                        type="text"
                        label="Fecha de Fin"
                        name="endingDate"
                        value={info.endingDate}
                        onChange={updateProfessionalInfo}
                    />
                </div>
                <CustomInput
                    type="text"
                    label="Responabilidades"
                    name="responsabilities"
                    value={info.responsabilities}
                    onChange={updateProfessionalInfo}
                />
                <CustomInput
                    type="text"
                    label="Logros"
                    name="achievements"
                    value={info.achievements}
                    onChange={updateProfessionalInfo}
                />
            </div>
            <div className="grid grid-cols-2 gap-4">
                {!pending ? (
                    <CustomButton
                        text={id ? 'Actualizar' : 'Agregar'}
                        className="w-full mt-6 h-[36px]"
                        onClick={() => handleSubmit(info, id)}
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
                <CustomButton
                    text="Volver"
                    className="w-full mt-6 h-[36px]"
                    onClick={() => navigate(AppRoutes.register.form)}
                />
            </div>
        </CustomPaper>
    )
}

export default WorkForm
