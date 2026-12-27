package Ejercicio_8;

/** Base queue of students that holds the front (fr) and rear (fi) indexes. */
public class ColaEstudiante extends VectorEstudiante {
	protected int fr, fi;

	ColaEstudiante() {
		fr = fi = -1;
	}
}
