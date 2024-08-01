export const AppRoutes = {
    root: '/',
    home: '/home',
    login: '/login',
    register: '/register',
    recoverPassword: '/recover-password',
}

export const ApiRoutes = {
    auth: {
        register: '',
        login: '/login',
        verifyExistence: '',
    },
    users: {
        me: '/me',
        getAll: '',
        update: '/update',
    },
}
