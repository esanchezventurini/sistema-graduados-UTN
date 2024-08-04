export const AppRoutes = {
    root: '/',
    home: '/home',
    login: '/login',
    register: '/register',
    recoverPassword: '/recover-password',
    activateUser: '/activateUser/:token',
}

export const ApiRoutes = {
    auth: {
        register: '',
        login: '/login',
        logout: '/logout',
        verifyExistence: '',
    },
    users: {
        me: '/me',
        getAll: '',
        update: '/update',
        activateUser: '/activateUser',
    },
}
