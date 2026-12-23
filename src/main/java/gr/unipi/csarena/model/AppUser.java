package gr.unipi.csarena.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "user")
public class AppUser {
    @Id
    private Integer id;

    private String username;

    private String password;
}
