package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService{

    @Autowired
    DepartmentRepository departmentRepository;

    @Override
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Long departmentId) {
        return departmentRepository.findById(departmentId).orElse(null);
    }

    @Override
    public Department updateDepartment(Long departmentId, Department department) {
       department.setDepartmentId(departmentId);
       return departmentRepository.save(department);
    }

    @Override
    public void deleteDepartment(Long departmentId) {
        departmentRepository.deleteById(departmentId);
    }

    @Override
    public Page<Department> paginateDepartmentByOffsetPageSize(int offset,int size){
        Pageable pageable=PageRequest.of(offset, size);
        return departmentRepository.findAll(pageable);
    }

    @Override
    public Page<Department> paginateDepartmentByOffsetPageSizeSort(int offset,int size,String field){
        Sort sort=Sort.by(field).ascending();
        Pageable pageable=PageRequest.of(offset, size, sort);
        return departmentRepository.findAll(pageable);
    }
    
}
