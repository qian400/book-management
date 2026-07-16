<template>
  <div class="page-container">
    <div class="card-box">
      <el-button :icon="ArrowLeft" @click="$router.back()">返回列表</el-button>
    </div>

    <div class="card-box" v-loading="loading">
      <h2 class="page-title">{{ book.title }}</h2>

      <el-descriptions :column="2" border>
        <el-descriptions-item label="书名" :span="2">{{ book.title }}</el-descriptions-item>
        <el-descriptions-item label="作者">{{ book.author }}</el-descriptions-item>
        <el-descriptions-item label="分类">{{ book.category || '-' }}</el-descriptions-item>
        <el-descriptions-item label="ISBN">{{ book.isbn || '-' }}</el-descriptions-item>
        <el-descriptions-item label="出版社">{{ book.publisher || '-' }}</el-descriptions-item>
        <el-descriptions-item label="出版日期">{{ book.publishDate || '-' }}</el-descriptions-item>
        <el-descriptions-item label="简介" :span="2">
          {{ book.description || '暂无简介' }}
        </el-descriptions-item>
        <el-descriptions-item label="添加时间">{{ formatDate(book.createdAt) }}</el-descriptions-item>
        <el-descriptions-item label="更新时间">{{ formatDate(book.updatedAt) }}</el-descriptions-item>
      </el-descriptions>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ArrowLeft } from '@element-plus/icons-vue'
import { getBook } from '../api/book'

const route = useRoute()
const loading = ref(false)
const book = ref({})

function formatDate(dateStr) {
  if (!dateStr) return '-'
  const d = new Date(dateStr)
  return d.toLocaleString('zh-CN', { year: 'numeric', month: '2-digit', day: '2-digit',
    hour: '2-digit', minute: '2-digit' })
}

onMounted(async () => {
  loading.value = true
  try {
    const res = await getBook(route.params.id)
    book.value = res.data
  } finally {
    loading.value = false
  }
})
</script>
