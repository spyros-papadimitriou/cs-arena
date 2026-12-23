package gr.unipi.csarena.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 48)
    private String name;

    @OneToMany(mappedBy = "team")
    private List<Player> players;
}
