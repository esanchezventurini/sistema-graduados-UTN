import CustomButton from '../../components/Button'
import SearchAbilitiesModal from '../../components/Modal/SearchAbilitiesModal'
import CustomModal from '../../containers/Modal'
import { useState } from 'react'

const ExamplePage = () => {
    const [isModalOpen, setIsModalOpen] = useState<boolean>(false)
    const [abilities, setAbilities] = useState<string[]>([])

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
        </div>
    )
}

export default ExamplePage
