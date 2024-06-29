import { FormControl, InputLabel, MenuItem, Select, SelectChangeEvent } from '@mui/material'
import { createTheme, ThemeProvider } from '@mui/material/styles'

const theme = createTheme({
    palette: {
        primary: {
            main: '#434a73',
        },
    },
})

type Props = {
    label: string
    data: Array<string>
    value: string | Array<string>
    onChange: (value: SelectChangeEvent<string | Array<string>>) => void
    name: string
    className?: string
    multiple?: boolean
    disabled?: boolean
}
const CustomDropdown = ({ label, data, className, ...restOfProps }: Props) => {
    return (
        <FormControl className="my-2">
            <ThemeProvider theme={theme}>
                <InputLabel
                    className="bg-white"
                    id="demo-simple-select-label"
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
                                maxHeight: '208px',
                            },
                        },
                    }}
                    className={`${className}`}
                    color="primary"
                    id="demo-simple-select"
                    label={label}
                    labelId="demo-simple-select-label"
                    {...restOfProps}
                >
                    {data.map((valueData) => (
                        <MenuItem
                            key={valueData}
                            className="w-full"
                            value={valueData}
                        >
                            {valueData}
                        </MenuItem>
                    ))}
                </Select>
            </ThemeProvider>
        </FormControl>
    )
}

export default CustomDropdown
