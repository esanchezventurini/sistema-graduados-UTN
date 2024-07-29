import { AppBar, ListItemIcon, Menu, MenuItem, Toolbar } from '@mui/material'
import { useLocation, useNavigate } from 'react-router-dom'
import useAuthUser from 'react-auth-kit/hooks/useAuthUser'
import useSignOut from 'react-auth-kit/hooks/useSignOut'
import ExpandMoreIcon from '@mui/icons-material/ExpandMore'
import LogoutIcon from '@mui/icons-material/Logout'
import CustomIconButton from './IconButton'
import { MouseEvent, useState } from 'react'
import { AuthenticatedUserData } from '../models/auth'

const Navbar = () => {
    const { pathname } = useLocation()
    const hiddenAt = ['login', 'register', 'recover-password', 'recovery-code', 'new-password']
    const userData: AuthenticatedUserData | null = useAuthUser()

    const showNavbar = () => {
        return hiddenAt.every((path) => !pathname.includes(path))
    }

    return (
        <div>
            {showNavbar() && (
                <AppBar
                    position="static"
                    className="bg-secondary shadow-none h-[64px]"
                >
                    <Toolbar className="flex justify-between">
                        <div className="flex gap-4 items-center">
                            <img
                                src="/logo.png"
                                alt="logo"
                                className="h-10 py-3"
                                style={{ filter: 'brightness(0) invert(1)' }}
                            />
                            <span className="text-xl">Sistema de seguimiento de graduados</span>
                        </div>
                        <div className="flex gap-1 items-center">
                            <img
                                src={userData?.picture !== '' ? userData?.picture : '/user.jpg'}
                                alt="user"
                                className="h-10 w-10 py-3 rounded-[100%] mr-2"
                            />
                            <span className="text-lg">{userData?.fullName ?? 'Usuario'}</span>
                            <AccountMenu />
                        </div>
                    </Toolbar>
                </AppBar>
            )}
        </div>
    )
}

const AccountMenu = () => {
    const [anchorEl, setAnchorEl] = useState<null | HTMLElement>(null)
    const openMenu = Boolean(anchorEl)
    const navigate = useNavigate()
    const signOut = useSignOut()

    const handleOpen = (event: MouseEvent<HTMLButtonElement>) => {
        setAnchorEl(event.currentTarget)
    }

    const handleLogOut = () => {
        signOut()
        navigate('/login')
    }

    return (
        <div>
            <CustomIconButton
                icon={<ExpandMoreIcon className="text-white" />}
                onClick={handleOpen}
            />
            <Menu
                MenuListProps={{
                    'aria-labelledby': 'basic-button',
                    className: 'bg-secondary text-white',
                    sx: {
                        width: anchorEl?.offsetWidth ?? 'auto',
                        minWidth: '180px',
                    },
                }}
                anchorEl={anchorEl}
                id="basic-menu"
                open={openMenu}
                onClose={() => setAnchorEl(null)}
                slotProps={{ paper: { sx: { backgroundColor: '#333752' } } }}
                sx={{ marginTop: '5px' }}
            >
                <MenuItem
                    onClick={handleLogOut}
                    className="bg-secondary"
                >
                    <ListItemIcon>
                        <LogoutIcon
                            className="text-white"
                            fontSize="small"
                        />
                    </ListItemIcon>
                    <span>Cerrar Sesión</span>
                </MenuItem>
            </Menu>
        </div>
    )
}

export default Navbar
