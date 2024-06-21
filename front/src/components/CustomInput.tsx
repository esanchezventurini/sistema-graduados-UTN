import { TextField } from '@mui/material'
import { ChangeEventHandler } from 'react'

type Props = {
    label: string
    type: string
    placeholder: string
    onChange?: ChangeEventHandler<HTMLTextAreaElement | HTMLInputElement> | (() => void)
    value: string
    errorText?: string
    className?: string
    name?: string
}
const CustomInput = ({
    label,
    placeholder,
    name,
    className,
    value,
    onChange,
    errorText,
}: Props) => {
    return (
        <TextField
            label={label}
            value={value}
            placeholder={placeholder}
            name={name}
            className={`${className}`}
            onChange={onChange}
            helperText={errorText}
            InputLabelProps={{
                shrink: true,
                sx: {
                    '&.Mui-focused': {
                        color: '#434a73',
                    },
                },
            }}
            sx={{
                '& .MuiOutlinedInput-root': {
                    '&.MuiOutlinedInput-root:hover .MuiOutlinedInput-notchedOutline': {
                        borderColor: '#434a73',
                    },
                    '&.Mui-focused .MuiOutlinedInput-notchedOutline': {
                        borderColor: '#434a73',
                        color: 'red',
                    },
                },
                '&:hover label': {
                    color: '#434a73',
                },
            }}
        />
    )
}

export default CustomInput
