package gr.unipi.csarena.dto;

public record PlayerDto(String givenName, String familyName, TeamDto team, PositionDto position) {
}
