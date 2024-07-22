import { Button, ButtonProps } from '@mui/material'
import { ReactNode } from 'react'

interface Props extends ButtonProps {
    text?: string
    className?: string
    children?: ReactNode
    secondary?: boolean
}
const CustomButton = ({ text, className, children, secondary = false, ...restOfProps }: Props) => {
    return (
        <Button
            variant="contained"
            className={`normal-case shadow-[2px_2px_2px_0px_rgba(38,_44,_71,_0.1)] hover:bg-primary hover:text-white disabled:bg-disabled -:px-4 ${secondary ? 'bg-optional text-secondary' : '-:bg-secondary text-white'} ${className}`}
            {...restOfProps}
        >
            {text}
            {children}
        </Button>
    )
}

export default CustomButton
