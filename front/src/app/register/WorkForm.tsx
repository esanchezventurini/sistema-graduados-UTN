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
import CustomIconButton from '../../components/IconButton'
import EditIcon from '@mui/icons-material/Edit'
import SearchAbilitiesModal from '../../components/Modal/SearchAbilitiesModal'
import CustomModal from '../../containers/Modal'
import { Chip } from '@mui/material'
import JobTitleFinder from './JobTitleFinder'
import CompanyFinder from './CompanyFinder'

interface Props {
    handleClose: () => void
    id?: string
    dateRef: string
}
const WorkForm = ({ handleClose, id, dateRef }: Props) => {
    const index = parseInt(id as string) - 1
    const { professionalInfo, saveInfo } = useContext(RegisterContext)
    const [isAbilitiesModalOpen, setIsAbilitiesModalOpen] = useState<boolean>(false)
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
                {/* <CustomInput
                    type="text"
                    label="Empresa"
                    name="companyName"
                    value={info.companyName}
                    onChange={(e) => handleOnChange(e.target.name, e.target.value)}
                /> */}
                <CompanyFinder
                    value={info.companyName ?? ''}
                    setValue={(companyName) => handleOnChange('companyName', companyName)}
                />
                <JobTitleFinder
                    value={info.job ?? ''}
                    setValue={(job) => handleOnChange('job', job)}
                />
                <div className="grid grid-cols-[auto_120px] gap-4">
                    <div className="grid grid-cols-2 gap-4">
                        <CustomDatePicker
                            label="Fecha de Inicio"
                            name="startDate"
                            value={info.startDate}
                            onChange={handleOnChange}
                            maxValue={dayjs(Date.now())}
                        />
                        <CustomDatePicker
                            label="Fecha de Fin"
                            name="endingDate"
                            value={info.endingDate}
                            onChange={handleOnChange}
                            disabled={present || info.startDate === ''}
                            minValue={dayjs(dateParser(info.startDate as string))}
                            maxValue={dayjs(Date.now())}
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
                <div className="flex gap-2 items-center text-[#777777] ml-1 -my-1">
                    <span className="text-base">Aptitudes</span>
                    <CustomIconButton
                        className="h-fit text-gray"
                        icon={<EditIcon />}
                        onClick={() => setIsAbilitiesModalOpen(true)}
                    />
                </div>
                {info.abilities && info.abilities.length > 0 ? (
                    <div className="flex gap-1 items-center flex-wrap ml-1">
                        {info.abilities.map((ability) => (
                            <div key={`selected${ability}`}>
                                <Chip label={ability} />
                            </div>
                        ))}
                    </div>
                ) : (
                    <span className="ml-1 text-[#777777]">
                        Seleccioná las aptitudes o habilidades que relaciones con esta experiencia
                        (opcional).
                    </span>
                )}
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
            <CustomModal
                isOpen={isAbilitiesModalOpen}
                handleClose={() => setIsAbilitiesModalOpen(false)}
            >
                <SearchAbilitiesModal
                    text="Seleccionar aptitudes"
                    handleClose={() => setIsAbilitiesModalOpen(false)}
                    selectedAbilities={info.abilities ?? []}
                    setSelectedAbility={(ability: string) =>
                        setInfo((prev) => ({
                            ...prev,
                            abilities: prev.abilities?.includes(ability)
                                ? prev.abilities.filter((x) => x !== ability)
                                : [...(prev.abilities ?? []), ability],
                        }))
                    }
                />
            </CustomModal>
        </CustomPaper>
    )
}

export default WorkForm
