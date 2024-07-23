import './App.css'
import { BrowserRouter, Route, Routes, Navigate } from 'react-router-dom'
import { StyledEngineProvider, ThemeProvider, createTheme } from '@mui/material'

import Navbar from '../components/Navbar'
import Sidebar from '../components/Sidebar'

import { AppRoutes } from '../helpers/routes'
import RegisterProvider from '../context/RegisterContext'
import {
    HomePage,
    LoginPage,
    RegisterPage,
    RegisterForm,
    WorkForm,
    EducationForm,
    RecoverPasswordPage,
    RecoveryCodePage,
    NewPasswordPage,
} from '.'

function App() {
    const navbarHeight = '64px'

    const theme = createTheme({
        typography: {
            fontFamily: 'Inter',
        },
    })

    const routes = [
        {
            path: AppRoutes.root,
            element: <Navigate to={AppRoutes.login} />,
        },
        {
            path: AppRoutes.home,
            element: <HomePage />,
        },
        {
            path: AppRoutes.login,
            element: <LoginPage />,
        },
        {
            path: AppRoutes.register.page,
            element: <RegisterPage />,
        },
        {
            path: AppRoutes.register.form,
            element: <RegisterForm />,
        },
        {
            path: AppRoutes.register.workForm(':id'),
            element: <WorkForm />,
        },
        {
            path: AppRoutes.register.workFormEmpty,
            element: <WorkForm />,
        },
        {
            path: AppRoutes.register.educationForm(':id'),
            element: <EducationForm />,
        },
        {
            path: AppRoutes.register.educationFormEmpty,
            element: <EducationForm />,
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

    return (
        <StyledEngineProvider injectFirst>
            <ThemeProvider theme={theme}>
                <RegisterProvider>
                    <BrowserRouter>
                        <Navbar />
                        <div className={`flex min-h-[calc(100vh-64px)] h-dvh`}>
                            <Sidebar />
                            <div
                                className={`w-full flex justify-start items-start p-10 overflow-auto mb-[${navbarHeight}]`}
                            >
                                <Routes>
                                    {routes.map((route) => (
                                        <Route
                                            key={route.path}
                                            path={route.path}
                                            element={route.element}
                                        />
                                    ))}
                                </Routes>
                            </div>
                        </div>
                    </BrowserRouter>
                </RegisterProvider>
            </ThemeProvider>
        </StyledEngineProvider>
    )
}

export default App
