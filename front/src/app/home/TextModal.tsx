import React from 'react'
import CustomButton from '../../components/Button'
import { IconButton } from '@mui/material'
import ClearIcon from '@mui/icons-material/Clear'

interface Props {
    title: string
    content: string
    onAction: () => void
    onClose: () => void
}

const TextModal = ({ title, content, onAction, onClose }: Props) => {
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
                text="Aceptar"
                onClick={onAction}
                className="h-[36px]"
            />
        </div>
    )
}

export default TextModal
