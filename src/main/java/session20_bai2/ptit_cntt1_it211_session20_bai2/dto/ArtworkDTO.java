package session20_bai2.ptit_cntt1_it211_session20_bai2.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArtworkDTO {

    private Long id;

    private String title;

    private String description;

    private boolean published;

    private String ownerName;
}