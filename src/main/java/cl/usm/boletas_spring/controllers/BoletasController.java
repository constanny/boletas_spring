package cl.usm.boletas_spring.controllers;


import cl.usm.boletas_spring.entities.BoletaRequest;
import cl.usm.boletas_spring.entities.BoletaResponse;
import cl.usm.boletas_spring.services.BoletasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BoletasController {

    @Autowired
    private BoletasService boletasService;

    // endpoint post que pide el ejercicio
    @PostMapping("/calcular-neto")
    // requestbody boletarequest request: recibe el valor 100000
    public ResponseEntity<BoletaResponse> calcularNeto( @RequestBody BoletaRequest request){

        //Validacion de valor invalido
        if (request.getValor() <= 0 ){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        // Usa la formula liquido= bruto * 0.8475
        double resultado = boletasService.calcularNeto(request.getValor());

        // construye valorbruto=input y valorliquido=resultado
        BoletaResponse response = new BoletaResponse(request.getValor(), (int)resultado);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/calcular-bruto")
    public ResponseEntity<BoletaResponse> calcularBruto( @RequestBody BoletaRequest request){
        if (request.getValor() <= 0 ){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        double resultado = boletasService.calcularBruto(request.getValor());

        BoletaResponse response = new BoletaResponse((int)resultado, request.getValor());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
