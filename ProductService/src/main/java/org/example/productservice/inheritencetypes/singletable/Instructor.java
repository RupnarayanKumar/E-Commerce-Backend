package org.example.productservice.inheritencetypes.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
@Data
@Getter
@Setter
@Entity(name = "st_instructors")
@DiscriminatorValue(value = "INSTRUCTOR")
public class Instructor extends User {
    private String sunject;
}
