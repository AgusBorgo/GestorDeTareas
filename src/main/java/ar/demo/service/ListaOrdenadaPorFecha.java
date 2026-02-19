package ar.demo.service;

import ar.demo.model.Task;
import ar.demo.structures.implementaciones.ListaOrdenadaNodos;
import ar.demo.util.Date;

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
