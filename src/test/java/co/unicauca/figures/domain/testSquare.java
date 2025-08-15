/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.unicauca.figures.domain;


import org.junit.jupiter.api.Test;
import co.unicauca.figures.domain.Square;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 *
 * @author LEFO
 */
public class testSquare {
    
    public testSquare() {
    
    }

    @Test
    public void testArea()
    {
        Square square = new Square(1);
        System.out.println("Calculando area");
        assertEquals(1,square.calculateArea());
    }
    @Test
    public void testPerimeter()
    {
        Square square = new Square(1);
        System.out.println("Calculando perimetro");
        assertEquals(4,square.calculateArea());
    }
}
