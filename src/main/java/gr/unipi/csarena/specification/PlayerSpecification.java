package gr.unipi.csarena.specification;

import gr.unipi.csarena.dto.PlayerSearchCriteria;
import gr.unipi.csarena.model.Player;
import gr.unipi.csarena.utils.StringUtils;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class PlayerSpecification {

    public static Specification<Player> createSpecification(PlayerSearchCriteria criteria) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (!StringUtils.isBlank(criteria.getFamilyName()))
                predicates.add(criteriaBuilder.like(root.get("familyName"), "%" + criteria.getFamilyName() + "%"));
            if (!StringUtils.isBlank(criteria.getGivenName()))
                predicates.add(criteriaBuilder.like(root.get("givenName"), "%" + criteria.getGivenName() + "%"));

            if (criteria.getTeamId() != null)
                predicates.add(criteriaBuilder.equal(root.get("team").get("id"), criteria.getTeamId()));
            if (criteria.getPositionId() != null)
                predicates.add(criteriaBuilder.equal(root.get("position").get("id"), criteria.getPositionId()));

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

}
