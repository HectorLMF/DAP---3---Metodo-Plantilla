package MergeSort;

import DivConquerTemplate.Solution;

/**
 * @file SortSolution.java
 * @brief Solución que encapsula un array ya ordenado.
 *
 * Campo público:
 * - sorted: array de enteros ordenado.
 */
public class SortSolution implements Solution {
    public int[] sorted;

    public SortSolution(int[] sorted) {
        this.sorted = sorted;
    }
}