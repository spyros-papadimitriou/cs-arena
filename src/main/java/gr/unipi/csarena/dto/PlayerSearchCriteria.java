package gr.unipi.csarena.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlayerSearchCriteria {

    private String familyName;
    private String givenName;
    private Integer teamId;
    private Integer positionId;

    private int page = 1;
    private int size = 10;

    public String getQueryString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("?search");

        if (familyName != null)
            stringBuilder.append("&familyName=").append(familyName);
        if (givenName != null)
            stringBuilder.append("&givenName=").append(givenName);
        if (teamId != null)
            stringBuilder.append("&teamId=").append(teamId);
        if (positionId != null)
            stringBuilder.append("&positionId=").append(positionId);


        return stringBuilder.toString();
    }
}
