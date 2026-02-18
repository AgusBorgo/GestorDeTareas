package gestor.anse.ar;

import implementaciones.ListaOrdenadaNodos;

public class ListaOrdenadaPorFecha<T> extends ListaOrdenadaNodos<Date, Task> {

	@Override
	public int compare(Task dato1, Task dato2) {
		return dato1.getDate().compareTo(dato2.getDate());
	}

	@Override
	public int compareByKey(Date clave, Task elemento) {
		return clave.compareTo(elemento.getDate());
	}

}
