export const AppRoutes = {
    root: '/',
    home: '/home',
    login: '/login',
    register: '/register',
    recovery: {
        password: '/recover-password',
        code: '/recovery-code',
        newPassword: '/new-password',
    },
}

export const ApiRoutes = {
    auth: {
        register: '',
        login: '/login',
    },
    users: {
        me: '/me',
        getAll: '',
    },
}
