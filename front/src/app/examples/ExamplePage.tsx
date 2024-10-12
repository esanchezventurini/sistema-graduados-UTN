import CustomButton from '../../components/Button'
import SearchAbilitiesModal from '../../components/Modal/SearchAbilitiesModal'
import CustomModal from '../../containers/Modal'
import { useState } from 'react'
import JobTitleFinder from '../register/JobTitleFinder'

const ExamplePage = () => {
    const [isModalOpen, setIsModalOpen] = useState<boolean>(false)
    const [abilities, setAbilities] = useState<string[]>([])
    const [job, setJob] = useState<string>('')

    return (
        <div className="flex flex-col gap-4 w-full">
            <CustomButton
                className="w-fit"
                onClick={() => setIsModalOpen(true)}
            >
                Elegir habilidades
            </CustomButton>
            Habilidades: {abilities.join(', ')}
            <CustomModal
                isOpen={isModalOpen}
                handleClose={() => setIsModalOpen(false)}
            >
                <SearchAbilitiesModal
                    text="Seleccionar habilidades"
                    handleClose={() => setIsModalOpen(false)}
                    selectedAbilities={abilities}
                    setSelectedAbility={(ability: string) =>
                        setAbilities((prev) =>
                            prev.includes(ability)
                                ? prev.filter((x) => x !== ability)
                                : [...prev, ability],
                        )
                    }
                />
            </CustomModal>
            <JobTitleFinder
                value={job}
                setValue={setJob}
            />
        </div>
    )
}

export default ExamplePage
