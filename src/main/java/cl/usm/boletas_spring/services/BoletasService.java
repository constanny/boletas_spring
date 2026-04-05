package cl.usm.boletas_spring.services;

import org.springframework.stereotype.Service;

@Service
public class BoletasService {

    private static final double MULTIPLICADOR = 0.8475;
    public double calcularNeto(double valor){
        return valor * MULTIPLICADOR;
    }
    public double calcularBruto (double valor){
        return valor/MULTIPLICADOR;
    }
}
