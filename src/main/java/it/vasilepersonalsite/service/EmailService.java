package it.vasilepersonalsite.service;

import it.vasilepersonalsite.DTO.LezioneResponseDto;
import it.vasilepersonalsite.entity.PrenotazioneLezione;

public interface EmailService {

     void sendNotificaLezione(LezioneResponseDto lezione, String mailStudente, boolean isModifca);

     void confermaLezione(PrenotazioneLezione lezione);

     void inviaLinkMeet(PrenotazioneLezione lezione);

     void notificaErroreCreazioneMeet(PrenotazioneLezione lezione);

     void annullaLezione(PrenotazioneLezione lezione);

     void sendNotificaUtenzaBloccata(String username, int tentativi, String codiceSblocco);


}
