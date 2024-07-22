import CustomOutput from '../../components/TextOutput'
import { IconButton } from '@mui/material'
import CustomButton from '../../components/Button'
import { useNavigate } from 'react-router-dom'
import { TEducationalInfo, TProfessionalInfo } from '../../hooks/useFormRegister'
import ClearIcon from '@mui/icons-material/Clear'
import { AppRoutes } from '../../helpers/routes'

interface Props<T> {
    title: string
    infoArray: T[]
    handleDeleteItem: (id: string, type: string) => void
    type: string
}

function FormList<T extends TProfessionalInfo | TEducationalInfo>({
    title,
    infoArray,
    handleDeleteItem,
    type,
}: Props<T>) {
    const navigate = useNavigate()
    const addInfoRoute =
        type === 'work' ? AppRoutes.register.workFormEmpty : AppRoutes.register.educationFormEmpty

    return (
        <>
            <span className="mt-4 text-xl">{title}</span>
            {infoArray.length > 0 && (
                <>
                    {infoArray.map((info) => {
                        const updateInfoRoute =
                            type === 'work'
                                ? AppRoutes.register.workForm(info.id)
                                : AppRoutes.register.educationForm(info.id)
                        return (
                            <div
                                key={info.id}
                                className="grid grid-cols-[43vw_auto] gap-4 mt-3 items-center"
                            >
                                <CustomOutput
                                    key={info.id}
                                    primaryText={
                                        ((info as TProfessionalInfo).companyName as string) ??
                                        ((info as TEducationalInfo).school as string)
                                    }
                                    secondaryText={`${info.startDate} - ${info.endingDate}`}
                                    route={updateInfoRoute}
                                />
                                <IconButton
                                    className="h-[5vh]"
                                    onClick={() => handleDeleteItem(info.id, type)}
                                >
                                    <ClearIcon />
                                </IconButton>
                            </div>
                        )
                    })}
                </>
            )}
            <CustomButton
                text={`Agregar ${title}`}
                className="w-full mt-3 h-[36px]"
                onClick={() => navigate(addInfoRoute)}
            />
        </>
    )
}

export default FormList
