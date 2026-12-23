package gr.unipi.csarena.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 24)
    private String givenName;

    @Column(length = 24)
    private String familyName;

    @ManyToOne(optional = false)
    private Team team;

    @ManyToOne(optional = false)
    private Position position;
}
