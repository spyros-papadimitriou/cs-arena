package gr.unipi.csarena.repository;

import gr.unipi.csarena.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Integer> {

    @Query(value = "SELECT p FROM Player p JOIN FETCH p.team JOIN FETCH p.position")
    List<Player> findAllPlayers();

    List<Player> findByGivenNameAndFamilyName(String givenName, String familyName);

}
