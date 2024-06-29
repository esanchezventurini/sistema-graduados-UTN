import { FormControl, InputLabel, MenuItem, Select, SelectChangeEvent } from '@mui/material'

type SelectProps<T> = {
    label: string
    accessor: keyof T
    data: Array<T>
    value: T | undefined
    onChange: (value: T | undefined) => void
    name?: string
    className?: string
    errorText?: string
    addClear?: boolean
    sort?: boolean
    disabled?: boolean
}
export function CustomSelect<T>({
    label,
    accessor,
    data,
    value,
    onChange,
    name = 'name',
    className,
    errorText,
    addClear = false,
    sort = false,
    disabled = false,
}: SelectProps<T>) {
    const setObjectValue = (event: SelectChangeEvent) => {
        const selected =
            addClear && event.target.value === '-1'
                ? undefined
                : data.at(Number(event.target.value))
        onChange(selected)
    }

    const getDataStrings = () => {
        const strings = data.map((x) => x[accessor]) as Array<string>
        return sort ? strings.sort() : strings
    }

    return (
        <FormControl
            fullWidth
            className="my-2"
            error={!!errorText}
        >
            <InputLabel
                id={label}
                sx={{
                    '&.MuiFormLabel-root.MuiInputLabel-root.Mui-focused': {
                        color: '#434a73',
                        fontWeight: 500,
                    },
                }}
            >
                {label}
            </InputLabel>
            <Select
                MenuProps={{
                    autoFocus: false,
                    sx: {
                        overflowY: 'scroll',
                        overflowX: 'scroll',
                    },
                    PaperProps: {
                        sx: {
                            maxHeight: '207px',
                        },
                    },
                }}
                className={`${className}`}
                disabled={disabled}
                error={!!errorText}
                id="demo-simple-select"
                label={label}
                labelId={label}
                name={name}
                sx={{
                    '&.Mui-focused .MuiOutlinedInput-notchedOutline': {
                        borderColor: '#434a73',
                    },
                    '&:hover .MuiOutlinedInput-notchedOutline': {
                        borderColor: '#434a73',
                    },
                }}
                value={
                    value
                        ? getDataStrings()
                              .indexOf(value[accessor] as string)!
                              .toString()
                        : ''
                }
                onChange={setObjectValue}
            >
                {addClear && <MenuItem value="-1">Limpiar</MenuItem>}
                {getDataStrings().map((dataString, index) => (
                    <MenuItem
                        value={index.toString()}
                        key={dataString}
                    >
                        {dataString}
                    </MenuItem>
                ))}
            </Select>
        </FormControl>
    )
}

// -----------------------

type SelectMultipleProps<T> = {
    label: string
    accessor: keyof T
    data: Array<T>
    value: Array<T>
    onChange: (value: Array<T>) => void
    name?: string
    className?: string
    errorText?: string
    sort?: boolean
    disabled?: boolean
}
export function CustomSelectMultiple<T>({
    label,
    accessor,
    data,
    value,
    onChange,
    name = 'name',
    className,
    errorText,
    sort = false,
    disabled = false,
}: SelectMultipleProps<T>) {
    const setObjectValue = (event: SelectChangeEvent<Array<string>>) => {
        const values = event.target.value as Array<string>
        const selected = values.map((x) => data.at(Number(x))!)
        onChange(selected)
    }

    const getDataStrings = () => {
        const strings = data.map((x) => x[accessor]) as Array<string>
        return sort ? strings.sort() : strings
    }

    return (
        <FormControl
            fullWidth
            className="my-2"
            error={!!errorText}
        >
            <InputLabel
                id={label}
                sx={{
                    '&.MuiFormLabel-root.MuiInputLabel-root.Mui-focused': {
                        color: '#434a73',
                        fontWeight: 500,
                    },
                }}
            >
                {label}
            </InputLabel>
            <Select
                MenuProps={{
                    autoFocus: false,
                    sx: {
                        overflowY: 'scroll',
                        overflowX: 'scroll',
                    },
                    PaperProps: {
                        sx: {
                            maxHeight: '207px',
                        },
                    },
                }}
                className={`${className}`}
                disabled={disabled}
                error={!!errorText}
                id="demo-simple-select"
                label={label}
                labelId={label}
                name={name}
                sx={{
                    '&.Mui-focused .MuiOutlinedInput-notchedOutline': {
                        borderColor: '#434a73',
                    },
                    '&:hover .MuiOutlinedInput-notchedOutline': {
                        borderColor: '#434a73',
                    },
                }}
                value={
                    value
                        ? value.map((x) =>
                              getDataStrings()
                                  .indexOf(x[accessor] as string)!
                                  .toString(),
                          )
                        : []
                }
                onChange={setObjectValue}
                multiple
            >
                {getDataStrings().map((dataString, index) => (
                    <MenuItem
                        value={index.toString()}
                        key={dataString}
                    >
                        {dataString}
                    </MenuItem>
                ))}
            </Select>
        </FormControl>
    )
}
