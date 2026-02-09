package com.ferrados;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;

import com.ferrados.controller.EmpleadoController;
import com.ferrados.controller.MongoProvider;
import com.mongodb.client.MongoCollection;

public class Main {
    public static void main(String[] args) {

        EmpleadoController ec = new EmpleadoController();

        /* Document empleado1 = new Document("Emp_no",1).append("nombre", "Juan").
            append("dep",10).
            append("salario", 1000).
            append("fechaalta", "10/10/1999");

        Document empleado2 = new Document("Emp_no",2).append("nombre", "Alicia").
            append("dep",10).
            append("salario", 1400).
            append("fechaalta", "07/08/2000").
            append("oficio", "Profesora");

        Document empleado3 = new Document("Emp_no",3).append("nombre", "María Jesús").
            append("dep",20).
            append("salario", 1500).
            append("fechaalta", "05/01/2005").
            append("oficio", "Analista").
            append("comision", 200);
        
        Document empleado4 = new Document("Emp_no",4).append("nombre", "Alberto").
            append("dep",20).
            append("salario", 1100).
            append("fechaalta", "15/11/2001");
        
        Document empleado5 = new Document("Emp_no",5).append("nombre", "Fernando").
            append("dep",30).
            append("salario", 1400).
            append("fechaalta", "20/11/1999").
            append("oficio", "Analista").
            append("comision", 200); */

        /* ec.addEmpleado(empleado1);
        ec.addEmpleado(empleado2);
        ec.addEmpleado(empleado3);
        ec.addEmpleado(empleado4);
        ec.addEmpleado(empleado5); */

        /* List<Document> listaEmp = ec.listarSalarioOficio();
        for (Document empleado : listaEmp) {
            System.out.println(empleado.toString()+"\n");
        } */
        System.out.println(ec.mediaSalarial());

    }
}