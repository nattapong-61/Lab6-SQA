// นายณัฐพงศ์ กรธนกิจ 673380038-9 sec.01

package sqa.lab;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


public class LEDTTest {
 
    private QuadraticEquation qe = new QuadraticEquation();

    @ParameterizedTest
    @CsvSource({
        "0,5,5, NOT_QUADRATIC",
        "1,5,1, REAL_ROOTS",
        "1,2,1, EQUAL_ROOTS",
        "1,1,5, IMAGINARY_ROOTS",
    })
    void testLEDT_ValidInput(int a,int b,int c, RootNature expected){
        assertEquals(expected, qe.determineRootNature(a,b,c));
    }
    @ParameterizedTest()
    @CsvSource({
        "-1, 5, 5",
        "5, 105, 5",
        "5, 5, -10"
})
    void testLEDT_InvalidInput(int a,int b,int c){
        assertThrows(IllegalArgumentException.class,()->{ 
            qe.determineRootNature(a, b, c);      
        });
    }
    
}
