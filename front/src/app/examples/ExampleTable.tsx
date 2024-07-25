import { ColumnDef, createColumnHelper } from '@tanstack/react-table'
import CustomTable from '../../containers/Table'
import { dateFormatter } from '../../helpers/utils'
import CustomIconButton from '../../components/IconButton'
import VisibilityIcon from '@mui/icons-material/Visibility'
import { UserRoles } from '../../helpers/enums'
import CustomCheckbox from '../../components/Checkbox'
import { useState } from 'react'
import CustomModal from '../../containers/Modal'
import CustomTabs from '../../containers/Tabs'

interface TableType {
    id: number
    fecha: Date
    nombre: string
    apellido: string
    role: number
    options: ''
    checkbox: ''
}

const ExampleTable = () => {
    const [selected, setSelected] = useState<Array<number>>([])
    const [user, setUser] = useState<{ nombre: string; apellido: string }>({
        nombre: '',
        apellido: '',
    })
    const [isOpen, setIsOpen] = useState<boolean>(false)
    const [tab, setTab] = useState<string>('Nombre')

    const handleCheck = (id: number) => {
        setSelected(selected.includes(id) ? selected.filter((x) => x !== id) : [...selected, id])
    }

    const tableData = [
        {
            id: 1,
            fecha: new Date(),
            nombre: 'Ezequiel',
            apellido: 'Sánchez Venturini',
            role: 1,
        },
        {
            id: 2,
            fecha: new Date(),
            nombre: 'Walter',
            apellido: 'Barreiro',
            role: 2,
        },
        {
            id: 3,
            fecha: new Date(),
            nombre: 'Juan Manuel',
            apellido: 'Betbeze',
            role: 2,
        },
        {
            id: 4,
            fecha: new Date(),
            nombre: 'Cristian',
            apellido: 'Pérez',
            role: 2,
        },
        {
            id: 5,
            fecha: new Date(),
            nombre: 'Facundo',
            apellido: 'Bazzi',
            role: 2,
        },
    ] as Array<TableType>

    const columnHelper = createColumnHelper<TableType>()
    const columns: ColumnDef<TableType, any>[] = [
        columnHelper.accessor('checkbox', {
            header: '',
            cell: ({ row }) => (
                <div>
                    <CustomCheckbox
                        className="text-primary"
                        checked={selected.includes(row.original.id)}
                        onChange={() => handleCheck(row.original.id)}
                    />
                </div>
            ),
        }),
        columnHelper.accessor('id', {
            header: 'Id',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary">{getValue<string>()}</div>
            ),
        }),
        columnHelper.accessor('fecha', {
            header: 'Fecha',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary">{dateFormatter(getValue<Date>())}</div>
            ),
        }),
        columnHelper.accessor('nombre', {
            header: 'Nombre',
            cell: ({ getValue, row }) => (
                <div
                    className={`w-[100px] text-sm text-secondary ${selected.includes(row.original.id) ? 'font-bold' : ''}`}
                >
                    {getValue<string>()}
                </div>
            ),
        }),
        columnHelper.accessor('apellido', {
            header: () => 'Apellido',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary">{getValue<string>()}</div>
            ),
        }),
        columnHelper.accessor('role', {
            header: 'Rol',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary">
                    {Object.values(UserRoles).find((x) => x.id === getValue<number>())!.name}
                </div>
            ),
        }),
        columnHelper.accessor('options', {
            header: '',
            cell: ({ row }) => (
                <div className="w-1">
                    <CustomIconButton
                        icon={<VisibilityIcon />}
                        onClick={() => {
                            setUser({
                                nombre: row.original.nombre,
                                apellido: row.original.apellido,
                            })
                            setIsOpen(true)
                        }}
                    />
                </div>
            ),
        }),
    ]

    return (
        <div>
            <div className="mx-10 mt-5">
                <CustomTable
                    columns={columns}
                    data={tableData}
                    pageSize={4}
                    withPagination
                />
            </div>
            <CustomModal
                isOpen={isOpen}
                handleClose={() => {
                    setIsOpen(false)
                    setTab('Nombre')
                }}
            >
                <div className="w-[20vw] flex flex-col justify-center items-center">
                    <CustomTabs
                        tabs={[
                            {
                                value: 'Nombre',
                                label: 'Nombre',
                                content: (
                                    <div className="text-center">
                                        <span className="text-4xl text-secondary font-bold">
                                            {user.nombre}
                                        </span>
                                    </div>
                                ),
                            },
                            {
                                value: 'Apellido',
                                label: 'Apellido',
                                content: (
                                    <div className="text-center">
                                        <span className="text-4xl text-secondary font-bold">
                                            {user.apellido}
                                        </span>
                                    </div>
                                ),
                            },
                        ]}
                        value={tab}
                        setValue={setTab}
                    />
                </div>
            </CustomModal>
        </div>
    )
}

export default ExampleTable
