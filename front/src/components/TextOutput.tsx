import { InputAdornment, StandardTextFieldProps, styled, TextField } from '@mui/material'
import { useNavigate } from 'react-router-dom'

interface Props extends StandardTextFieldProps {
    primaryText: string
    secondaryText: string
    errorText?: string
    className?: string
    route?: string
}

const BlueText = styled('p')(({ theme }) => ({
    color: theme.palette.primary.main,
}))

const GrayText = styled('p')(({ theme }) => ({
    color: theme.palette.text.secondary,
    fontSize: '0.8rem',
}))

const CustomOutput = ({
    className,
    primaryText,
    secondaryText,
    errorText,
    route,
    ...restOfProps
}: Props) => {
    const navigate = useNavigate()

    return (
        <TextField
            className={`${className}`}
            helperText={errorText}
            error={!!errorText}
            multiline
            InputLabelProps={{
                sx: {
                    '&.Mui-focused': {
                        color: '#434a73',
                        fontWeight: 500,
                    },
                },
            }}
            onClick={() => {
                if (route) navigate(route)
            }}
            InputProps={{
                readOnly: true,
                startAdornment: (
                    <div>
                        <BlueText>{primaryText}</BlueText>
                        <InputAdornment position="start">
                            <GrayText>{secondaryText}</GrayText>
                        </InputAdornment>
                    </div>
                ),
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

export default CustomOutput
