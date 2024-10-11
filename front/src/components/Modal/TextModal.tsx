import CustomButton from '../Button'
import { CircularProgress, IconButton } from '@mui/material'
import ClearIcon from '@mui/icons-material/Clear'

interface Props {
    title: string
    content: string
    onAction: () => void
    onClose: () => void
    pending?: boolean
}

const TextModal = ({ title, content, onAction, onClose, pending = false }: Props) => {
    return (
        <div className="flex flex-col gap-2">
            <div className="flex items-center">
                <label className="text-secondary font-semibold">{title}</label>
                <IconButton
                    onClick={onClose}
                    className="ml-auto p-0 text-primary"
                >
                    <ClearIcon />
                </IconButton>
            </div>
            <p>{content}</p>
            <CustomButton
                onClick={onAction}
                className="h-[36px]"
                disabled={pending}
            >
                {pending ? (
                    <CircularProgress
                        size={24}
                        className="text-secondary"
                    />
                ) : (
                    'Aceptar'
                )}
            </CustomButton>
        </div>
    )
}

export default TextModal
