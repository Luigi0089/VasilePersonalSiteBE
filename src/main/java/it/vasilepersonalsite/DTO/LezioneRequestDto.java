package it.vasilepersonalsite.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import it.vasilepersonalsite.validation.NoProfanity;
import it.vasilepersonalsite.validation.OnCreate;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class LezioneRequestDto {

    @Schema(description = "id della prenotazione", example = "e2d358b4-8dec-4081-bc0d-00fc8ef5597c")
    private String id;

    // obbligatorio solo in creazione: in modifica/annullamento non viene usato
    @NotBlank(groups = OnCreate.class)
    @NoProfanity
    @Schema(description = "Username dello studente", example = "Mario Rossi")
    private String nomeStudente;

    @NotBlank
    @NotNull
    @Schema(description = "Materia della lezione", example = "Analisi 1")
    @NoProfanity
    private String materia;  // es: "Analisi 1", "Geometria", ecc.

    @NotBlank
    @NotNull
    @Schema(description = "Livello scolastico dello studente",
            example = "Università")
    private String livello;  // es: "Scuole superiori", "Università"

    @Schema(description = "Note aggiuntive inserite dallo studente",
            example = "Preferisco esercizi sui limiti")
    @NoProfanity
    private String note;


    @NotNull
    @Schema(description = "Data della lezione (ISO 8601)",
            example = "2025-12-03T00:00:00Z")
    private LocalDate dataLezione;


    @NotNull
    @Schema(description = "Orario di inizio della lezione",
            example = "15:00:00")
    private LocalTime orarioInizio;


    @NotNull
    @Schema(description = "Orario di fine della lezione",
            example = "16:30:00")
    private LocalTime orarioFine;

    @Schema(description = "Codice univoco per modificare la prenotazione",
            example = "QRT23SE4")
    private String codiceModifica ;


    // obbligatoria solo in creazione (la colonna "mail" è NOT NULL);
    // in modifica si usa l'email già salvata
    @NotBlank(groups = OnCreate.class)
    @Email
    @Schema(description = "E-mail dello studente",
            example = "Pippo@gmail.com")
    private String email;

    // obbligatorio solo in creazione (prova e normale); in modifica/annullamento viene ignorato:
    // il numero salvato non si può né leggere né cambiare da qui
    @NotBlank(groups = OnCreate.class)
    @Pattern(regexp = "^\\+?[0-9 ()./-]{6,20}$",
            message = "Numero di telefono non valido")
    @ToString.Exclude
    @Schema(description = "Numero di telefono dello studente",
            example = "+39 333 1234567")
    private String telefono;

    @Schema(description = "Indica se la lezione è una lezione di prova",
            example = "false")
    private boolean lezioneDiProva;

}
