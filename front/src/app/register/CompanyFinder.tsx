import { TextField } from '@mui/material'
import { useEffect, useState } from 'react'
import UtilitiesService from '../../services/UtilitiesService'
import CustomAutocomplete from '../../components/Autocomplete'
import CustomSwitch from '../../components/Switch'
import { normalizeString } from '../../helpers/utils'

interface Props {
    value: string
    setValue: (jobTitle: string) => void
}
const CompanyFinder = ({ value, setValue }: Props) => {
    const [companies, setCompanies] = useState<string[] | null>()
    const [filter, setFilter] = useState<string>('')
    const [startsWith, setStartsWith] = useState<boolean>(false)

    useEffect(() => {
        if (!filter) {
            setCompanies(undefined)
            return
        }

        setCompanies(null)
        const timeout = setTimeout(() => {
            new UtilitiesService().getCompanies(filter, startsWith).then((response) => {
                if (response.status !== 200) return
                setCompanies(response.data)
            })
        }, 1500)

        return () => clearTimeout(timeout)
    }, [filter, startsWith])

    return (
        <div className="w-full flex gap-1 md:gap-2 items-center">
            <CustomAutocomplete
                value={value}
                inputValue={filter}
                options={
                    companies
                        ? companies.length > 0
                            ? companies
                            : [filter]
                        : !!filter
                          ? ['Buscando...']
                          : ['Comenzá a buscar, o podés agregarla si no se encuentra.']
                }
                filterOptions={(options) => {
                    return options.filter(
                        (x) =>
                            (startsWith
                                ? normalizeString(x.toLowerCase()).startsWith(
                                      normalizeString(filter.toLowerCase()),
                                  )
                                : normalizeString(x.toLowerCase()).includes(
                                      normalizeString(filter.toLowerCase()),
                                  )) || x === filter,
                    )
                }}
                renderInput={(params) => (
                    <TextField
                        {...params}
                        label="Empresa"
                    />
                )}
                getOptionDisabled={(option) =>
                    option === 'Buscando...' ||
                    option === 'Comenzá a buscar, o podés agregarla si no se encuentra.'
                }
                renderOption={(props, option) => {
                    const { ...optionProps } = props
                    return (
                        <li
                            key={option}
                            {...optionProps}
                        >
                            {option === filter && companies!.length === 0
                                ? `Agregar "${filter}"`
                                : option}
                        </li>
                    )
                }}
                onInputChange={(e, input) => setFilter(input)}
                onChange={(e, company) => setValue(company ?? '')}
                noOptionsText={companies ? 'No hay resultados' : 'Buscando...'}
                className="mr-2 w-full"
                selectOnFocus
            />
            <div className="flex flex-col md:flex-row gap-1 md:gap-2 items-center">
                <CustomSwitch
                    value={startsWith}
                    onChange={(e) => setStartsWith(e.target.checked)}
                />
                <span className="whitespace-nowrap text-[#777777] ml-2 md:ml-0 md:mr-1 text-xs md:text-base">
                    Búsqueda textual
                </span>
            </div>
        </div>
    )
}

export default CompanyFinder
