package com.Carrillo.Benjamin.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Evento {
    private int id;
    @NotBlank
    private String nombreEvento;
    @NotBlank 
    private String tipoEvento;
    @NotBlank
    private String fechaEvento;
    @NotBlank
    private String ubicacionEvento;
    @NotBlank
    private int cantidadParticipantes;
}
