import { Autocomplete, AutocompleteProps, createTheme, ThemeProvider } from '@mui/material'

interface Props extends AutocompleteProps<string, false, false, boolean, 'div'> {
    className?: string
}
const CustomAutocomplete = ({ className, ...restOfProps }: Props) => {
    const theme = createTheme({
        palette: {
            primary: {
                main: '#434a73',
            },
        },
    })

    return (
        <ThemeProvider theme={theme}>
            <Autocomplete
                className={className}
                {...restOfProps}
            />
        </ThemeProvider>
    )
}

export default CustomAutocomplete
