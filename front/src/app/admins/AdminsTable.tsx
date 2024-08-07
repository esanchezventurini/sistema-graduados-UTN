import { ColumnDef, createColumnHelper } from '@tanstack/react-table'
import CustomTable from '../../containers/Table'
import { useEffect, useState } from 'react'
import UserService from '../../services/UserService'
import { UserDTO } from '../../models/users'
import DeleteForeverIcon from '@mui/icons-material/DeleteForever'
import CustomIconButton from '../../components/IconButton'

const AdminsTable = () => {
    const [admins, setAdmins] = useState<Array<UserDTO>>([])

    useEffect(() => {
        new UserService().getAllUsers().then((response) => {
            if (response.status !== 200) return
            setAdmins(response.data)
        })
    }, [])

    const handleRemoveAdmin = (id: string) => {
        // enviar
        console.log('delete admin ' + id)
    }

    const columnHelper = createColumnHelper<UserDTO>()
    const columns: ColumnDef<UserDTO, any>[] = [
        columnHelper.accessor('firstName', {
            header: 'Nombre',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary w-[200px]">{getValue<string>()}</div>
            ),
        }),
        columnHelper.accessor('lastName', {
            header: 'Apellido',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary w-[200px]">{getValue<string>()}</div>
            ),
        }),
        columnHelper.accessor('email', {
            header: 'Email',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary w-[200px]">{getValue<string>()}</div>
            ),
        }),
        columnHelper.accessor('id', {
            header: '',
            cell: ({ getValue }) => (
                <div className="w-4">
                    <CustomIconButton
                        icon={<DeleteForeverIcon />}
                        onClick={() => handleRemoveAdmin(getValue<string>())}
                    />
                </div>
            ),
        }),
    ]

    return (
        <div>
            <CustomTable
                columns={columns}
                data={admins}
                pageSize={10}
                withPagination
            />
        </div>
    )
}

export default AdminsTable
