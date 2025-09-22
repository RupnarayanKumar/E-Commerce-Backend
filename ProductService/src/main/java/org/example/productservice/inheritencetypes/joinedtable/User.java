package org.example.productservice.inheritencetypes.joinedtable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@Entity(name = "jt_users")
@Inheritance(strategy =  InheritanceType.JOINED)
public class User {
    @Id
    private long id;;
    private String name;
    private String email;
}
