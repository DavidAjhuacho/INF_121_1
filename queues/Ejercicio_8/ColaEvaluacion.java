package Ejercicio_8;

/** Base queue of evaluations that holds the front (fr) and rear (fi) indexes. */
public class ColaEvaluacion extends VectorEvaluacion {
	protected int fr, fi;

	ColaEvaluacion() {
		fr = fi = -1;
	}
}
