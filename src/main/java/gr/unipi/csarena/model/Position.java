package gr.unipi.csarena.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Position {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 24)
    private String name;

    @OneToMany(mappedBy = "position")
    private List<Player> players;
}
