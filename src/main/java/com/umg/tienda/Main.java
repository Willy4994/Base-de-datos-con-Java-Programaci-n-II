package com.umg.tienda;

import com.umg.tienda.dao.EmpleadoDAO;
import com.umg.tienda.modelo.Empleado;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EmpleadoDAO empleadoDAO = new EmpleadoDAO();
        List<Empleado> empleados = empleadoDAO.listarEmpleados();

        System.out.println("=== EMPLEADOS REGISTRADOS ===");

        if (empleados.isEmpty()) {
            System.out.println("No se encontraron empleados.");
            return;
        }

        for (Empleado empleado : empleados) {
            System.out.println(empleado);
        }
    }
}
