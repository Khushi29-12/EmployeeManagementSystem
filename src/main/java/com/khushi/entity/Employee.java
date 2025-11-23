package com.khushi.entity;
import lombok.Data;
import jakarta.persistence.*;
import java.time.LocalDate;

    @Entity
    @Data
    public class Employee {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long empId;

        private String firstName;

        private String lastName;

        private String email;

        private String phone;

        private LocalDate hireDate = LocalDate.now();

        private String department;

        private String role;

        private Double salary;


       public String getName() {
            return this.firstName + " " + this.lastName;
        }

        public void setName(String name) {
            String[] parts = name.split(" ", 2);
            this.firstName = parts[0];
            if (parts.length > 1) {
                this.lastName = parts[1];
            }
        }

}
