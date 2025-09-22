package org.example.productservice.inheritencetypes.tableperclass;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Getter
@Setter
@Entity(name = "tpc_students")
public class Student extends User {
    private String batch;
}
