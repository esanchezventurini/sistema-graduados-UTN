import { Navigate } from 'react-router-dom'
import { isRootAdmin } from '../../helpers/utils'
import { AppRoutes } from '../../helpers/routes'
import CustomPaper from '../../containers/Paper'
import CustomButton from '../../components/Button'
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline'
import CustomModal from '../../containers/Modal'
import { useState } from 'react'
import NewAdminForm from './NewAdminForm'
import AdminsTable from './AdminsTable'

const AdminsPage = () => {
    const [isNewAdminModalOpen, setIsNewAdminModalOpen] = useState<boolean>(false)

    return (
        <div className="w-full">
            {isRootAdmin() ? (
                <div>
                    <CustomPaper className="flex flex-col">
                        <div className="flex justify-between items-center  mb-4">
                            <span className="text-2xl text-primary font-semibold">
                                Administradores
                            </span>
                            <CustomButton
                                text="Crear administrador"
                                onClick={() => setIsNewAdminModalOpen(true)}
                                startIcon={<AddCircleOutlineIcon />}
                                secondary
                            />
                        </div>
                        <AdminsTable />
                    </CustomPaper>
                </div>
            ) : (
                <Navigate to={AppRoutes.home} />
            )}
            <CustomModal
                isOpen={isNewAdminModalOpen}
                handleClose={() => setIsNewAdminModalOpen(false)}
            >
                <NewAdminForm handleClose={() => setIsNewAdminModalOpen(false)} />
            </CustomModal>
        </div>
    )
}

export default AdminsPage
