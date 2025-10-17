package FindMax;

import DivConquerTemplate.Solution;

/**
 * @file MaxSolution.java
 * @brief Solución que encapsula el valor máximo encontrado en un subarray.
 *
 * Campo público:
 * - value: entero que contiene el máximo encontrado.
 */
public class MaxSolution implements Solution {
    public int value;

    public MaxSolution(int value) {
        this.value = value;
    }
}