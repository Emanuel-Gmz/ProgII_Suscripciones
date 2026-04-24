package entities;

import enums.TipoSuscripcion;

public abstract class Suscripcion {
    private int codigoSuscripcion;
    private int idUsuario;
    private int diasVigencia;

    public Suscripcion(int idUsuario, int diasVigencia) {
        this.idUsuario = idUsuario;
        this.diasVigencia = diasVigencia;
    }

    public abstract TipoSuscripcion getTipoSuscripcion();

    //GETT
    public int getCodigoSuscripcion() {return codigoSuscripcion;}
    public int getIdUsuario() {return idUsuario;}
    public int getDiasVigencia() {return diasVigencia;}

    //SETT
    public void setCodigoSuscripcion(int codigoSuscripcion) {this.codigoSuscripcion = codigoSuscripcion;}
    public void setIdUsuario(int idUsuario) {this.idUsuario = idUsuario;}
    public void setDiasVigencia(int diasVigencia) {this.diasVigencia = diasVigencia;}

    @Override
    public String toString() {
        return "Suscripcion{" +
                "codigoSuscripcion=" + codigoSuscripcion +
                ", idUsuario=" + idUsuario +
                ", diasVigencia=" + diasVigencia +
                '}';
    }
}
