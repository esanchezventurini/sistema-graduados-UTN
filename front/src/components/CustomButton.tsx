import { Button } from '@mui/material'
import { ReactNode } from 'react'

type Props = {
    text: string
    enabled?: boolean
    onClick?: () => void
    className?: string
    startIcon?: ReactNode
}
const CustomButton = ({ text, onClick, className, startIcon, enabled = true }: Props) => {
    return (
        <Button
            variant="contained"
            className={`-:bg-secondary normal-case shadow-[2px_2px_2px_0px_rgba(38,_44,_71,_0.1)] hover:bg-primary hover:text-white disabled:bg-disabled -:px-4 ${className}`}
            disabled={!enabled}
            onClick={onClick}
            startIcon={startIcon}
        >
            {text}
        </Button>
    )
}

export default CustomButton
