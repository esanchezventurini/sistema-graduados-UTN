import React, { useEffect, useState } from 'react'
import CustomPaper from '../../containers/Paper'
import CustomTable from '../../containers/Table'
import CustomModal from '../../containers/Modal'
import TextModal from '../../components/Modal/TextModal'
import { UserDTO, UserEducationalHistoryDTO, UserWorkHistoryDTO } from '../../models/users'
import { useSnackbar } from 'notistack'
import UserService from '../../services/UserService'
import { FetchResponse } from '../../models/shared'
import { ColumnDef, createColumnHelper } from '@tanstack/react-table'
import CustomIconButton from '../../components/IconButton'
import CancelIcon from '@mui/icons-material/Cancel'
import CheckCircleIcon from '@mui/icons-material/CheckCircle'
import VisibilityIcon from '@mui/icons-material/Visibility'
import RejectModal from '../../components/Modal/RejectPostModal'
import PendingUserForm from './PendingUserForm'

interface TableType {
    id: string
    firstName: string
    lastName: string
    picture: string
    email: string
    documentType: string
    documentValue: string
    admin: boolean
    userLinkedinId: string
    dateOfBirth: Date
    phone: string
    nationality: string
    livesAbroad: boolean
    educationalHistories: Array<UserEducationalHistoryDTO>
    workHistories: Array<UserWorkHistoryDTO>
    validated: boolean
    options: ''
}

const GraduatesPage = () => {
    const [users, setUsers] = useState<UserDTO[]>([])
    const [isUserModalOpen, setIsUserModalOpen] = useState<boolean>(false)
    const [mutate, setMutate] = useState<boolean>(false)
    const [selectedUser, setSelectedUser] = useState<UserDTO>()
    const [isApproveUserOpen, setIsApproveUserOpen] = useState<boolean>(false)
    const [isRejectUserOpen, setIsRejectUserOpen] = useState<boolean>(false)
    const { enqueueSnackbar } = useSnackbar()

    useEffect(() => {
        new UserService().getPendingUsers().then((response) => {
            setUsers(response.data)
        })
    }, [mutate])
    console.log(users)
    const tableData: Array<TableType> = users.map((user) => {
        return {
            id: user.id,
            email: user.email,
            documentType: user.documentType,
            documentValue: user.documentValue,
        } as TableType
    })

    const handleAction = async (approve: boolean, object?: { rejectionReason: string }) => {
        let response
        let message
        let closeModal

        if (approve) {
            response = await new UserService().approveUser(selectedUser?.id as string)
            message = 'Graduado pendiente aprobado'
            closeModal = setIsApproveUserOpen
        } else {
            response = await new UserService().rejectUser(selectedUser?.id as string, object!)
            message = 'Graduado pendiente rechazado'
            closeModal = setIsRejectUserOpen
        }

        if ((response as FetchResponse).status === 200) {
            enqueueSnackbar(message, {
                variant: 'success',
                autoHideDuration: 6000,
            })
            setMutate(!mutate)
            closeModal(false)
        } else {
            enqueueSnackbar('Error inesperado', {
                variant: 'error',
                autoHideDuration: 6000,
            })
        }
    }

    const columnHelper = createColumnHelper<TableType>()
    const columns: ColumnDef<TableType, any>[] = [
        columnHelper.accessor('email', {
            header: 'Email',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary">{getValue<string>()}</div>
            ),
        }),
        columnHelper.accessor('documentType', {
            header: 'Tipo de documento',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary">{getValue<string>()}</div>
            ),
        }),
        columnHelper.accessor('documentValue', {
            header: 'Número de documento',
            cell: ({ getValue }) => (
                <div className="text-sm text-secondary">{getValue<string>()}</div>
            ),
        }),
        columnHelper.accessor('options', {
            header: 'Acciones',
            cell: ({ row }) => (
                <div className="flex justify-center w-[100px]">
                    <CustomIconButton
                        icon={<VisibilityIcon />}
                        onClick={() => {
                            const selected = users.find((user) => user.id === row.original.id)
                            setSelectedUser(selected)
                            setIsUserModalOpen(true)
                        }}
                        title="Ver detalles"
                    />
                    <CustomIconButton
                        icon={<CheckCircleIcon />}
                        onClick={() => {
                            const selected = users.find((user) => user.id === row.original.id)
                            console.log(selected)
                            setSelectedUser(selected)
                            setIsApproveUserOpen(true)
                        }}
                        title="Aprobar"
                    />
                    <CustomIconButton
                        icon={<CancelIcon />}
                        onClick={() => {
                            const selected = users.find((user) => user.id === row.original.id)
                            setSelectedUser(selected)
                            setIsRejectUserOpen(true)
                        }}
                        title="Rechazar"
                    />
                </div>
            ),
        }),
    ]

    return (
        <div className="flex flex-col gap-4 w-full">
            <CustomPaper>
                <CustomTable
                    data={tableData}
                    columns={columns}
                />
            </CustomPaper>
            <CustomModal
                isOpen={isUserModalOpen}
                handleClose={() => setIsUserModalOpen(false)}
            >
                <div className="w-[500px] max-h-80">
                    <PendingUserForm
                        info={selectedUser as UserDTO}
                        handleClose={() => setIsUserModalOpen(false)}
                    />
                </div>
            </CustomModal>
            <CustomModal
                isOpen={isApproveUserOpen}
                handleClose={() => setIsApproveUserOpen(false)}
            >
                <TextModal
                    title={'Aprobar Graduado'}
                    content={'¿Estás seguro que deseas aprobar este graduado?'}
                    onAction={() => {
                        handleAction(true)
                    }}
                    onClose={() => setIsApproveUserOpen(false)}
                />
            </CustomModal>
            <CustomModal
                isOpen={isRejectUserOpen}
                handleClose={() => setIsRejectUserOpen(false)}
            >
                <RejectModal
                    title={'Rechazar Graduado'}
                    content={'¿Por qué motivo quieres rechazar este graduado?'}
                    onAction={(object) => handleAction(false, object)}
                    onClose={() => setIsRejectUserOpen(false)}
                />
            </CustomModal>
        </div>
    )
}

export default GraduatesPage
