/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.unicauca.figures.domain;


import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import co.unicauca.figures.domain.Triangle;


/**
 *
 * @author LEFO
 */
public class testTriangle {
    

    @Test
    public void testArea() 
    {
        Triangle triangle = new Triangle(3,4,5);
        double expected = 3*4 /2;
        System.out.println("Calculando Area");
        assertEquals(expected, triangle.calculateArea());
    
    }
    @Test
     public void testPerimeter()
    {
        Triangle triangle = new Triangle(3,4,5);
        System.out.println("Calculando perimetro");
        double expected = 3+4+5;
        assertEquals(expected,triangle.calculateArea());
    }
    
}
