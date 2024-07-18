import { StandardTextFieldProps, TextField } from '@mui/material'

interface Props extends StandardTextFieldProps {
    errorText?: string
    className?: string
}
const CustomInput = ({ className, errorText, ...restOfProps }: Props) => {
    return (
        <TextField
            className={`${className}`}
            helperText={errorText}
            error={!!errorText}
            InputLabelProps={{
                sx: {
                    '&.Mui-focused': {
                        color: '#434a73',
                        fontWeight: 500,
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
            {...restOfProps}
        />
    )
}

export default CustomInput
