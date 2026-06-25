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
    path: '/',
    component: () => import('../views/Layout.vue'),
    redirect: '/customer',
    children: [
      {
        path: 'customer',
        name: 'Customer',
        component: () => import('../views/CustomerManagement.vue'),
        meta: { title: '客户管理' }
      },
      {
        path: 'category',
        name: 'Category',
        component: () => import('../views/CustomerCategory.vue'),
        meta: { title: '客户分类' }
      },
      {
        path: 'log',
        name: 'Log',
        component: () => import('../views/CommunicationLog.vue'),
        meta: { title: '沟通日志' }
      },
      {
        path: 'task',
        name: 'Task',
        component: () => import('../views/CommunicationTask.vue'),
        meta: { title: '沟通任务' }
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
        component: () => import('../views/TestPage.vue'),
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
