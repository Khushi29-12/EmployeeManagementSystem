package com.khushi.mapper;

import com.khushi.dto.EmployeeRequestDTO;
import com.khushi.dto.EmployeeResponseDTO;
import com.khushi.entity.Employee;

public class EmployeeMapper {

    public static Employee toEntity(EmployeeRequestDTO request) {
        Employee emp = new Employee();

        emp.setFirstName(request.getFirstName());
        emp.setLastName(request.getLastName());
        emp.setEmail(request.getEmail());
        emp.setPhone(request.getPhone());
        emp.setDepartment(request.getDepartment());
        emp.setRole(request.getRole());
        emp.setSalary(request.getSalary());

        return emp;
    }

    public static EmployeeResponseDTO toResponseDTO(Employee employee) {
        EmployeeResponseDTO dto = new EmployeeResponseDTO();

        dto.setEmpId(employee.getEmpId());
        dto.setFullName(employee.getFirstName() + " " + employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setPhone(employee.getPhone());
        dto.setDepartment(employee.getDepartment());
        dto.setRole(employee.getRole());
        dto.setSalary(employee.getSalary());

        return dto;
    }
}
