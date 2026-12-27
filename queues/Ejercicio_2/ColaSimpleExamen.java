package Ejercicio_2;

/** Simple (linear) queue of exams. */
public class ColaSimpleExamen extends ColaExamen {

	// fr points to the slot before the first element, so fr == fi means no elements.
	boolean esVacia() {
		return (fr == fi);
	}

	boolean esLlena() {
		return (fi == max - 1);
	}

	void adicionar(Examen x) {
		if (!esLlena()) {
			fi++;
			v[fi] = x;
		} else {
			System.out.println("Cola Simple llena!");
		}
	}

	// Returns an empty exam if the queue is empty.
	// Indexes are reset when the last element leaves, so the array can be reused.
	Examen eliminar() {
		Examen x = new Examen();
		if (!esVacia()) {
			fr++;
			x = v[fr];
			if (fr == fi) {
				fr = fi = -1;
			}
		} else {
			System.out.println("Cola Simple vacia!");
		}
		return x;
	}

	void llenar(int n) {
		for (int i = 0; i < n; i++) {
			Examen x = new Examen();
			x.leer();
			adicionar(x);
		}
	}

	// Moves every element of Z to the end of this queue, leaving Z empty.
	void vaciar(ColaSimpleExamen Z) {
		while (!Z.esVacia()) {
			adicionar(Z.eliminar());
		}
	}

	int nroElementos() {
		return (fi - fr);
	}

	// Rotates the queue once (remove, print, add back) so it keeps its original order.
	void mostrar() {
		int n = nroElementos();
		System.out.println("Cola simple Examen:");
		for (int i = 0; i < n; i++) {
			Examen x = eliminar();
			x.mostrar();
			adicionar(x);
		}
		System.out.println("....");
	}
}
