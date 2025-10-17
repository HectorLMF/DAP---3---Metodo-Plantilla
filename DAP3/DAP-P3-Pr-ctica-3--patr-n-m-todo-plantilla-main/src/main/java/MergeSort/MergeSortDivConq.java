package MergeSort;

import DivConquerTemplate.DivConqTemplate;
import DivConquerTemplate.Problem;
import DivConquerTemplate.Solution;

/**
 * Clase MergeSortDivConq.
 *
 * Implementación de la plantilla para ordenación mediante merge sort.
 * Descompone el array en subarrays, resuelve recursivamente y combina
 * las soluciones mediante la función privada merge que mezcla dos arrays
 * ordenados.
 */
public class MergeSortDivConq extends DivConqTemplate {

    @Override
    protected boolean isSimple(Problem p) {
        SortProblem sp = (SortProblem) p;
        return (sp.end - sp.start) <= 1;
    }

    @Override
    protected Solution simplySolve(Problem p) {
        SortProblem sp = (SortProblem) p;
        int[] single = { sp.array[sp.start] };
        return new SortSolution(single);
    }

    @Override
    protected Problem[] decompose(Problem p) {
        SortProblem sp = (SortProblem) p;
        int mid = (sp.start + sp.end) / 2;
        return new Problem[] {
                new SortProblem(sp.array, sp.start, mid),
                new SortProblem(sp.array, mid, sp.end)
        };
    }

    @Override
    protected Solution combine(Problem p, Solution[] ss) {
        int[] left = ((SortSolution) ss[0]).sorted;
        int[] right = ((SortSolution) ss[1]).sorted;
        int[] merged = merge(left, right);
        return new SortSolution(merged);
    }

    private int[] merge(int[] a, int[] b) {
        int[] res = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length)
            res[k++] = (a[i] < b[j]) ? a[i++] : b[j++];
        while (i < a.length) res[k++] = a[i++];
        while (j < b.length) res[k++] = b[j++];
        return res;
    }
}