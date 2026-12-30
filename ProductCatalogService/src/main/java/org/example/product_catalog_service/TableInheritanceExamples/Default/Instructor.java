package org.example.product_catalog_service.TableInheritanceExamples.Default;

import jakarta.persistence.Entity;

@Entity(name="instructor")
public class Instructor extends User {
    private String company;
}
