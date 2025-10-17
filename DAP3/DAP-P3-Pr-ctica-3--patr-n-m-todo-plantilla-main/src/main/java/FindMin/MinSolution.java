package FindMin;

import DivConquerTemplate.Solution;

/**
 * @file MinSolution.java
 * @brief Solución que encapsula el valor mínimo encontrado en un subarray.
 *
 * Campo público:
 * - value: entero que contiene el mínimo encontrado.
 */
public class MinSolution implements Solution {
    public int value;

    public MinSolution(int value) {
        this.value = value;
    }
}