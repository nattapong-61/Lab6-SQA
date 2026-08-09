// นายณัฐพงศ์ กรธนกิจ 673380038-9 sec.01

package sqa.lab;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class EEDTTest {
    private QuadraticEquation qe = new QuadraticEquation();

    @ParameterizedTest
    @CsvSource({
        "0,10,20,NOT_QUADRATIC",
        "2,8,2,REAL_ROOTS",
        "2,4,2,EQUAL_ROOTS",
        "2,1,5,IMAGINARY_ROOTS"
    })
    void testEEDT_ValidInput(int a,int b,int c,RootNature expected){
        assertEquals(expected, qe.determineRootNature(a, b, c));
    }
    @ParameterizedTest
    @CsvSource({
        "-5,10,10",
        "105,10,10"
    })
    void testEEDT_InValidInput(int a,int b,int c){
        assertThrows(IllegalArgumentException.class, ()->{
            qe.determineRootNature(a,b,c);
        });
    }
}
