import './App.css'
import { BrowserRouter, Route, Routes, Navigate } from 'react-router-dom'
import { StyledEngineProvider, ThemeProvider, createTheme } from '@mui/material'
import HomePage from './home/HomePage'
import LoginPage from './login/LoginPage'
import Navbar from '../components/Navbar'
import Sidebar from '../components/Sidebar'
import { AppRoutes } from '../helpers/routes'
import RegisterPage from './register/RegisterPage'
import { SnackbarProvider } from 'notistack'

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
            path: AppRoutes.register,
            element: <RegisterPage />,
        },
    ]

    return (
        <StyledEngineProvider injectFirst>
            <ThemeProvider theme={theme}>
                <SnackbarProvider maxSnack={10}>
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
                </SnackbarProvider>
            </ThemeProvider>
        </StyledEngineProvider>
    )
}

export default App
