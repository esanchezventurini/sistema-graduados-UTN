import { ChangeEvent, useContext, useState } from 'react'
import { RegisterContext } from '../../context/RegisterContext'
import { useNavigate, useParams } from 'react-router-dom'
import CustomPaper from '../../containers/Paper'
import CustomInput from '../../components/TextInput'
import CustomButton from '../../components/Button'
import { AppRoutes } from '../../helpers/routes'
import { DEFAULT_EDUCATIONAL_INFO, TEducationalInfo } from '../../hooks/useFormRegister'
import { CircularProgress } from '@mui/material'
import { validateFormInfo } from '../../helpers/utils'

const EducationForm = () => {
    const { id } = useParams()
    const { educationalInfo, saveInfo } = useContext(RegisterContext)
    const navigate = useNavigate()
    const index = parseInt(id as string) - 1
    const [info, setInfo] = useState<TEducationalInfo>(
        id ? educationalInfo[index] : DEFAULT_EDUCATIONAL_INFO,
    )
    const [pending, setPending] = useState<boolean>(false)

    const updateEducationalInfo = (event: ChangeEvent<HTMLInputElement>) => {
        setInfo((prev) => ({ ...prev, [event.target.name]: event.target.value }))
    }

    const handleSubmit = (info: TEducationalInfo, id: string | undefined) => {
        if (!validateFormInfo(info)) return

        setPending(true)
        setTimeout(() => {
            saveInfo(info, 'education', id)
            navigate(AppRoutes.register.form)
            setPending(false)
        }, 2000)
    }

    return (
        <CustomPaper className="flex flex-col absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[50vw] py-6 text-primary">
            <span className="text-xl">Información Educativa</span>
            <div className="grid gap-4 mt-4">
                <CustomInput
                    type="text"
                    label="Nivel"
                    name="degree"
                    value={info.degree}
                    onChange={updateEducationalInfo}
                />
                <CustomInput
                    type="text"
                    label="Institución"
                    name="school"
                    value={info.school}
                    onChange={updateEducationalInfo}
                />
                <CustomInput
                    type="text"
                    label="Carrera"
                    name="carrer"
                    value={info.carrer}
                    onChange={updateEducationalInfo}
                />
                <div className="grid grid-cols-2 gap-4">
                    <CustomInput
                        type="text"
                        label="Fecha de Inicio"
                        name="startDate"
                        value={info.startDate}
                        onChange={updateEducationalInfo}
                    />
                    <CustomInput
                        type="text"
                        label="Fecha de Fin"
                        name="endingDate"
                        value={info.endingDate}
                        onChange={updateEducationalInfo}
                    />
                </div>
                <CustomInput
                    type="text"
                    label="Pais"
                    name="country"
                    value={info.country}
                    onChange={updateEducationalInfo}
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

export default EducationForm
