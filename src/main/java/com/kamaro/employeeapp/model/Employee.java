// src/main/java/com/kamaro/employeeapp/model/Employee.java
package com.kamaro.employeeapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nombres;

    @NotBlank
    @Column(name = "numero_documento", unique = true)
    private String numeroDocumento;

    @Email
    private String email;

    private String puesto;

    public Employee() {
    }

    public Employee(Long id, String nombres, String numeroDocumento, String email, String puesto) {
        this.id = id;
        this.nombres = nombres;
        this.numeroDocumento = numeroDocumento;
        this.email = email;
        this.puesto = puesto;
    }

    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
}
