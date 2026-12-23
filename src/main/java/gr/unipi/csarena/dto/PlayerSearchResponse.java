package gr.unipi.csarena.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class PlayerSearchResponse {
    private List<PlayerDto> players = new ArrayList<>();
    private Pagination pagination;
}
