package entities;

import enums.TipoSuscripcion;
import exceptions.PinInvalidoException;

public class SuscripcionFamiliar extends Suscripcion {
    private int pinParental;

    public SuscripcionFamiliar(int idUsuario, int diasVigencia, int pinParental) throws PinInvalidoException {
        super(idUsuario, diasVigencia);
        validarPin(pinParental);
        this.pinParental = pinParental;
    }

    public int getPinParental() {return pinParental;}
    public void setPinParental(int pinParental) {this.pinParental = pinParental;}


    private void validarPin(int pinParental) throws PinInvalidoException {
        if (String.valueOf(pinParental).length() != 4) {
            throw new PinInvalidoException();
        }
    }

    @Override
    public TipoSuscripcion getTipoSuscripcion() {
        return TipoSuscripcion.FAMILIAR;
    }
}
