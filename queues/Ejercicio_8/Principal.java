package Ejercicio_8;

import java.util.Scanner;

/** Exercise 8: groups evaluations by student and shows the students with the lowest total. */
public class Principal {

	// Reorders A so the evaluations follow the order of the students in B.
	// Matching evaluations go to "aux", which is appended back to A at the end.
	static void ordenarPorEstudiante(ColaSimpleEvaluacion A, ColaCircularEstudiante B) {
		int n = B.nroElem();
		ColaSimpleEvaluacion aux = new ColaSimpleEvaluacion();
		for (int i = 0; i < n; i++) {
			//Para cada estudiante agrupamos sus notas
			Estudiante x = B.eliminar();
			int m = A.nroElementos();
			for (int j = 0; j < m; j++) {
				Evaluacion y = A.eliminar();
				if (x.getCi() == y.getCi()) {
					aux.adicionar(y);
				} else {
					A.adicionar(y);
				}
			}
			B.adicionar(x);
		}
		A.vaciar(aux);
	}

	// First pass finds the lowest sum of grades; second pass prints every student with that sum.
	// Both queues are rotated fully, so they keep their order.
	static void mostrarEstudiantes(ColaSimpleEvaluacion A, ColaCircularEstudiante B) {
		int n = B.nroElem();
		int menorValor = 100000;
		for (int i = 0; i < n; i++) {
			Estudiante x = B.eliminar();
			int S = 0;
			int m = A.nroElementos();
			for (int j = 0; j < m; j++) {
				Evaluacion y = A.eliminar();
				if (x.getCi() == y.getCi()) {
					S += y.getNota();
				}
				A.adicionar(y);
			}
			if (S < menorValor) {
				menorValor = S;
			}
			B.adicionar(x);
		}

		for (int i = 0; i < n; i++) {
			Estudiante x = B.eliminar();
			int S = 0;
			int m = A.nroElementos();
			for (int j = 0; j < m; j++) {
				Evaluacion y = A.eliminar();
				if (x.getCi() == y.getCi()) {
					S += y.getNota();
				}
				A.adicionar(y);
			}
			if (S == menorValor) {
				System.out.println(x.getNombre());
			}
			B.adicionar(x);
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ColaSimpleEvaluacion A = new ColaSimpleEvaluacion();
		A.llenar(sc.nextInt());
		A.mostrar();

		ColaCircularEstudiante B = new ColaCircularEstudiante();
		B.llenar(sc.nextInt());
		B.mostrar();
	}
}
