package MergeSort;

import DivConquerTemplate.Problem;

/**
 * @file SortProblem.java
 * @brief Representa un subproblema para ordenación por merge sort en un array.
 *
 * Campos públicos:
 * - array: referencia al array de enteros.
 * - start: índice inclusivo de inicio del subarray.
 * - end: índice exclusivo del final del subarray.
 *
 * El subarray considerado es [start, end).
 */
public class SortProblem implements Problem {
    public int[] array;
    public int start, end;

    public SortProblem(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }
}