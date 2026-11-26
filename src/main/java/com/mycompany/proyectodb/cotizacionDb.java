/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectodb;

import java.sql.*;
 
public class cotizacionDb implements dbMetodos {
 
    private String MYSQLDRIVE;
    private String SQLURLDB;
    private Connection conexion;
    private PreparedStatement sqlConsulta;
    private ResultSet registro;
    private String consulta;
 
    // constructor
    public cotizacionDb() {
        this.MYSQLDRIVE = "com.mysql.cj.jdbc.Driver";
        this.SQLURLDB = "jdbc:mysql://localhost:3306/sistemas?user=root&password=12345";
    }
 
    // implementar los metodos de la interface dbMetodos
    @Override
    public boolean abrir() {
        boolean exito = false;
        try {
            // abrir la base de datos
            this.conexion = DriverManager.getConnection(SQLURLDB);
            exito = true;
        } catch (SQLException e) {
            exito = false;
        }
        return exito;
    }
 
    @Override
    public boolean cerrar() {
        boolean exito = false;
        try {
            if (!conexion.isClosed()) {
                conexion.close();
                exito = true;
            }
        } catch (SQLException e) {
            exito = false;
        }
        return exito;
    }
 
    @Override
    public int insertar(Object obj) {
        cotizacion cot = (cotizacion) obj;
        int id = 0;
        try {
            this.abrir();
            this.consulta = "INSERT INTO Cotizacion(numCotizacion,descripcion,"
                    + "precio,porcentaje,plazos,fecha,status)"
                    + "value(?,?,?,?,?,?,?);";
 
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            // agregar valores a la consulta
            this.sqlConsulta.setString(1, cot.getNumCotizacion());
            this.sqlConsulta.setString(2, cot.getDescripcion());
            this.sqlConsulta.setFloat(3, cot.getPrecio());
            this.sqlConsulta.setFloat(4, cot.getPorcentaje());
            this.sqlConsulta.setInt(5, cot.getPlazos());
            this.sqlConsulta.setDate(6, cot.getFecha());
            // nota la fecha debe de ser del paquete java.sql.Date;
            this.sqlConsulta.setInt(7, cot.getStatus());
 
            id = this.sqlConsulta.executeUpdate();
            this.cerrar();
 
        } catch (SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
            id = -1;
        }
        return id;
    }
 
    @Override
    public int actualizar(Object obj) {
        cotizacion cot = (cotizacion) obj;
        int id = 0;
        try {
            this.abrir();
            this.consulta = "update Cotizacion set numCotizacion = ?, descripcion = ?, "
                    + "precio = ? , porcentaje = ? , plazos = ?," +
                    "fecha = ?, status =? where idCotizacion = ?";
 
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            // agregar valores a la consulta
            this.sqlConsulta.setString(1, cot.getNumCotizacion());
            this.sqlConsulta.setString(2, cot.getDescripcion());
            this.sqlConsulta.setFloat(3, cot.getPrecio());
            this.sqlConsulta.setFloat(4, cot.getPorcentaje());
            this.sqlConsulta.setInt(5, cot.getPlazos());
            this.sqlConsulta.setDate(6, cot.getFecha());
            // nota la fecha debe de ser del paquete java.sql.Date;
            this.sqlConsulta.setInt(7, cot.getStatus());
            this.sqlConsulta.setInt(8, cot.getIdCotizacion());
 
            id = this.sqlConsulta.executeUpdate();
            this.cerrar();
 
        } catch (SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
            id = -1;
        }
        System.err.println("I " + id);
        return id;
    }
 
    @Override
    public int habilitar(int id) {
        int idres = 0;
        try {
            this.abrir();
            this.consulta = "update Cotizacion set status = ? where idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, 0);
            this.sqlConsulta.setInt(2, id);
            idres = this.sqlConsulta.executeUpdate();
            this.cerrar();
 
        } catch (SQLException e) {
            System.err.println("Surgio un error " + e.getMessage());
            idres = -1;
        }
        return idres;
    }
 
    @Override
    public int deshabilitar(int id) {
        int idres = 0;
        try {
            this.abrir();
            this.consulta = "update Cotizacion set status = ? where idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, 1);
            this.sqlConsulta.setInt(2, id);
            idres = this.sqlConsulta.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgio un error " + e.getMessage());
            idres = -1;
        }
        return idres;
    }
 
    // ---- Los siguientes metodos NO vienen en el PDF, se completaron ----
 
    @Override
    public Object buscarId(int id) {
        cotizacion cot = null;
        try {
            this.abrir();
            this.consulta = "select * from Cotizacion where idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, id);
            this.registro = this.sqlConsulta.executeQuery();
            if (this.registro.next()) {
                cot = this.crearCotizacion(this.registro);
            }
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgio un error " + e.getMessage());
        }
        return cot;
    }
 
    @Override
    public ResultSet buscarActivos() {
        this.registro = null;
        try {
            this.abrir();
            this.consulta = "select * from Cotizacion where status = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, 0);
            this.registro = this.sqlConsulta.executeQuery();
            // no se cierra la conexion aqui porque el ResultSet se sigue usando
        } catch (SQLException e) {
            System.err.println("Surgio un error " + e.getMessage());
        }
        return this.registro;
    }
 
    @Override
    public ResultSet buscarNoActivos() {
        this.registro = null;
        try {
            this.abrir();
            this.consulta = "select * from Cotizacion where status = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, 1);
            this.registro = this.sqlConsulta.executeQuery();
            // no se cierra la conexion aqui porque el ResultSet se sigue usando
        } catch (SQLException e) {
            System.err.println("Surgio un error " + e.getMessage());
        }
        return this.registro;
    }
 
    @Override
    public int borrar(int id) {
        int idres = 0;
        try {
            this.abrir();
            this.consulta = "delete from Cotizacion where idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, id);
            idres = this.sqlConsulta.executeUpdate();
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgio un error " + e.getMessage());
            idres = -1;
        }
        return idres;
    }
 
    @Override
    public Object buscar(String num) {
        cotizacion cot = null;
        try {
            this.abrir();
            this.consulta = "select * from Cotizacion where numCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setString(1, num);
            this.registro = this.sqlConsulta.executeQuery();
            if (this.registro.next()) {
                cot = this.crearCotizacion(this.registro);
            }
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgio un error " + e.getMessage());
        }
        return cot;
    }
 
    // arma un objeto Cotizacion con el registro actual del ResultSet
    private cotizacion crearCotizacion(ResultSet rs) throws SQLException {
        cotizacion cot = new cotizacion();
        cot.setIdCotizacion(rs.getInt("idCotizacion"));
        cot.setNumCotizacion(rs.getString("numCotizacion"));
        cot.setDescripcion(rs.getString("descripcion"));
        cot.setPrecio(rs.getFloat("precio"));
        cot.setPorcentaje(rs.getFloat("porcentaje"));
        cot.setPlazos(rs.getInt("plazos"));
        cot.setFecha(rs.getDate("fecha"));
        cot.setStatus(rs.getInt("status"));
        return cot;
    }
}