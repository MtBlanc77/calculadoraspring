package cl.usm.calculadoraspring.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraServiceTest {

    CalculadoraService calculadoraService;

    @BeforeEach
    void setUp() {
        calculadoraService = new CalculadoraService();
    }

    @Test
    void calcularSumaOk() {
        double res = calculadoraService.calcular( "+",1,2);
        assertEquals(3,res);

    }

    @Test
    void calcularRestaOk() {
        double res = calculadoraService.calcular( "-",2,1);
        assertEquals(1,res);

    }

    @Test
    void calcularMultiplicacionOk() {
        double res = calculadoraService.calcular( "*",3,2);
        assertEquals(6,res);

    }

    @Test
    void calcularDivisionOk() {
        double res = calculadoraService.calcular( "/",6,2);
        assertEquals(3,res);

    }

    @Test
    void calcularDivisionNok() {
        Exception ex = assertThrows(NumberFormatException.class, ()->{
            double res = calculadoraService.calcular( "/",5,0);
        });
        assertEquals("can't divide by zero", ex.getMessage());



    }

    @Test
    void calcularOperationNok() {
        Exception ex = assertThrows(NumberFormatException.class, ()->{
            double res = calculadoraService.calcular( "fake",5,5);
        });
        assertEquals("Invalid operation", ex.getMessage());



    }


}