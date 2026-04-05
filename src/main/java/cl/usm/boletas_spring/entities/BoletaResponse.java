package cl.usm.boletas_spring.entities;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor

public class BoletaResponse implements Serializable {
    private int valorBruto;
    private int valorLiquido;

}
