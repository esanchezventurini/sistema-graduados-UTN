import { AppBar, Toolbar } from '@mui/material'
import { useLocation, useNavigate } from 'react-router-dom'

const Navbar = () => {
    const { pathname } = useLocation()
    const navigate = useNavigate()
    const hiddenAt = ['login', 'register', 'recover-password', 'recovery-code', 'new-password']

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
                    <Toolbar className="flex justify-between mx-10">
                        <div className="flex gap-4 items-center">
                            <img
                                src="/logo.png"
                                alt="logo"
                                className="h-10 py-3"
                                style={{ filter: 'brightness(0) invert(1)' }}
                            />
                            <span className="text-xl">Sistema de seguimiento de graduados</span>
                        </div>
                        <div
                            className="flex gap-3 items-center cursor-pointer"
                            onClick={() => navigate('/login')}
                        >
                            <img
                                src="/user.jpg"
                                alt="user"
                                className="h-10 w-10 py-3 rounded-[100%]"
                            />
                            <span className="text-xl">Usuario</span>
                        </div>
                    </Toolbar>
                </AppBar>
            )}
        </div>
    )
}

export default Navbar
