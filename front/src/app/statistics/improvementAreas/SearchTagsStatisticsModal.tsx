import { Chip, CircularProgress, IconButton } from '@mui/material'
import ClearIcon from '@mui/icons-material/Clear'
import { useEffect, useState } from 'react'
import UtilitiesService from '../../../services/UtilitiesService'
import CustomCheckbox from '../../../components/Checkbox'
import CustomSwitch from '../../../components/Switch'
import CustomInput from '../../../components/TextInput'
import NoResults from '../../../containers/NoResults'

interface Props {
    text: string
    handleClose: () => void
    selectedTags: string[]
    setSelectedTag: (tag: string) => void
    type: 'abilities' | 'companies' | 'jobTitles'
}
const SearchTagsStatisticsModal = ({
    text,
    handleClose,
    selectedTags,
    setSelectedTag,
    type,
}: Props) => {
    const [tags, setTags] = useState<string[] | null>()
    const [filter, setFilter] = useState<string>('')
    const [startsWith, setStartsWith] = useState<boolean>(false)

    useEffect(() => {
        if (!filter) {
            setTags(undefined)
            return
        }

        setTags(null)
        const timeout = setTimeout(() => {
            if (type === 'abilities') {
                new UtilitiesService().getAbilities(filter, startsWith).then((response) => {
                    if (response.status !== 200) return
                    setTags(response.data)
                })
            } else if (type === 'companies') {
                new UtilitiesService().getCompanies(filter, startsWith).then((response) => {
                    if (response.status !== 200) return
                    setTags(response.data)
                })
            } else {
                new UtilitiesService().getJobTitles(filter, startsWith).then((response) => {
                    if (response.status !== 200) return
                    setTags(response.data)
                })
            }
        }, 1500)

        return () => clearTimeout(timeout)
    }, [filter, startsWith, type])

    const tagDisplay = (tag: string) => {
        return (
            <div className="flex gap-2 items-center">
                <CustomCheckbox
                    checked={selectedTags.includes(tag)}
                    onChange={(e) => setSelectedTag(tag)}
                />
                <span>{tag}</span>
            </div>
        )
    }

    return (
        <div className="flex flex-col w-[50vw] md:w-[40vw] max-h-[50vh] md:max-h-[72vh] gap-1 md:gap-2 md:p-2">
            <div className="flex items-center">
                <label className="text-secondary font-semibold text-sm md:text-base">{text}</label>
                <IconButton
                    onClick={handleClose}
                    className="ml-auto p-0 text-primary"
                >
                    <ClearIcon />
                </IconButton>
            </div>
            <div
                className={`flex gap-1 items-center ${selectedTags.length > 0 ? 'my-2 md:my-4' : ''} flex-wrap`}
            >
                {selectedTags.map((tag) => (
                    <div
                        key={`selected${tag}`}
                        className="flex w-full"
                    >
                        <Chip
                            label={tag}
                            onDelete={() => setSelectedTag(tag)}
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
            <div className="flex flex-col md:flex-row gap-2 w-full items-center">
                <CustomInput
                    type="text"
                    name="filter"
                    value={filter}
                    label="Buscar"
                    placeholder="Se mostrarán los primeros 10 resultados"
                    onChange={(event) => setFilter(event.target.value)}
                    className="w-full mr-2"
                />
                <div className="flex items-center">
                    <CustomSwitch
                        value={startsWith}
                        onChange={(e) => setStartsWith(e.target.checked)}
                    />
                    <span className="whitespace-nowrap">Búsqueda textual</span>
                </div>
            </div>
            {!!tags ? (
                tags.length > 0 ? (
                    <div className="flex flex-col gap-1 md:gap-0">
                        {tags.map((tag) => (
                            <div key={`filtered${tag}`}>{tagDisplay(tag)}</div>
                        ))}
                    </div>
                ) : (
                    <NoResults />
                )
            ) : (
                tags === null && (
                    <div className="flex w-full justify-center">
                        <CircularProgress
                            className="text-primary md:ml-2 mb-2 md:mb-3 mt-3 md:mt-6"
                            size={36}
                        />
                    </div>
                )
            )}
        </div>
    )
}

export default SearchTagsStatisticsModal
