import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/login/index.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('../views/login/Register.vue')
  },
  {
    path: '/',
    component: () => import('../views/layout/index.vue'),
    redirect: '/customer',
    children: [
      {
        path: 'customer',
        name: 'Customer',
        component: () => import('../views/customer/index.vue'),
        meta: { title: '客户管理' }
      },
      {
        path: 'category',
        name: 'Category',
        component: () => import('../views/category/index.vue'),
        meta: { title: '客户分类' }
      },
      {
        path: 'users',
        name: 'Users',
        component: () => import('../views/admin/UserManagement.vue'),
        meta: { title: '用户管理', admin: true }
      },
      {
        path: 'test',
        name: 'Test',
        component: () => import('../views/sttest/index.vue'),
        meta: { title: '测试页面' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.path === '/login' || to.path === '/register') {
    if (token) {
      next('/')
    } else {
      next()
    }
  } else {
    if (!token) {
      next('/login')
    } else {
      const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
      if (to.meta.admin && userInfo.role !== 'ADMIN') {
        next('/customer')
      } else {
        next()
      }
    }
  }
})

export default router
