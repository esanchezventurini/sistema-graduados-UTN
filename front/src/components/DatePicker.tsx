import FormControl from '@mui/material/FormControl'
import { AdapterDayjs } from '@mui/x-date-pickers/AdapterDayjs'
import { DatePicker } from '@mui/x-date-pickers/DatePicker'
import { LocalizationProvider } from '@mui/x-date-pickers/LocalizationProvider'
import dayjs from 'dayjs'
import 'dayjs/locale/es-mx'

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
    onlyYear?: boolean
    clearable?: boolean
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
    onlyYear = false,
    clearable = false,
}: DatePickerProps) {
    return (
        <FormControl fullWidth>
            <LocalizationProvider
                adapterLocale="es-mx"
                dateAdapter={AdapterDayjs}
            >
                <DatePicker
                    views={onlyYear ? ['year'] : onlyMonthAndYear ? ['year', 'month'] : undefined}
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
                        field: { clearable: clearable },
                        inputAdornment: { sx: { marginRight: '1.5%' } },
                        desktopPaper: onlyYear
                            ? { sx: { maxHeight: '292px', paddingTop: '10px' } }
                            : {},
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
                        ;(newValue || clearable) &&
                            onChange &&
                            name &&
                            onChange(name, newValue?.format('DD/MM/YYYY') ?? '')
                    }}
                    disabled={disabled}
                    className={disabled ? 'pointer-events-none' : ''}
                />
            </LocalizationProvider>
        </FormControl>
    )
}

export default CustomDatePicker
