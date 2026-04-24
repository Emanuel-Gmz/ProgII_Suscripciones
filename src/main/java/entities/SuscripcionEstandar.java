package entities;

import enums.TipoSuscripcion;

public class SuscripcionEstandar extends Suscripcion {
    public SuscripcionEstandar(int idUsuario, int diasVigencia) {
        super(idUsuario, diasVigencia);
    }

    @Override
    public TipoSuscripcion getTipoSuscripcion() {
        return TipoSuscripcion.ESTANDAR;
    }
}