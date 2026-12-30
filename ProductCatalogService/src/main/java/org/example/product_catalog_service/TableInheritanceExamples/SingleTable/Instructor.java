package org.example.product_catalog_service.TableInheritanceExamples.SingleTable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name="st_instructor")
@DiscriminatorValue(value = "INST")
public class Instructor extends User {
    private String company;
}
