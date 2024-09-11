export const AppRoutes = {
    root: '/',
    home: '/home',
    login: '/login',
    register: '/register',
    user: '/user/:userId',
    recoverPassword: '/recover-password',
    activateUser: '/activateUser/:token',
    activateLikedinUser: '/activateLinkedinUser',
    admins: '/admins',
    posts: '/posts',
    singlePost: '/posts/:postId',
    news: '/news',
    messages: '/messages',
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
        getById: '/:userId',
        update: '/update',
        activateUser: '/activateUser',
        validateDocumentIdentifier: '/validateDocumentIdentifier',
    },
    recoverPassword: {
        forgot: '/forgotPassword',
        check: '/checkResetPassword',
        activate: '/activateUser',
    },
    chat: {
        sendMessage: '',
        getChat: '/messages/:senderId/:recipientId',
        getAllChats: '/messages/:senderId',
    },
    posts: {
        published: '/published',
        pending: '/pending',
        rejected: '/rejected',
        likes: '/likes',
        comments: '/comments',
        approve: '/approve',
        reject: '/reject',
        newsAndEvents: '/newsAndEvents',
        events: '/events',
    },
    admin: {
        getAll: '',
        create: '',
        delete: '/:id',
    },
}
