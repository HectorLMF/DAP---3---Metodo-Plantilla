package org.example;

import FindMax.MaxDivConq;
import FindMax.MaxProblem;
import FindMax.MaxSolution;
import FindMin.MinDivConq;
import FindMin.MinProblem;
import FindMin.MinSolution;
import MergeSort.MergeSortDivConq;
import MergeSort.SortProblem;
import MergeSort.SortSolution;

/**
 * @file Main.java
 * @brief Programa de ejemplo que demuestra el uso de las implementaciones
 *        divide-and-conquer: búsqueda del máximo, mínimo y merge sort.
 *
 * Ejecuta tres ejemplos sobre un array de enteros y muestra por pantalla
 * los resultados.
 */
public class Main {
    public static void main(String[] args) {
        int[] datos = {5, 2, 9, 1, 7};

        // Ejemplo 1: máximo
        MaxDivConq maxAlg = new MaxDivConq();
        MaxProblem maxProb = new MaxProblem(datos, 0, datos.length);
        MaxSolution maxSol = (MaxSolution) maxAlg.solve(maxProb);
        System.out.println("Máximo: " + maxSol.value);

        // Ejemplo 2: merge sort
        MergeSortDivConq sortAlg = new MergeSortDivConq();
        SortProblem sortProb = new SortProblem(datos, 0, datos.length);
        SortSolution sortSol = (SortSolution) sortAlg.solve(sortProb);
        System.out.print("Ordenado: ");

        for (int n : sortSol.sorted) System.out.print(n + " ");

        System.out.println();

        //MODIFICACIÓN - Max y Min

        System.out.println("-----MODIFICACIÓN MÁXIMO Y MÍNIMO-----");
        MinDivConq minAlg = new MinDivConq();
        MinProblem minProb = new MinProblem(datos,0, datos.length);
        MinSolution minSol = (MinSolution) minAlg.solve(minProb);

        System.out.println("Máximo: " + maxSol.value);
        System.out.println("Mínimo: "+ minSol.value );
    }
}
