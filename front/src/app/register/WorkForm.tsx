import { useContext, useState } from 'react'
import CustomInput from '../../components/TextInput'
import CustomPaper from '../../containers/Paper'
import { RegisterContext } from '../../context/RegisterContext'
import CustomButton from '../../components/Button'
import { dateParser, validateFormInfo } from '../../helpers/utils'
import CustomDatePicker from '../../components/DatePicker'
import CustomCheckbox from '../../components/Checkbox'
import { DEFAULT_PROFESSIONAL_INFO, TProfessionalInfo } from '../../hooks/useFormRegister'
import { Country, RegisterFormInfoTypes } from '../../helpers/enums'
import CustomDropdown from '../../components/Dropdown'
import dayjs from 'dayjs'

interface Props {
    handleClose: () => void
    id?: string
    dateRef: string
}
const WorkForm = ({ handleClose, id, dateRef }: Props) => {
    const index = parseInt(id as string) - 1
    const { professionalInfo, saveInfo } = useContext(RegisterContext)
    const [present, setPresent] = useState<boolean>(
        id ? professionalInfo[index].endingDate === '' : false,
    )
    const [info, setInfo] = useState<TProfessionalInfo>(
        id ? professionalInfo[index] : DEFAULT_PROFESSIONAL_INFO,
    )

    const handleOnChange = (name: string, value: string) => {
        setInfo((prev) => ({ ...prev, [name]: value }))
    }

    const validateForm = () => {
        return validateFormInfo(info) && (info.endingDate !== '' || present)
    }

    const handleSubmit = (info: TProfessionalInfo, id: string | undefined) => {
        if (!validateForm()) return

        saveInfo(RegisterFormInfoTypes.Professional, info, id)
        handleClose()
    }

    const handlePresentCheckbox = (checked: boolean) => {
        setPresent(checked)
        if (checked) handleOnChange('endingDate', '')
    }

    return (
        <CustomPaper className="flex flex-col absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[45vw] py-6 text-primary">
            <span className="text-xl">Información Profesional</span>
            <div className="grid gap-4 mt-4">
                <CustomInput
                    type="text"
                    label="Empresa"
                    name="companyName"
                    value={info.companyName}
                    onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                />
                <CustomInput
                    type="text"
                    label="Rol"
                    name="job"
                    value={info.job}
                    onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                />
                <div className="grid grid-cols-[auto_120px] gap-4">
                    <div className="grid grid-cols-2 gap-4">
                        <CustomDatePicker
                            label="Fecha de Inicio"
                            name="startDate"
                            value={info.startDate}
                            onChange={handleOnChange}
                            minValue={dayjs(
                                dateParser(dateRef).setFullYear(
                                    dateParser(dateRef).getFullYear() + 18,
                                ),
                            )}
                        />
                        <CustomDatePicker
                            label="Fecha de Fin"
                            name="endingDate"
                            value={info.endingDate}
                            onChange={handleOnChange}
                            disabled={present || info.startDate === ''}
                            minValue={dayjs(dateParser(info.startDate as string))}
                        />
                    </div>
                    <div className="flex justify-between items-center text-[#777777]">
                        Actualidad
                        <CustomCheckbox
                            checked={present}
                            className="text-[#666666]"
                            onChange={(e) => handlePresentCheckbox(e.target.checked)}
                        />
                    </div>
                </div>
                <CustomInput
                    type="text"
                    label="Responsabilidades"
                    name="responsabilities"
                    value={info.responsabilities}
                    onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                />
                <CustomDropdown
                    label="País"
                    name="country"
                    data={Object.keys(Country)}
                    value={info.country ?? ''}
                    onChange={(e) => handleOnChange(e.target.name, e.target.value as string)}
                />
            </div>
            <div className="grid grid-cols-2 gap-4">
                <CustomButton
                    text="Volver"
                    className="w-full mt-6 h-[36px]"
                    onClick={handleClose}
                    secondary
                />
                <CustomButton
                    text={id ? 'Actualizar' : 'Agregar'}
                    className="w-full mt-6 h-[36px]"
                    onClick={() => handleSubmit(info, id)}
                    disabled={!validateForm()}
                />
            </div>
        </CustomPaper>
    )
}

export default WorkForm
