package example;

import org.example.Apdex;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Thiago Garcia Tonato 99404

public class ApdexTest {

    private Apdex apdex;
    private static final double TOTAL_AMOSTRAS = 99404.0;

    @BeforeEach
    public void setUp() {
        apdex = new Apdex(); // arrange (contexto de preparação comum)
    }

    @Test
    public void calcApdexExcelente() {
        double satisfeitas = 0.94 * TOTAL_AMOSTRAS; // arrange
        double score = apdex.calculcarApdex(satisfeitas, 0, TOTAL_AMOSTRAS); // act
        Assertions.assertEquals(0.94, score, 0.001); // assert
    }

    @Test
    public void calcApdexBom() {
        double satisfeitas = 0.85 * TOTAL_AMOSTRAS; // arrange
        double score = apdex.calculcarApdex(satisfeitas, 0, TOTAL_AMOSTRAS); // act
        Assertions.assertEquals(0.85, score, 0.001); // assert
    }

    @Test
    public void calcApdexRazoavel() {
        double satisfeitas = 0.70 * TOTAL_AMOSTRAS; // arrange
        double score = apdex.calculcarApdex(satisfeitas, 0, TOTAL_AMOSTRAS); // act
        Assertions.assertEquals(0.70, score, 0.001); // assert
    }

    @Test
    public void calcApdexRuim() {
        double satisfeitas = 0.50 * TOTAL_AMOSTRAS; // arrange
        double score = apdex.calculcarApdex(satisfeitas, 0, TOTAL_AMOSTRAS); // act
        Assertions.assertEquals(0.50, score, 0.001); // assert
    }

    @Test
    public void calcApdexInaceitavel() {
        double satisfeitas = 0.49 * TOTAL_AMOSTRAS; // arrange
        double score = apdex.calculcarApdex(satisfeitas, 0, TOTAL_AMOSTRAS); // act
        Assertions.assertEquals(0.49, score, 0.001); // assert
    }
}