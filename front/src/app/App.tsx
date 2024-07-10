import './App.css'
import { BrowserRouter, Route, Routes, Navigate } from 'react-router-dom'
import { StyledEngineProvider, ThemeProvider, createTheme } from '@mui/material'
import LoginPage from './login/LoginPage'
import HomePage from './home/HomePage'
import Navbar from '../components/Navbar'
import Sidebar from '../components/Sidebar'
import React from 'react'
import LinkedInOAuth from './login/LinkedIn/LinkedInOAuth'

function App() {
    const navbarHeight = '64px'

    const theme = createTheme({
        typography: {
            fontFamily: 'Inter',
        },
    })

    const routes = [
        {
            path: '/',
            element: <Navigate to="/login" />,
        },
        {
            path: '/login',
            element: <LoginPage />,
        },
        {
            path: '/home',
            element: <HomePage />,
        },
    ]

    return (
        <StyledEngineProvider injectFirst>
            <ThemeProvider theme={theme}>
                <BrowserRouter>
                    <Navbar />
                    <h1>LinkedIn OAuth Example</h1>
                    <LinkedInOAuth />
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
            </ThemeProvider>
        </StyledEngineProvider>
    )
}

export default App
