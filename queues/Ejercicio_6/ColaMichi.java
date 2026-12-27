package Ejercicio_6;

/** Base queue of cats that holds the front (fr) and rear (fi) indexes. */
public class ColaMichi extends VectorMichi {
	protected int fr, fi;

	ColaMichi() {
		fr = fi = -1;
	}
}
