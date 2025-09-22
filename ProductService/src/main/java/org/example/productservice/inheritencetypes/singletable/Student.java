package org.example.productservice.inheritencetypes.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@Entity(name = "st_students")
@DiscriminatorValue(value = "STUDENT")
public class Student extends User {
    private String batch;
}
