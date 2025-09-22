package org.example.productservice.inheritencetypes.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@Entity(name = "st_mentors")
@DiscriminatorValue(value = "MENTOR")
public class Mentor extends User {
    private String company;
}
