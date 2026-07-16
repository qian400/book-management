<template>
  <el-header class="navbar">
    <div class="navbar-left">
      <span class="navbar-logo">📚</span>
      <span class="navbar-title">图书管理系统</span>
    </div>

    <div class="navbar-center">
      <el-menu
        :default-active="activeMenu"
        mode="horizontal"
        :ellipsis="false"
        router
        class="navbar-menu"
      >
        <el-menu-item index="/books">
          <el-icon><Search /></el-icon>
          <span>图书列表</span>
        </el-menu-item>
        <el-menu-item v-if="isAdmin" index="/books/add">
          <el-icon><Plus /></el-icon>
          <span>添加图书</span>
        </el-menu-item>
      </el-menu>
    </div>

    <div class="navbar-right">
      <el-tag :type="isAdmin ? 'danger' : 'success'" size="small" class="role-tag">
        {{ isAdmin ? '管理员' : '读者' }}
      </el-tag>
      <span class="navbar-username">{{ username }}</span>
      <el-button text size="small" class="logout-btn" @click="handleLogout">
        <el-icon><SwitchButton /></el-icon>
        退出
      </el-button>
    </div>
  </el-header>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { Search, Plus, SwitchButton } from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()

const username = computed(() => localStorage.getItem('username') || '')
const role = computed(() => localStorage.getItem('role') || '')
const isAdmin = computed(() => role.value === 'ADMIN')
const activeMenu = computed(() => {
  if (route.path === '/books/add' || route.path.includes('/edit')) return '/books'
  return route.path
})

function handleLogout() {
  localStorage.removeItem('token')
  localStorage.removeItem('username')
  localStorage.removeItem('role')
  router.push('/login')
}
</script>

<style scoped>
.navbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: linear-gradient(90deg, #409EFF, #66b1ff);
  padding: 0 24px;
  height: 60px;
  box-shadow: 0 2px 8px rgba(64, 158, 255, 0.2);
}

.navbar-left {
  display: flex;
  align-items: center;
  gap: 8px;
  white-space: nowrap;
}

.navbar-logo {
  font-size: 24px;
}

.navbar-title {
  font-size: 18px;
  font-weight: 600;
  color: #fff;
}

.navbar-center {
  flex: 1;
  display: flex;
  justify-content: center;
}

.navbar-menu {
  background: transparent !important;
  border-bottom: none !important;
}

.navbar-menu .el-menu-item {
  color: rgba(255, 255, 255, 0.85) !important;
  border-bottom-color: transparent !important;
}

.navbar-menu .el-menu-item:hover,
.navbar-menu .el-menu-item.is-active {
  color: #fff !important;
  background: rgba(255, 255, 255, 0.2) !important;
  border-bottom-color: #fff !important;
}

.navbar-right {
  display: flex;
  align-items: center;
  gap: 12px;
  white-space: nowrap;
}

.role-tag {
  font-size: 12px;
}

.navbar-username {
  color: #fff;
  font-size: 14px;
}

.logout-btn {
  color: rgba(255, 255, 255, 0.85) !important;
}

.logout-btn:hover {
  color: #fff !important;
}
</style>
