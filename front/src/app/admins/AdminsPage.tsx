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
import SettingsIcon from '@mui/icons-material/Settings'
import ConfigurationForm from './ConfigurationForm'

const AdminsPage = () => {
    const [isNewAdminModalOpen, setIsNewAdminModalOpen] = useState<boolean>(false)
    const [isConfigModalOpen, setIsConfigModalOpen] = useState<boolean>(false)

    return (
        <div className="w-full">
            {isRootAdmin() ? (
                <div>
                    <CustomPaper className="flex flex-col">
                        <div className="flex justify-between items-center  mb-4">
                            <span className="text-2xl text-primary font-semibold">
                                Administradores
                            </span>
                            <div className="flex gap-4">
                                <CustomButton
                                    text="Crear administrador"
                                    onClick={() => setIsNewAdminModalOpen(true)}
                                    startIcon={<AddCircleOutlineIcon />}
                                    secondary
                                />
                                <CustomButton
                                    text="Configurar universidad"
                                    onClick={() => setIsConfigModalOpen(true)}
                                    startIcon={<SettingsIcon />}
                                    secondary
                                />
                            </div>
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
            <CustomModal
                isOpen={isConfigModalOpen}
                handleClose={() => setIsConfigModalOpen(false)}
            >
                <ConfigurationForm handleClose={() => setIsConfigModalOpen(false)} />
            </CustomModal>
        </div>
    )
}

export default AdminsPage
