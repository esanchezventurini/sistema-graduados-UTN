import './App.css'
import { BrowserRouter, Route, Routes, Navigate } from 'react-router-dom'
import { StyledEngineProvider, ThemeProvider, createTheme } from '@mui/material'
import Navbar from '../components/Navbar'
import Sidebar from '../components/Sidebar'
import { AppRoutes } from '../helpers/routes'
import {
    HomePage,
    LoginPage,
    RegisterPage,
    RecoverPasswordPage,
    RecoveryCodePage,
    NewPasswordPage,
} from '.'
import { SnackbarKey, SnackbarProvider } from 'notistack'
import { AuthContext as AuthProvider } from '../context/AuthContext'
import { CloseSnackbarButton } from '../helpers/utils'
import RecoverPasswordProvider from '../context/RecoverPasswordContext'

function App() {
    const theme = createTheme({
        typography: {
            fontFamily: 'Inter',
        },
    })

    const publicRoutes = [
        {
            path: AppRoutes.root,
            element: <Navigate to={AppRoutes.login} />,
        },
        {
            path: AppRoutes.login,
            element: <LoginPage />,
        },
        {
            path: AppRoutes.register,
            element: <RegisterPage />,
        },
    ]

    const privateRoutes = [
        {
            path: AppRoutes.home,
            element: <HomePage />,
        },
        {
            path: AppRoutes.recovery.password,
            element: <RecoverPasswordPage />,
        },
        {
            path: AppRoutes.recovery.code,
            element: <RecoveryCodePage />,
        },
        {
            path: AppRoutes.recovery.newPassword,
            element: <NewPasswordPage />,
        },
    ]

    const sanckbarAction = (bar: SnackbarKey) => <CloseSnackbarButton bar={bar} />

    return (
        <StyledEngineProvider injectFirst>
            <ThemeProvider theme={theme}>
                <SnackbarProvider
                    maxSnack={10}
                    action={sanckbarAction}
                >
                    <AuthProvider>
                        <RecoverPasswordProvider>
                            <BrowserRouter>
                                <Navbar />
                                <div className={`flex min-h-[calc(100vh-64px)] h-dvh`}>
                                    <Sidebar />
                                    <div
                                        className={`w-full flex justify-start items-start p-10 pt-[28px] overflow-auto`}
                                    >
                                        <Routes>
                                            {publicRoutes.map((route) => (
                                                <Route
                                                    key={route.path}
                                                    path={route.path}
                                                    element={route.element}
                                                />
                                            ))}
                                            {privateRoutes.map((route) => (
                                                <Route
                                                    key={route.path}
                                                    path={route.path}
                                                    element={route.element}
                                                />
                                            ))}
                                            {/* <Route element={<AuthOutlet fallbackPath="/login" />}>
                                            {privateRoutes.map((route) => (
                                                <Route
                                                    key={route.path}
                                                    path={route.path}
                                                    element={
                                                        <div
                                                            className={`w-full flex justify-start items-start ${navbarHeight}`}
                                                        >
                                                            {route.element}
                                                        </div>
                                                    }
                                                />
                                            ))}
                                        </Route> */}
                                        </Routes>
                                    </div>
                                </div>
                            </BrowserRouter>
                        </RecoverPasswordProvider>
                    </AuthProvider>
                </SnackbarProvider>
            </ThemeProvider>
        </StyledEngineProvider>
    )
}

export default App
