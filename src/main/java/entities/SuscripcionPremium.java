package entities;

import enums.TipoSuscripcion;

public class SuscripcionPremium extends Suscripcion {
    public SuscripcionPremium(int idUsuario, int diasVigencia) {
        super(idUsuario, diasVigencia);
    }

    @Override
    public TipoSuscripcion getTipoSuscripcion() {
        return TipoSuscripcion.PREMIUM;
    }
}
