package FindMax;

import DivConquerTemplate.DivConqTemplate;
import DivConquerTemplate.Problem;
import DivConquerTemplate.Solution;

/**
 * @file MaxDivConq.java
 * @brief Implementación de la plantilla para encontrar el máximo en un array.
 *
 * Implementa los métodos abstractos de DivConqTemplate para el caso concreto
 * de búsqueda del máximo: identifica caso base (subarray de longitud 1),
 * resuelve el caso base devolviendo el valor del elemento, descompone el
 * intervalo en dos mitades y combina las soluciones tomando el máximo.
 */
public class MaxDivConq extends DivConqTemplate {

    protected boolean isSimple(Problem p) {
        MaxProblem mp = (MaxProblem) p;
        return (mp.end - mp.start) == 1;
    }

    protected Solution simplySolve(Problem p) {
        MaxProblem mp = (MaxProblem) p;
        return new MaxSolution(mp.array[mp.start]);
    }

    protected Problem[] decompose(Problem p) {
        MaxProblem mp = (MaxProblem) p;
        int mid = (mp.start + mp.end) / 2;
        return new Problem[] {
                new MaxProblem(mp.array, mp.start, mid),
                new MaxProblem(mp.array, mid, mp.end)
        };
    }

    protected Solution combine(Problem p, Solution[] ss) {
        int max1 = ((MaxSolution) ss[0]).value;
        int max2 = ((MaxSolution) ss[1]).value;
        return new MaxSolution(Math.max(max1, max2));
    }
}
