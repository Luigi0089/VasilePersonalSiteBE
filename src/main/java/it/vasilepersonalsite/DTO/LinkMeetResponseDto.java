package it.vasilepersonalsite.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Esito del tentativo amministrativo di creare il collegamento Google Meet.
 * La lezione resta confermata anche quando Google non restituisce un link.
 */
@Data
@AllArgsConstructor
public class LinkMeetResponseDto {

    private LezioneResponseDto lezione;
    private boolean linkMeetCreato;
}
