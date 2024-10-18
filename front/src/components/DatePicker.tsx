import FormControl from '@mui/material/FormControl'
import { AdapterDayjs } from '@mui/x-date-pickers/AdapterDayjs'
import { DatePicker } from '@mui/x-date-pickers/DatePicker'
import { LocalizationProvider } from '@mui/x-date-pickers/LocalizationProvider'
import dayjs from 'dayjs'
import 'dayjs/locale/en-gb'

type DatePickerProps = {
    name?: string
    label: string
    value?: string
    onChange?: (name: string, value: string) => void
    errorText?: string
    size?: 'small' | 'medium'
    maxValue?: dayjs.Dayjs
    minValue?: dayjs.Dayjs
    disabled?: boolean
    disableManualInput?: boolean
    onlyMonthAndYear?: boolean
}

function CustomDatePicker({
    name,
    label,
    value,
    onChange,
    errorText,
    size = 'medium',
    disabled = false,
    maxValue,
    minValue,
    disableManualInput = false,
    onlyMonthAndYear = false,
}: DatePickerProps) {
    return (
        <FormControl fullWidth>
            <LocalizationProvider
                adapterLocale="en-gb"
                dateAdapter={AdapterDayjs}
            >
                <DatePicker
                    views={onlyMonthAndYear ? ['year', 'month'] : undefined}
                    maxDate={maxValue}
                    minDate={minValue}
                    slotProps={{
                        textField: {
                            variant: 'outlined',
                            error: !!errorText,
                            helperText: errorText,
                            size,
                            InputLabelProps: {
                                sx: {
                                    '&.Mui-focused': {
                                        color: '#434a73',
                                        fontWeight: 500,
                                    },
                                },
                            },
                            inputProps: {
                                readOnly: disableManualInput,
                            },
                        },
                        inputAdornment: { sx: { marginRight: '1.5%' } },
                    }}
                    sx={{
                        '& .MuiOutlinedInput-root': {
                            '&.Mui-focused .MuiOutlinedInput-notchedOutline': {
                                borderColor: '#434a73',
                            },
                            '&.MuiOutlinedInput-root:hover .MuiOutlinedInput-notchedOutline': {
                                borderColor: '#434a73',
                            },
                        },
                        '&:hover label': {
                            color: '#434a73',
                        },
                        '.MuiPickersDay-today': {
                            color: '#1565c0',
                            borderRadius: '20px',
                            borderWidth: '0px',
                            borderColor: '#2196f3',
                            border: '0px solid',
                            backgroundColor: '#90caf9',
                        },
                    }}
                    label={label}
                    value={value ? dayjs(value, 'DD-MM-YYYY') : null}
                    onChange={(newValue) => {
                        newValue &&
                            onChange &&
                            name &&
                            onChange(name, newValue?.format('DD/MM/YYYY'))
                    }}
                    disabled={disabled}
                    className={disabled ? 'pointer-events-none' : ''}
                />
            </LocalizationProvider>
        </FormControl>
    )
}

export default CustomDatePicker
