package gr.unipi.csarena.repository;

import gr.unipi.csarena.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamRepository extends JpaRepository<Team, Integer> {
    @Override
    boolean existsById(Integer teamId);
}
