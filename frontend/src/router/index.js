import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('../views/Register.vue')
  },
  {
    path: '/books',
    name: 'BookList',
    component: () => import('../views/BookList.vue')
  },
  {
    path: '/books/:id',
    name: 'BookDetail',
    component: () => import('../views/BookDetail.vue')
  },
  {
    path: '/books/add',
    name: 'BookAdd',
    component: () => import('../views/BookForm.vue'),
    meta: { requiresAdmin: true }
  },
  {
    path: '/books/:id/edit',
    name: 'BookEdit',
    component: () => import('../views/BookForm.vue'),
    meta: { requiresAdmin: true }
  },
  {
    path: '/',
    redirect: '/books'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 导航守卫：未登录跳转到登录页
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  const publicPages = ['/login', '/register']

  if (!token && !publicPages.includes(to.path)) {
    next('/login')
  } else if (token && publicPages.includes(to.path)) {
    next('/books')
  } else {
    next()
  }
})

export default router
