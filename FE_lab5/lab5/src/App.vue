<template>
  <div class="container mt-5">
    <h2 class="text-center text-primary mb-4 fw-bold">QUẢN LÝ SINH VIÊN (VUE 3 + SPRING BOOT)</h2>

    <div class="row">
      <div class="col-md-4">
        <div class="card p-4 mb-4 shadow-sm">
          <h5 class="mb-3 text-secondary">Thông tin sinh viên</h5>
          
          <div class="mb-3">
            <label class="form-label">Mã sinh viên (Id):</label>
            <input type="text" class="form-control" v-model="student.id" :disabled="isEditing" placeholder="Nhập mã SV...">
          </div>
          
          <div class="mb-3">
            <label class="form-label">Họ và tên (Full Name):</label>
            <input type="text" class="form-control" v-model="student.name" placeholder="Nhập họ tên...">
          </div>
          
          <div class="mb-3">
            <label class="form-label">Điểm TB (Mark):</label>
            <input type="number" class="form-control" v-model="student.mark" step="0.1">
          </div>
          
          <div class="mb-3">
            <label class="form-label d-block">Giới tính (Gender):</label>
            <div class="form-check form-check-inline">
              <input class="form-check-input" type="radio" v-model="student.gender" :value="true" id="male">
              <label class="form-check-label" for="male">Nam</label>
            </div>
            <div class="form-check form-check-inline">
              <input class="form-check-input" type="radio" v-model="student.gender" :value="false" id="female">
              <label class="form-check-label" for="female">Nữ</label>
            </div>
          </div>

          <div class="mt-3 d-flex gap-2">
            <button v-if="!isEditing" class="btn btn-primary flex-fill" @click="createStudent">Create</button>
            <button v-if="isEditing" class="btn btn-success flex-fill" @click="updateStudent">Update</button>
            <button class="btn btn-secondary flex-fill" @click="resetForm">Reset</button>
          </div>
        </div>
      </div>

      <div class="col-md-8">
        <div class="card p-4 shadow-sm">
          <table class="table table-hover align-middle">
            <thead class="table-dark">
              <tr>
                <th>Id</th>
                <th>Name</th>
                <th>Gender</th>
                <th>Mark</th>
                <th class="text-center">Thao tác</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="sv in students" :key="sv.id">
                <td>{{ sv.id }}</td>
                <td>{{ sv.name }}</td>
                <td>{{ sv.gender ? 'Nam' : 'Nữ' }}</td>
                <td>{{ sv.mark }}</td>
                <td class="text-center">
                  <button class="btn btn-sm btn-outline-info me-2" @click="editStudent(sv)">Edit</button>
                  <button class="btn btn-sm btn-outline-danger" @click="deleteStudent(sv.id)">Delete</button>
                </td>
              </tr>
              <tr v-if="students.length === 0">
                <td colspan="5" class="text-center text-muted py-3">Đang tải dữ liệu hoặc chưa có sinh viên...</td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import axios from 'axios';

// Kết nối đến API Spring Boot của bạn
const host = "http://localhost:8080/students";

// Biến trạng thái
const students = ref([]);
const student = ref({ id: '', name: '', mark: 0.0, gender: true });
const isEditing = ref(false);

// 1. Tải danh sách sinh viên
const fetchStudents = async () => {
  try {
    const response = await axios.get(host);
    students.value = response.data;
  } catch (error) {
    console.error("Lỗi kết nối:", error);
    alert("Không thể kết nối đến Spring Boot Backend (Cổng 8080)!");
  }
};

// 2. Thêm mới
const createStudent = async () => {
  if (!student.value.id || !student.value.name) return alert("Vui lòng nhập đủ mã và tên!");
  try {
    await axios.post(host, student.value);
    alert("Thêm sinh viên thành công!");
    fetchStudents();
    resetForm();
  } catch (error) {
    console.error(error);
    alert("Mã sinh viên đã tồn tại hoặc có lỗi xảy ra!");
  }
};

// 3. Đưa dữ liệu lên form sửa
const editStudent = (sv) => {
  student.value = { ...sv }; // Clone dữ liệu
  isEditing.value = true;
};

// 4. Cập nhật
const updateStudent = async () => {
  try {
    await axios.put(`${host}/${student.value.id}`, student.value);
    alert("Cập nhật thành công!");
    fetchStudents();
    resetForm();
  } catch (error) {
    console.error(error);
    alert("Lỗi khi cập nhật!");
  }
};

// 5. Xóa
const deleteStudent = async (id) => {
  if (!confirm(`Bạn có chắc chắn muốn xóa sinh viên ${id}?`)) return;
  try {
    await axios.delete(`${host}/${id}`);
    fetchStudents();
  } catch (error) {
    console.error(error);
    alert("Lỗi khi xóa!");
  }
};

// 6. Làm mới form
const resetForm = () => {
  student.value = { id: '', name: '', mark: 0.0, gender: true };
  isEditing.value = false;
};

// Gọi API ngay khi trang web vừa load lên
onMounted(() => {
  fetchStudents();
});
</script>

<style scoped>
/* Các style điều chỉnh cho trang web */
body {
  background-color: #f8f9fa;
}
.card {
  border: none;
  border-radius: 12px;
}
</style>