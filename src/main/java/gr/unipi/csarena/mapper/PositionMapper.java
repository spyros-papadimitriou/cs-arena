package gr.unipi.csarena.mapper;

import gr.unipi.csarena.dto.PositionDto;
import gr.unipi.csarena.model.Position;
import org.springframework.stereotype.Component;

@Component
public class PositionMapper {

    public PositionDto toDto(Position position) {
        if (position == null) return null;
        return new PositionDto(position.getId(), position.getName());
    }
}
