package org.example.product_catalog_service.TableInheritanceExamples.Default;

import jakarta.persistence.Entity;

@Entity(name="ta")
public class Ta extends User {
    private int helpRequests;
}
