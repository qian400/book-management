<template>
  <div class="page-container">
    <div class="card-box" v-loading="loading">
      <h2 class="page-title">{{ isEdit ? '编辑图书' : '添加图书' }}</h2>

      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px"
        style="max-width: 600px">
        <el-form-item label="书名" prop="title">
          <el-input v-model="form.title" placeholder="请输入书名" />
        </el-form-item>
        <el-form-item label="作者" prop="author">
          <el-input v-model="form.author" placeholder="请输入作者" />
        </el-form-item>
        <el-form-item label="ISBN">
          <el-input v-model="form.isbn" placeholder="请输入ISBN号（选填）" />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="form.category" placeholder="请选择分类（选填）" clearable style="width: 100%">
            <el-option label="计算机" value="计算机" />
            <el-option label="文学" value="文学" />
            <el-option label="科幻" value="科幻" />
            <el-option label="历史" value="历史" />
            <el-option label="哲学" value="哲学" />
            <el-option label="经济" value="经济" />
            <el-option label="其他" value="其他" />
          </el-select>
        </el-form-item>
        <el-form-item label="出版社">
          <el-input v-model="form.publisher" placeholder="请输入出版社（选填）" />
        </el-form-item>
        <el-form-item label="出版日期">
          <el-date-picker v-model="form.publishDate" type="date" placeholder="请选择日期（选填）"
            format="YYYY-MM-DD" value-format="YYYY-MM-DD" style="width: 100%" />
        </el-form-item>
        <el-form-item label="简介">
          <el-input v-model="form.description" type="textarea" :rows="4"
            placeholder="请输入图书简介（选填）" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" :loading="submitting" @click="handleSubmit">
            {{ isEdit ? '保存修改' : '确认添加' }}
          </el-button>
          <el-button @click="$router.back()">取消</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { createBook, updateBook, getBook } from '../api/book'

const route = useRoute()
const router = useRouter()
const formRef = ref(null)
const loading = ref(false)
const submitting = ref(false)

const isEdit = computed(() => !!route.params.id)

const form = reactive({
  title: '',
  author: '',
  isbn: '',
  category: '',
  publisher: '',
  publishDate: '',
  description: ''
})

const rules = {
  title: [{ required: true, message: '请输入书名', trigger: 'blur' }],
  author: [{ required: true, message: '请输入作者', trigger: 'blur' }]
}

onMounted(async () => {
  if (isEdit.value) {
    loading.value = true
    try {
      const res = await getBook(route.params.id)
      const book = res.data
      form.title = book.title
      form.author = book.author
      form.isbn = book.isbn || ''
      form.category = book.category || ''
      form.publisher = book.publisher || ''
      form.publishDate = book.publishDate || ''
      form.description = book.description || ''
    } finally {
      loading.value = false
    }
  }
})

async function handleSubmit() {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  submitting.value = true
  try {
    const data = {
      ...form,
      publishDate: form.publishDate || null
    }
    if (isEdit.value) {
      await updateBook(route.params.id, data)
      ElMessage.success('更新成功')
    } else {
      await createBook(data)
      ElMessage.success('添加成功')
    }
    router.push('/books')
  } catch {
    // 错误已处理
  } finally {
    submitting.value = false
  }
}
</script>
