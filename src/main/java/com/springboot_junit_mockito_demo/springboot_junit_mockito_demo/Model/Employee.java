


package com.springboot_junit_mockito_demo.springboot_junit_mockito_demo.Model;

import jakarta.persistence.*;  // Use jakarta, not javax
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "employees")  // Optional: table name
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String department;
}
