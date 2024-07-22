import { ChangeEvent, useContext, useState } from 'react'
import CustomInput from '../../components/TextInput'
import CustomPaper from '../../containers/Paper'
import { RegisterContext } from '../../context/RegisterContext'
import CustomButton from '../../components/Button'
import { useNavigate, useParams } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { DEFAULT_PROFESSIONAL_INFO, TProfessionalInfo } from '../../hooks/useFormRegister'
import { validateFormInfo } from '../../helpers/utils'
import CustomDatePicker from '../../components/DatePicker'

const WorkForm = () => {
    const { id } = useParams()
    const { professionalInfo, saveInfo } = useContext(RegisterContext)
    const navigate = useNavigate()
    const index = parseInt(id as string) - 1
    const [info, setInfo] = useState<TProfessionalInfo>(
        id ? professionalInfo[index] : DEFAULT_PROFESSIONAL_INFO,
    )

    const updateProfessionalInfo = (event: ChangeEvent<HTMLInputElement>) => {
        setInfo((prev) => ({ ...prev, [event.target.name]: event.target.value }))
    }

    const handleDateChange = (name: string, value: string) => {
        setInfo((prev) => ({ ...prev, [name]: value }))
    }

    const handleSubmit = (info: TProfessionalInfo, id: string | undefined) => {
        if (!validateFormInfo(info)) return

        saveInfo(info, 'work', id)
        navigate(AppRoutes.register.form)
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
                    <CustomDatePicker
                        label="Fecha de Inicio"
                        name="startDate"
                        value={info.startDate}
                        onChange={handleDateChange}
                    />
                    <CustomDatePicker
                        label="Fecha de Fin"
                        name="endingDate"
                        value={info.endingDate}
                        onChange={handleDateChange}
                    />
                </div>
                <CustomInput
                    type="text"
                    label="Responsabilidades"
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
                <CustomButton
                    text="Volver"
                    className="w-full mt-6 h-[36px]"
                    onClick={() => navigate(AppRoutes.register.form)}
                    secondary
                />
                <CustomButton
                    text={id ? 'Actualizar' : 'Agregar'}
                    className="w-full mt-6 h-[36px]"
                    onClick={() => handleSubmit(info, id)}
                    disabled={!validateFormInfo(info)}
                />
            </div>
        </CustomPaper>
    )
}

export default WorkForm
