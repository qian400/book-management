<template>
  <div class="page-container">
    <!-- 搜索栏 -->
    <div class="search-bar">
      <el-input v-model="keyword" placeholder="搜索书名或作者..." clearable
        :prefix-icon="Search" @keyup.enter="handleSearch" @clear="handleSearch" />
      <el-button type="primary" :icon="Search" @click="handleSearch">搜索</el-button>
      <el-button v-if="isAdmin" type="success" :icon="Plus" @click="$router.push('/books/add')">
        添加图书
      </el-button>
    </div>

    <!-- 图书表格 -->
    <div class="table-container">
      <el-table :data="books" stripe border v-loading="loading" style="width: 100%" empty-text="暂无图书数据">
        <el-table-column prop="id" label="ID" width="60" align="center" />
        <el-table-column prop="title" label="书名" min-width="180">
          <template #default="{ row }">
            <el-link type="primary" @click="$router.push(`/books/${row.id}`)">
              {{ row.title }}
            </el-link>
          </template>
        </el-table-column>
        <el-table-column prop="author" label="作者" width="150" />
        <el-table-column prop="category" label="分类" width="100" />
        <el-table-column prop="publisher" label="出版社" min-width="160" />
        <el-table-column prop="publishDate" label="出版日期" width="110" />
        <el-table-column v-if="isAdmin" label="操作" width="180" fixed="right" align="center">
          <template #default="{ row }">
            <el-button size="small" type="primary" link :icon="Edit"
              @click="$router.push(`/books/${row.id}/edit`)">编辑</el-button>
            <el-popconfirm title="确定删除这本图书吗？" @confirm="handleDelete(row.id)">
              <template #reference>
                <el-button size="small" type="danger" link :icon="Delete">删除</el-button>
              </template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-wrapper">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[5, 10, 20]"
          :total="total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="loadBooks"
          @current-change="loadBooks"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Search, Plus, Edit, Delete } from '@element-plus/icons-vue'
import { getBooks, deleteBook } from '../api/book'

const loading = ref(false)
const books = ref([])
const keyword = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const isAdmin = computed(() => localStorage.getItem('role') === 'ADMIN')

async function loadBooks() {
  loading.value = true
  try {
    const res = await getBooks({
      keyword: keyword.value || undefined,
      page: currentPage.value - 1,
      size: pageSize.value
    })
    books.value = res.data.content
    total.value = res.data.totalElements
  } catch {
    books.value = []
  } finally {
    loading.value = false
  }
}

function handleSearch() {
  currentPage.value = 1
  loadBooks()
}

async function handleDelete(id) {
  try {
    await deleteBook(id)
    ElMessage.success('删除成功')
    loadBooks()
  } catch {
    // 错误已处理
  }
}

onMounted(() => {
  loadBooks()
})
</script>

<style scoped>
.search-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 20px;
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);
}

.search-bar .el-input {
  flex: 1;
  max-width: 400px;
}

.table-container {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);
}

.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}
</style>
