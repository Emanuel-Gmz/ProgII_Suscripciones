package dao;

import entities.Suscripcion;
import entities.SuscripcionEstandar;
import entities.SuscripcionPremium;
import entities.SuscripcionFamiliar;
import exceptions.PinInvalidoException;
import interfaces.AdmConexion;
import interfaces.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class SuscripcionDAO implements AdmConexion, DAO<Suscripcion, Integer> {
    private static final String SQL_INSERT = "INSERT INTO suscripciones (id_usuario, dias_vigencia, tipo_suscripcion, pin_acceso_parental) VALUES (?, ?, ?, ?)";
    private static final String SQL_UPDATE = "UPDATE suscripciones SET id_usuario = ?, dias_vigencia = ?, tipo_suscripcion = ?, pin_acceso_parental = ? WHERE codigo_suscripcion = ?";
    private static final String SQL_DELETE = "DELETE FROM suscripciones WHERE codigo_suscripcion = ?";
    private static final String SQL_GETALL = "SELECT * FROM suscripciones ORDER BY codigo_suscripcion ASC";
    private static final String SQL_GETBYID = "SELECT * FROM suscripciones WHERE codigo_suscripcion = ?";
    private static final String SQL_EXISTSBYID = "SELECT 1 FROM suscripciones WHERE codigo_suscripcion = ?";

    @Override
    public Connection obtenerConexion() {
        return AdmConexion.super.obtenerConexion();
    }

    @Override
    public List<Suscripcion> getAll() {
        List<Suscripcion> lista = new ArrayList<>();

        try (Connection conn = obtenerConexion();
             PreparedStatement pst = conn.prepareStatement(SQL_GETALL);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Suscripcion suscripcion = null;
                String tipo = rs.getString("tipo_suscripcion");
                int idUsuario = rs.getInt("id_usuario");
                int dias = rs.getInt("dias_vigencia");
                int codigo = rs.getInt("codigo_suscripcion");

                if ("FAMILIAR".equals(tipo)) {
                    try {
                        int pin = rs.getInt("pin_acceso_parental");
                        suscripcion = new SuscripcionFamiliar(idUsuario, dias, pin);
                    } catch (PinInvalidoException e) {
                        System.out.println("Error de PIN en BD para el código " + codigo);
                    }
                } else if ("PREMIUM".equals(tipo)) {
                    suscripcion = new SuscripcionPremium(idUsuario, dias);
                } else {
                    suscripcion = new SuscripcionEstandar(idUsuario, dias);
                }

                if (suscripcion != null) {
                    suscripcion.setCodigoSuscripcion(codigo);
                    lista.add(suscripcion);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al crear el statement.");
            throw new RuntimeException(e);
        }
        return lista;
    }

    @Override
    public void insert(Suscripcion objeto) {
        try (Connection conn = obtenerConexion();
             PreparedStatement pst = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            pst.setInt(1, objeto.getIdUsuario());
            pst.setInt(2, objeto.getDiasVigencia());
            pst.setString(3, objeto.getTipoSuscripcion().toString());

            // Manejo específico del PIN solo si es Familiar
            if (objeto instanceof SuscripcionFamiliar) {
                pst.setInt(4, ((SuscripcionFamiliar) objeto).getPinParental());
            } else {
                pst.setNull(4, java.sql.Types.INTEGER);
            }

            int resultado = pst.executeUpdate();

            if (resultado == 1) {
                System.out.println("Suscripción agregada correctamente.");
                try (ResultSet rs = pst.getGeneratedKeys()) {
                    if (rs.next()) {
                        objeto.setCodigoSuscripcion(rs.getInt(1));
                        System.out.println("El código asignado es: " + objeto.getCodigoSuscripcion());
                    }
                }
            } else {
                System.out.println("No se pudo agregar la suscripción.");
            }

        } catch (SQLException e) {
            System.out.println("Error al crear el statement.");
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Suscripcion objeto) {
        if (this.existsById(objeto.getCodigoSuscripcion())) {
            try (Connection conn = obtenerConexion();
                 PreparedStatement pst = conn.prepareStatement(SQL_UPDATE)) {
                pst.setInt(1, objeto.getIdUsuario());
                pst.setInt(2, objeto.getDiasVigencia());
                pst.setString(3, objeto.getTipoSuscripcion().toString());

                if (objeto instanceof SuscripcionFamiliar) {
                    pst.setInt(4, ((SuscripcionFamiliar) objeto).getPinParental());
                } else {
                    pst.setNull(4, java.sql.Types.INTEGER);
                }
                pst.setInt(5, objeto.getCodigoSuscripcion());

                int resultado = pst.executeUpdate();

                if (resultado == 1) {
                    System.out.println("Suscripción actualizada correctamente");
                } else {
                    System.out.println("No se pudo actualizar la suscripción");
                }

            } catch (SQLException e) {
                System.out.println("Error al crear el statement.");
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("La suscripción con código " + objeto.getCodigoSuscripcion() + " no existe.");
        }
    }

    @Override
    public void delete(Integer id) {
        try (Connection conn = obtenerConexion();
             PreparedStatement pst = conn.prepareStatement(SQL_DELETE)) {
            pst.setInt(1, id);
            int resultado = pst.executeUpdate();
            if (resultado == 1) {
                System.out.println("Suscripción eliminada correctamente");
            } else {
                System.out.println("No se encontró la suscripción para eliminar");
            }
        } catch (SQLException e) {
            System.out.println("Error al crear el statement.");
            throw new RuntimeException(e);
        }
    }

    @Override
    public Suscripcion getById(Integer id) {
        Suscripcion suscripcion = null;
        try (Connection conn = obtenerConexion();
             PreparedStatement pst = conn.prepareStatement(SQL_GETBYID)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String tipo = rs.getString("tipo_suscripcion");
                    int idUsuario = rs.getInt("id_usuario");
                    int dias = rs.getInt("dias_vigencia");
                    int codigo = rs.getInt("codigo_suscripcion");

                    if ("FAMILIAR".equals(tipo)) {
                        try {
                            int pin = rs.getInt("pin_acceso_parental");
                            suscripcion = new SuscripcionFamiliar(idUsuario, dias, pin);
                        } catch (PinInvalidoException e) {
                            System.out.println("Error de PIN en BD para el código " + codigo);
                        }
                    } else if ("PREMIUM".equals(tipo)) {
                        suscripcion = new SuscripcionPremium(idUsuario, dias);
                    } else {
                        suscripcion = new SuscripcionEstandar(idUsuario, dias);
                    }

                    if (suscripcion != null) {
                        suscripcion.setCodigoSuscripcion(codigo);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al crear el statement.");
            throw new RuntimeException(e);
        }

        return suscripcion;
    }

    @Override
    public boolean existsById(Integer id) {
        boolean existe = false;

        try (Connection conn = obtenerConexion();
             PreparedStatement pst = conn.prepareStatement(SQL_EXISTSBYID)) {

            pst.setInt(1, id);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    existe = true;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al crear el statement.");
            throw new RuntimeException(e);
        }

        return existe;
    }
}
