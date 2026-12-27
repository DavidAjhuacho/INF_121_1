package Ejercicio_8;

/** Simple (linear) queue of evaluations. */
public class ColaSimpleEvaluacion extends ColaEvaluacion {

	// fr points to the slot before the first element, so fr == fi means no elements.
	boolean esVacia() {
		return (fr == fi);
	}

	boolean esLlena() {
		return (fi == max - 1);
	}

	void adicionar(Evaluacion x) {
		if (!esLlena()) {
			fi++;
			v[fi] = x;
		} else {
			System.out.println("Cola Simple llena!");
		}
	}

	// Returns an empty evaluation if the queue is empty.
	// Indexes are reset when the last element leaves, so the array can be reused.
	Evaluacion eliminar() {
		Evaluacion x = new Evaluacion();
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
			Evaluacion x = new Evaluacion();
			x.leer();
			adicionar(x);
		}
	}

	// Moves every element of Z to the end of this queue, leaving Z empty.
	void vaciar(ColaSimpleEvaluacion Z) {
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
		System.out.println("Cola simple Evaluacion:");
		for (int i = 0; i < n; i++) {
			Evaluacion x = eliminar();
			x.mostrar();
			adicionar(x);
		}
		System.out.println("....");
	}
}
