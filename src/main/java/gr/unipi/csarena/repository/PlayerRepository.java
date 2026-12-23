package gr.unipi.csarena.repository;

import gr.unipi.csarena.model.Player;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Integer>, JpaSpecificationExecutor<Player> {

    @Query(value = "SELECT p FROM Player p JOIN FETCH p.team JOIN FETCH p.position")
    List<Player> findAllPlayers();

    List<Player> findByFamilyName(String familyName);

    List<Player> findByTeam_Id(Integer id);

    List<Player> findByGivenName(String givenName);

    List<Player> findByGivenNameAndFamilyNameAndTeam_IdAndPosition_Id(String givenName, String familyName, Integer teamId, Integer positionId);

    @Override
    @EntityGraph(attributePaths = {"team", "position"})
    Page<Player> findAll(Specification<Player> specification, Pageable pageable);
}
