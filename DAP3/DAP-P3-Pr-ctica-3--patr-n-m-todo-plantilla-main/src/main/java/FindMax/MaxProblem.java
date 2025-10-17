package FindMax;

import DivConquerTemplate.Problem;

/**
 * @file MaxProblem.java
 * @brief Representa un subproblema para búsqueda del máximo en un array.
 *
 * Campos públicos:
 * - array: referencia al array de enteros.
 * - start: índice inclusivo de inicio del subarray.
 * - end: índice exclusivo del final del subarray.
 *
 * El subarray considerado es [start, end).
 */
public class MaxProblem implements Problem {
    public int[] array;
    public int start, end;

    public MaxProblem(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }
}
