import './App.css'
import { BrowserRouter, Route, Routes, Navigate } from 'react-router-dom'
import { StyledEngineProvider, ThemeProvider, createTheme } from '@mui/material'
import LoginPage from './login/LoginPage'
import HomePage from './home/HomePage'
import Navbar from '../components/Navbar'
import Sidebar from '../components/Sidebar'
import RegisterForm from './register/RegisterForm'
import RegisterPage from './register/RegisterPage'
import { AppRoutes } from '../helpers/routes'
import RegisterProvider from '../context/RegisterContext'
import WorkForm from './register/WorkForm'
import EducationForm from './register/EducationForm'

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
