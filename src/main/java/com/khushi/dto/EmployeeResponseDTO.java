package com.khushi.dto;
import lombok.Data;

@Data
  public class EmployeeResponseDTO {
        private Long empId;
        private String fullName;
        private String email;
        private String phone;
        private String department;
        private String role;
        private Double salary;

        // getters and setters
    }
