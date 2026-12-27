package Ejercicio_6;

/** Circular queue of cats. */
public class ColaCircularMichi extends ColaMichi {

	// Adding max keeps the result positive when fi has wrapped around behind fr.
	public int nroElem() {
		return (fi - fr + max) % max;
	}

	public boolean esVacia() {
		return nroElem() == 0;
	}

	// One slot is always left free; otherwise a full queue would look empty (fr == fi).
	public boolean esLlena() {
		return nroElem() == max - 1;
	}

	// The rear index wraps to 0 after the last slot.
	public void adicionar(Michi elem) {
		if (!esLlena()) {
			fi = (fi + 1) % max;
			v[fi] = elem;
		} else {
			System.out.println("cola circular llena!!!");
		}
	}

	// The front index wraps to 0 after the last slot.
	// Returns an empty cat if the queue is empty.
	public Michi eliminar() {
		Michi elem = new Michi();
		if (!esVacia()) {
			fr = (fr + 1) % max;
			elem = v[fr];
		} else {
			System.out.println("Cola circular vacia!!");
		}
		return elem;
	}

	// Moves every element of z to the end of this queue, leaving z empty.
	public void vaciar(ColaCircularMichi z) {
		while (!z.esVacia()) {
			adicionar(z.eliminar());
		}
	}

	public void llenar(int n) {
		for (int i = 1; i <= n; i++) {
			Michi x = new Michi();
			x.leer();
			adicionar(x);
		}
	}

	// Prints while moving the elements to an auxiliary queue, then moves them back.
	public void mostrar() {
		ColaCircularMichi aux = new ColaCircularMichi();
		System.out.println("Cola Circular Michi:");
		while (!esVacia()) {
			Michi elem = eliminar();
			elem.mostrar();
			aux.adicionar(elem);
		}
		vaciar(aux);
	}
}
