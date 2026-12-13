package es.iesquevedo.domain.error;

import es.iesquevedo.common.Constantes;

public class HistoriaNoEncontradaError extends DatabaseError {
    public HistoriaNoEncontradaError() {
        super(Constantes.HISTORIA_NO_ENCONTRADA_ERROR);
    }
}
