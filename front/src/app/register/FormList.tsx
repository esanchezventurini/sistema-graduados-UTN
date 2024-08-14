import { useContext, useState } from 'react'
import { IconButton } from '@mui/material'
import CustomOutput from '../../components/TextOutput'
import CustomButton from '../../components/Button'
import DeleteIcon from '@mui/icons-material/Delete'
import EditIcon from '@mui/icons-material/Edit'
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline'
import CustomModal from '../../containers/Modal'
import EducationForm from './EducationForm'
import WorkForm from './WorkForm'
import { TEducationalInfo, TProfessionalInfo } from '../../hooks/useFormRegister'
import { RegisterContext } from '../../context/RegisterContext'
import { RegisterFormInfoTypes } from '../../helpers/enums'

interface Props<T> {
    title: string
    infoArray: T[]
    type: RegisterFormInfoTypes.Educational | RegisterFormInfoTypes.Professional
    dateRef?: string
}

function FormList<T extends TProfessionalInfo | TEducationalInfo>({
    type,
    title,
    infoArray,
    dateRef,
}: Props<T>) {
    const [isFormOpen, setIsFormOpen] = useState<boolean>(false)
    const [selectedId, setSelectedId] = useState<string>()
    const { deleteInfo } = useContext(RegisterContext)

    const handleAddItem = () => {
        setSelectedId(undefined)
        setIsFormOpen(true)
    }

    const handleEditItem = (id: string) => {
        setSelectedId(id)
        setIsFormOpen(true)
    }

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
                                secondaryText={`${info.startDate} - ${info.endingDate !== '' ? info.endingDate : 'Actualidad'}`}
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
                                    onClick={() => deleteInfo(type, info.id)}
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
                onClick={handleAddItem}
                startIcon={<AddCircleOutlineIcon />}
                secondary
                disabled={dateRef === ''}
            />
            <CustomModal
                isOpen={isFormOpen}
                handleClose={() => setIsFormOpen(false)}
            >
                {type === RegisterFormInfoTypes.Educational ? (
                    <EducationForm
                        handleClose={() => setIsFormOpen(false)}
                        id={selectedId}
                        dateRef={dateRef as string}
                    />
                ) : (
                    <WorkForm
                        handleClose={() => setIsFormOpen(false)}
                        id={selectedId}
                        dateRef={dateRef as string}
                    />
                )}
            </CustomModal>
        </>
    )
}

export default FormList
