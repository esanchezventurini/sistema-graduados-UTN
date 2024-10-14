import { ColumnDef, createColumnHelper } from '@tanstack/react-table'
import CustomTable from '../../containers/Table'
import { useEffect, useState } from 'react'
import UserService from '../../services/UserService'
import { UserDTO } from '../../models/users'
import { dateFormatter } from '../../helpers/utils'

const ExampleUserTable = () => {
    const [users, setUsers] = useState<Array<UserDTO>>([])

    useEffect(() => {
        new UserService().getAllUsers().then((response) => {
            if (response.status !== 200) return
            setUsers(response.data)
        })
    }, [])

    const columnHelper = createColumnHelper<UserDTO>()
    const columns: ColumnDef<UserDTO, any>[] = [
        columnHelper.accessor('id', {
            header: 'Id',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary">{getValue<string>()}</div>
            ),
        }),
        columnHelper.accessor('firstName', {
            header: 'Nombre',
            cell: ({ row }) => (
                <div className="text-sm text-secondary">{`${row.original.firstName} ${row.original.lastName}`}</div>
            ),
        }),
        columnHelper.accessor('email', {
            header: 'Email',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary">{getValue<string>()}</div>
            ),
        }),
        columnHelper.accessor('dateOfBirth', {
            header: 'Fecha de nacimiento',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary">
                    {dateFormatter(new Date(getValue<string>()))}
                </div>
            ),
        }),
        columnHelper.accessor('workHistories', {
            header: 'Experiencias laborales',
            cell: ({ row }) => (
                <div className="text-sm text-secondary">{row.original.workHistories.length}</div>
            ),
        }),
        columnHelper.accessor('educationalHistories', {
            header: 'Registros educativos',
            cell: ({ row }) => (
                <div className="text-sm text-secondary">
                    {row.original.educationalHistories.length}
                </div>
            ),
        }),
    ]

    return (
        <div>
            <CustomTable
                columns={columns}
                data={users}
                pageSize={5}
                withPagination
            />
        </div>
    )
}

export default ExampleUserTable
