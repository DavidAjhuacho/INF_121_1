package Ejercicio_8;

/** Circular queue of students. */
public class ColaCircularEstudiante extends ColaEstudiante {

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
	public void adicionar(Estudiante elem) {
		if (!esLlena()) {
			fi = (fi + 1) % max;
			v[fi] = elem;
		} else {
			System.out.println("cola circular llena!!!");
		}
	}

	// The front index wraps to 0 after the last slot.
	// Returns an empty student if the queue is empty.
	public Estudiante eliminar() {
		Estudiante elem = new Estudiante();
		if (!esVacia()) {
			fr = (fr + 1) % max;
			elem = v[fr];
		} else {
			System.out.println("Cola circular vacia!!");
		}
		return elem;
	}

	// Moves every element of z to the end of this queue, leaving z empty.
	public void vaciar(ColaCircularEstudiante z) {
		while (!z.esVacia()) {
			adicionar(z.eliminar());
		}
	}

	public void llenar(int n) {
		for (int i = 1; i <= n; i++) {
			Estudiante x = new Estudiante();
			x.leer();
			adicionar(x);
		}
	}

	// Prints while moving the elements to an auxiliary queue, then moves them back.
	public void mostrar() {
		ColaCircularEstudiante aux = new ColaCircularEstudiante();
		System.out.println("Cola Circular Estudiante:");
		while (!esVacia()) {
			Estudiante elem = eliminar();
			elem.mostrar();
			aux.adicionar(elem);
		}
		vaciar(aux);
	}
}
