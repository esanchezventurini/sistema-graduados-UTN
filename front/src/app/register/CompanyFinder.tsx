import { TextField } from '@mui/material'
import { useEffect, useState } from 'react'
import UtilitiesService from '../../services/UtilitiesService'
import CustomAutocomplete from '../../components/Autocomplete'
import CustomSwitch from '../../components/Switch'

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
        <div className="w-full flex gap-2 items-center">
            <CustomAutocomplete
                value={value}
                inputValue={filter}
                options={
                    companies ??
                    (!!filter
                        ? ['Buscando...']
                        : ['Comenzá a buscar, se mostrarán los primeros 10 resultados'])
                }
                renderInput={(params) => (
                    <TextField
                        {...params}
                        label="Empresa"
                    />
                )}
                getOptionDisabled={(option) =>
                    option === 'Buscando...' ||
                    option === 'Comenzá a buscar, se mostrarán los primeros 10 resultados'
                }
                onInputChange={(e, input) => setFilter(input)}
                onChange={(e, company) => setValue(company ?? '')}
                noOptionsText={companies ? 'No hay resultados' : 'Buscando...'}
                className="mr-2 w-full"
            />
            <CustomSwitch
                value={startsWith}
                onChange={(e) => setStartsWith(e.target.checked)}
            />
            <span className="whitespace-nowrap text-[#777777] mr-1">Búsqueda textual</span>
        </div>
    )
}

export default CompanyFinder
