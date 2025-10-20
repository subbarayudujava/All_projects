package com.nt.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "student_total_details")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long studentId;

    @NotBlank
    private String name;

    @NotBlank
    private String phoneNo;

    @NotBlank
    private String branch;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "parent_id", referencedColumnName = "parentId")
    private StudentParentDetails parent;


    @Min(0) @Max(100)
    private int Maths_A;

    @Min(0) @Max(100)
    private int Maths_B;

    @Min(0) @Max(100)
    private int Science;

    @Min(0) @Max(100)
    private int chemistry;

    @Min(0) @Max(100)
    private int english;

    @Min(0) @Max(100)
    private int physics;

    private int totalMarks;
    private double percentage;
    private String resultClass;
}
