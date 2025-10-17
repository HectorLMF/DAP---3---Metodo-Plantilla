package DivConquerTemplate;

/**
 * @file DivConqTemplate.java
 * @brief Plantilla abstracta para algoritmos divide y vencerás.
 *
 * Esta clase define el flujo general del patrón divide-and-conquer a través del
 * método final solve(Problem p): comprueba si el problema es simple
 * (isSimple). Si lo es, resuelve el caso base con simplySolve. Si no, descompone
 * el problema (decompose), resuelve recursivamente cada subproblema y combina
 * sus soluciones (combine).
 *
 * Las subclases deben implementar los cuatro métodos abstractos:
 * - isSimple: determina si el problema es caso base.
 * - simplySolve: resuelve el caso base.
 * - decompose: genera los subproblemas.
 * - combine: fusiona las soluciones parciales.
 */
abstract public class DivConqTemplate {

    final public Solution solve(Problem p) {
        if (isSimple(p)) {
            return simplySolve(p);
        }
        else {
            Problem[] problems = decompose(p);
            Solution[] solutions = new Solution[problems.length];

            for (int i = 0; i < problems.length; i++) {
                solutions[i] = solve(problems[i]);
            }

            return combine(p, solutions);
        }
    }

    abstract protected boolean isSimple(Problem p);
    abstract protected Solution simplySolve(Problem p);
    abstract protected Problem[] decompose(Problem p);
    abstract protected Solution combine(Problem p, Solution[] ss);

}