package FindMin;

import DivConquerTemplate.DivConqTemplate;
import DivConquerTemplate.Problem;
import DivConquerTemplate.Solution;

/**
 * @file MinDivConq.java
 * @brief Implementación de la plantilla para encontrar el mínimo en un array.
 *
 * Implementa los métodos abstractos de DivConqTemplate para el caso concreto
 * de búsqueda del mínimo: identifica caso base (subarray de longitud 1),
 * resuelve el caso base devolviendo el valor del elemento, descompone el
 * intervalo en dos mitades y combina las soluciones tomando el mínimo.
 */
public class MinDivConq extends DivConqTemplate {

    protected boolean isSimple(Problem p) {
        MinProblem mp = (MinProblem) p;
        return (mp.end - mp.start) == 1;
    }

    protected Solution simplySolve(Problem p) {
        MinProblem mp = (MinProblem) p;
        return new MinSolution(mp.array[mp.start]);
    }

    protected Problem[] decompose(Problem p) {
        MinProblem mp = (MinProblem) p;
        int mid = (mp.start + mp.end) / 2;
        
        return new Problem[] {
                new MinProblem(mp.array, mp.start, mid),
                new MinProblem(mp.array, mid, mp.end)
        };
    }

    protected Solution combine(Problem p, Solution[] ss) {
        int max1 = ((MinSolution) ss[0]).value;
        int max2 = ((MinSolution) ss[1]).value;
        return new MinSolution(Math.min(max1, max2));
    }
}
