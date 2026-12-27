package Ejercicio_2;

/** Base queue of exams that holds the front (fr) and rear (fi) indexes. */
public class ColaExamen extends VectorExamen {
	protected int fr, fi;

	ColaExamen() {
		fr = fi = -1;
	}
}
