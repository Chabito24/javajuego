package codemath.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Banco de preguntas inicial de CodeMath Adventure.
 * Construye los tres niveles definidos para la primera versión del juego.
 */
public class QuestionBank {

    /**
     * Crea los niveles iniciales del juego con cinco preguntas por nivel.
     *
     * @return lista de niveles configurados
     */
    public List<Level> createLevels() {
        List<Level> levels = new ArrayList<>();

        Level levelOne = new Level(1, 50);
        levelOne.addQuestion(new MathQuestion("¿Cuánto es 5 + 3?", "8", 10));
        levelOne.addQuestion(new MathQuestion("¿Cuánto es 10 - 4?", "6", 10));
        levelOne.addQuestion(new MathQuestion("¿Cuánto es 3 x 4?", "12", 10));
        levelOne.addQuestion(new MathQuestion("¿Cuánto es 20 / 5?", "4", 10));
        levelOne.addQuestion(new MathQuestion("¿Cuánto es 7 + 6?", "13", 10));

        Level levelTwo = new Level(2, 100);
        levelTwo.addQuestion(new MathQuestion("¿Cuánto es 12 x 3?", "36", 20));
        levelTwo.addQuestion(new MathQuestion("¿Cuánto es 45 / 5?", "9", 20));
        levelTwo.addQuestion(new MathQuestion("¿Cuánto es 18 + 27?", "45", 20));
        levelTwo.addQuestion(new MathQuestion("¿Cuánto es 9 x 8?", "72", 20));
        levelTwo.addQuestion(new MathQuestion("¿Cuánto es 100 - 37?", "63", 20));

        Level levelThree = new Level(3, 150);
        levelThree.addQuestion(new LogicQuestion("Completa la secuencia: 2, 4, 6, 8, __", "10", 30));
        levelThree.addQuestion(new LogicQuestion("Completa la secuencia: 5, 10, 15, 20, __", "25", 30));
        levelThree.addQuestion(new LogicQuestion("Si todos los gatos son animales y Kori es un gato, ¿Kori es animal? Responde sí o no.", "sí", 30));
        levelThree.addQuestion(new LogicQuestion("¿Qué número falta?: 1, 1, 2, 3, 5, __", "8", 30));
        levelThree.addQuestion(new LogicQuestion("Si hoy es lunes, ¿qué día será mañana?", "martes", 30));

        levels.add(levelOne);
        levels.add(levelTwo);
        levels.add(levelThree);

        return levels;
    }
}