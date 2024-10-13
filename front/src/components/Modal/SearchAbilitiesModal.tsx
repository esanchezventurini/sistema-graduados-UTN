import { Chip, CircularProgress, IconButton } from '@mui/material'
import ClearIcon from '@mui/icons-material/Clear'
import { useEffect, useState } from 'react'
import CustomInput from '../TextInput'
import NoResults from '../../containers/NoResults'
import UtilitiesService from '../../services/UtilitiesService'
import CustomCheckbox from '../Checkbox'
import CustomSwitch from '../Switch'

interface Props {
    text: string
    handleClose: () => void
    selectedAbilities: string[]
    setSelectedAbility: (ability: string) => void
}
const SearchAbilitiesModal = ({
    text,
    selectedAbilities,
    setSelectedAbility,
    handleClose,
}: Props) => {
    const [abilities, setAbilities] = useState<string[] | null>()
    const [filter, setFilter] = useState<string>('')
    const [startsWith, setStartsWith] = useState<boolean>(false)

    useEffect(() => {
        if (!filter) {
            setAbilities(undefined)
            return
        }

        setAbilities(null)
        const timeout = setTimeout(() => {
            new UtilitiesService().getAbilities(filter, startsWith).then((response) => {
                if (response.status !== 200) return
                setAbilities(response.data)
            })
        }, 1500)

        return () => clearTimeout(timeout)
    }, [filter, startsWith])

    const abilityDisplay = (ability: string) => {
        return (
            <div className="flex gap-2 items-center">
                <CustomCheckbox
                    checked={selectedAbilities.includes(ability)}
                    onChange={(e) => setSelectedAbility(ability)}
                />
                <span>{ability}</span>
            </div>
        )
    }

    return (
        <div className="flex flex-col w-[40vw] max-h-[72vh] gap-2 p-2">
            <div className="flex items-center">
                <label className="text-secondary font-semibold">{text}</label>
                <IconButton
                    onClick={handleClose}
                    className="ml-auto p-0 text-primary"
                >
                    <ClearIcon />
                </IconButton>
            </div>
            <div
                className={`flex gap-1 items-center ${selectedAbilities.length > 0 ? 'my-4' : ''} flex-wrap`}
            >
                {selectedAbilities.map((ability) => (
                    <div key={`selected${ability}`}>
                        <Chip
                            label={ability}
                            onDelete={() => setSelectedAbility(ability)}
                            className="bg-primary text-white"
                            sx={{
                                '& .MuiChip-deleteIcon': {
                                    color: 'white',
                                },
                                '&:hover .MuiChip-deleteIcon': {
                                    color: 'white',
                                },
                            }}
                        />
                    </div>
                ))}
            </div>
            <div className="flex gap-2 w-full items-center">
                <CustomInput
                    type="text"
                    name="filter"
                    value={filter}
                    label="Buscar"
                    placeholder="Se mostrarán los primeros 10 resultados"
                    onChange={(event) => setFilter(event.target.value)}
                    className="w-full mr-2"
                />
                <CustomSwitch
                    value={startsWith}
                    onChange={(e) => setStartsWith(e.target.checked)}
                />
                <span className="whitespace-nowrap">Búsqueda textual</span>
            </div>
            {!!abilities ? (
                abilities.length > 0 ? (
                    <div className="flex flex-col">
                        {abilities.map((ability) => (
                            <div key={`filtered${ability}`}>{abilityDisplay(ability)}</div>
                        ))}
                    </div>
                ) : (
                    <NoResults />
                )
            ) : (
                abilities === null && (
                    <CircularProgress
                        className="text-primary ml-4 mb-3 mt-6"
                        size={36}
                    />
                )
            )}
        </div>
    )
}

export default SearchAbilitiesModal
