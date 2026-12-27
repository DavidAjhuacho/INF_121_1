package Ejercicio_4;

/** Base queue of books that holds the front (fr) and rear (fi) indexes. */
public class ColaLibro extends VectorLibro {
	protected int fr, fi;

	ColaLibro() {
		fr = fi = -1;
	}
}
