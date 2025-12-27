package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Department;

public interface DepartmentService {
    Department saveDepartment(Department department);

    List<Department> getAllDepartments();

    Department getDepartmentById(Long departmentId);

    Department updateDepartment( Long departmentId,Department department);

    void deleteDepartment(Long departmentId);

    Page<Department> paginateDepartmentByOffsetPageSize(int offset,int size);

    Page<Department> paginateDepartmentByOffsetPageSizeSort(int offset, int size,String field);
}
