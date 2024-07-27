import { useState } from 'react'
import { CustomSelect, CustomSelectMultiple } from '../../components/Select'
import CustomDropdown from '../../components/Dropdown'

interface ExampleType {
    id: number
    name: string
    date: Date
}

const ExampleSelectObject = () => {
    const [selected, setSelected] = useState<ExampleType>()
    const [multiple, setMultiple] = useState<Array<ExampleType>>([])
    const [texto, setTexto] = useState<string>('')

    const exampleData = [
        {
            id: 1111,
            name: 'Uno',
            date: new Date(),
        },
        {
            id: 2222,
            name: 'Dos',
            date: new Date(),
        },
        {
            id: 3333,
            name: 'Tres',
            date: new Date(),
        },
        {
            id: 4444,
            name: 'Cuatro',
            date: new Date(),
        },
        {
            id: 5555,
            name: 'Cinco',
            date: new Date(),
        },
    ] as Array<ExampleType>

    return (
        <div className="grid grid-cols-3 gap-x-6">
            <div className="flex flex-col gap-1">
                <span>Seleccionado: {selected?.id}</span>
                <CustomSelect<ExampleType>
                    label="Seleccionar uno"
                    accessor="name"
                    data={exampleData}
                    value={selected}
                    onChange={(x) => setSelected(x)}
                    addClear
                />
            </div>
            <div className="flex flex-col gap-1">
                <span>Seleccionados: {multiple.map((x) => x.id).toString()}</span>
                <CustomSelectMultiple<ExampleType>
                    label="Seleccionar multiple"
                    accessor="name"
                    data={exampleData}
                    value={multiple}
                    onChange={setMultiple}
                />
            </div>
            <div className="flex flex-col gap-1">
                <span>Dropdown: {texto}</span>
                <CustomDropdown
                    label="Seleccionar texto"
                    data={exampleData.map((x) => x.name)}
                    value={texto}
                    onChange={(e) => setTexto(e.target.value as string)}
                    name="xD"
                />
            </div>
        </div>
    )
}

export default ExampleSelectObject
