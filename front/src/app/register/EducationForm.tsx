import { ChangeEvent, useContext, useState } from 'react'
import { RegisterContext } from '../../context/RegisterContext'
import { useNavigate, useParams } from 'react-router-dom'
import CustomPaper from '../../containers/Paper'
import CustomInput from '../../components/TextInput'
import CustomButton from '../../components/Button'
import { AppRoutes } from '../../helpers/routes'
import { DEFAULT_EDUCATIONAL_INFO, TEducationalInfo } from '../../hooks/useFormRegister'
import { CircularProgress } from '@mui/material'

const EducationForm = () => {
    const { id } = useParams()
    const { educationalInfo, saveEducationalInfo } = useContext(RegisterContext)
    const navigate = useNavigate()
    const index = parseInt(id as string)

    const [info, setInfo] = useState<TEducationalInfo>(DEFAULT_EDUCATIONAL_INFO)
    const [pending, setPending] = useState<boolean>(false)

    const updateEducationalInfo = (event: ChangeEvent<HTMLInputElement>) => {
        setInfo((prev) => ({ ...prev, [event.target.name]: event.target.value }))
    }

    const handleSubmit = (info: TEducationalInfo, id: string | undefined) => {
        if (Object.values(info).every((x) => x !== '' && x !== 'id')) return

        setPending(true)
        setTimeout(() => {
            saveEducationalInfo(info, id)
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
                    value={id ? educationalInfo[index].degree : info.degree}
                    onChange={updateEducationalInfo}
                />
                <CustomInput
                    type="text"
                    label="Institución"
                    name="school"
                    value={id ? educationalInfo[index].school : info.school}
                    onChange={updateEducationalInfo}
                />
                <CustomInput
                    type="text"
                    label="Carrera"
                    name="carrer"
                    value={id ? educationalInfo[index].carrer : info.carrer}
                    onChange={updateEducationalInfo}
                />
                <div className="grid grid-cols-2 gap-4">
                    <CustomInput
                        type="text"
                        label="Fecha de Inicio"
                        name="startDate"
                        value={id ? educationalInfo[index].startDate : info.startDate}
                        onChange={updateEducationalInfo}
                    />
                    <CustomInput
                        type="text"
                        label="Fecha de Fin"
                        name="endingDate"
                        value={id ? educationalInfo[index].endingDate : info.endingDate}
                        onChange={updateEducationalInfo}
                    />
                </div>
                <CustomInput
                    type="text"
                    label="Pais"
                    name="country"
                    value={id ? educationalInfo[index].country : info.country}
                    onChange={updateEducationalInfo}
                />
            </div>
            <div className="grid grid-cols-2 gap-4">
                {!pending ? (
                    <CustomButton
                        text="Agregar"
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
