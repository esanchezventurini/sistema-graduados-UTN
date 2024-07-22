import CustomOutput from '../../components/TextOutput'
import { IconButton } from '@mui/material'
import CustomButton from '../../components/Button'
import { useNavigate } from 'react-router-dom'
import { TEducationalInfo, TProfessionalInfo } from '../../hooks/useFormRegister'
import DeleteIcon from '@mui/icons-material/Delete'
import EditIcon from '@mui/icons-material/Edit'
import { AppRoutes } from '../../helpers/routes'
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline'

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

    const handleEditItem = (id: string) =>
        navigate(
            type === 'work'
                ? AppRoutes.register.workForm(id)
                : AppRoutes.register.educationForm(id),
        )

    return (
        <>
            <span className="mt-4 text-xl">{title}</span>
            {infoArray.length > 0 && (
                <>
                    {infoArray.map((info) => (
                        <div
                            key={`${type}${info.id}`}
                            className="grid grid-cols-[auto_100px] gap-6 mt-3 items-center"
                        >
                            <CustomOutput
                                key={info.id}
                                primaryText={
                                    ((info as TProfessionalInfo).companyName as string) ??
                                    ((info as TEducationalInfo).school as string)
                                }
                                secondaryText={`${info.startDate} - ${info.endingDate}`}
                                className="pointer-events-none"
                            />
                            <div className="w-fit flex gap-4">
                                <IconButton
                                    className="p-2"
                                    onClick={() => handleEditItem(info.id)}
                                >
                                    <EditIcon />
                                </IconButton>
                                <IconButton
                                    className="p-2"
                                    onClick={() => handleDeleteItem(info.id, type)}
                                >
                                    <DeleteIcon />
                                </IconButton>
                            </div>
                        </div>
                    ))}
                </>
            )}
            <CustomButton
                text={`Agregar ${title}`}
                className="w-full mt-3 h-[36px]"
                onClick={() => navigate(addInfoRoute)}
                startIcon={<AddCircleOutlineIcon />}
                secondary
            />
        </>
    )
}

export default FormList
