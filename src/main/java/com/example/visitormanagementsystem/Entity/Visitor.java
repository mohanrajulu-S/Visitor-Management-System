package com.example.visitormanagementsystem.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "visitors" , uniqueConstraints = {
        @UniqueConstraint(columnNames = "email"),
        @UniqueConstraint(columnNames = "phone_number"),
        @UniqueConstraint(columnNames = "id_proof_number")
})
public class Visitor
{
    //Primary Key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Full name is required")
    @Column(name = "full_name",nullable = false)
    private String fullName;


    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    @Column(name = "email",unique = true,nullable = false)
    private String email;


    @NotBlank(message = "Phone number is required")
    @Size(min = 10, max = 10, message = "Phone number must be 10 digits")
    @Column(name = "phone_number",unique = true,nullable = false)
    private String phoneNumber;

    @NotBlank(message = "ID proof number is required")
    @Column(name = "id_proof_number",unique = true,nullable = false)
    private String idProofNumber;

    public Visitor() {
    }

    public Visitor( String fullName, String email, String phoneNumber, String idProofNumber)
    {
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.idProofNumber = idProofNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getIdProofNumber() {
        return idProofNumber;
    }

    public void setIdProofNumber(String idProofNumber) {
        this.idProofNumber = idProofNumber;
    }
//
//    @Override
//    public String toString() {
//        return "Visitor{" +
//                "id=" + id +
//                ", fullName='" + fullName + '\'' +
//                ", email='" + email + '\'' +
//                ", phoneNumber='" + phoneNumber + '\'' +
//                ", idProofNumber='" + idProofNumber + '\'' +
//                '}';
//    }
}
