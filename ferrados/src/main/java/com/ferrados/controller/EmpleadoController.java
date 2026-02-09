package com.ferrados.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.model.Accumulators;
import com.mongodb.client.model.Aggregates;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;

public class EmpleadoController {
    
    /**
     * Método que empleamos para añadir un empleado a la BD
     * @param empleado
     * @return
     */
    public boolean addEmpleado(Document empleado){
        boolean added = false;
        try  {
            MongoProvider mp = MongoProvider.getInstance();
            mp.getCollection("empleados").insertOne(empleado);
            added = true;
        } catch (Exception e) {
            System.err.println("Error al insertar empleado: "+e.getMessage());
            e.printStackTrace();
        }
        return added;
    }

    /**
     * Método que empleamos para eliminar un empleado de la BD
     * @param emp_no
     * @return
     */
    public boolean removeEmpleado(int emp_no){
        boolean removed = false;
        try {
            Bson f = Filters.eq("Emp_no",emp_no);

            MongoProvider mp = MongoProvider.getInstance();
            mp.getCollection("empleados").deleteOne(f);
            removed = true;

        } catch (Exception e) {
            System.err.println("Error al eliminar empleado: "+e.getMessage());
            e.printStackTrace();
        }
        return removed;
    }

    /**
     * Método para actualizar el salario de un empleado dado sun emp_no
     * @param emp_no
     * @param salario
     * @return
     */
    public boolean updateSalario(int emp_no, int salario){
        boolean updated = false;

        try {
            MongoProvider mp = MongoProvider.getInstance();
            
            Bson f = Filters.eq("Emp_no", emp_no);

            UpdateResult result = mp.getCollection("empleados").
                updateOne(f, new Document("$set", new Document("salario", salario)));

            if(result.getModifiedCount() > 0){
                updated = true;
            }

        } catch (Exception e) {
            System.err.println("No se ha podido actualizar el salario: "+e.getMessage());
            e.printStackTrace();
        }

        return updated;
    }

    /**
     * Método que genera una lista con todos los empleados
     * @return
     */
    public List<Document> listarEmpleados(){
        List<Document> lista = new ArrayList<>();
        MongoProvider mp = MongoProvider.getInstance();
        mp.getCollection("empleados").find().forEach(lista::add);
        return lista;
    }

    //Ex1 Visualizar empleados depto 10
    public List<Document> listarDepto10(){
        List<Document> lista = new ArrayList<>();
        MongoProvider mp = MongoProvider.getInstance();

        Bson f = Filters.eq("dep", 10);

        mp.getCollection("empleados").find(f).forEach(lista::add);

        return lista;
    }

    //Ex2 Visualizar empleados depto 20
    public List<Document> listarDepto1020(){
        List<Document> lista = new ArrayList<>();

        MongoProvider mp = MongoProvider.getInstance();

        Bson f = Filters.or(
            Filters.eq("dep", 10),
            Filters.eq("dep",20)
        );

        mp.getCollection("empleados").find(f).forEach(lista::add);

        return lista;
    }

    //Ex3 Empleados con salario > 1300 y oficio Profesora
    public List<Document> listarSalarioOficio(){
        List<Document> lista = new ArrayList<>();

        MongoProvider mp = MongoProvider.getInstance();

        Bson f = Filters.and(
            Filters.gt("salario", 1300),
            Filters.eq("oficio","Analista")
        );

        mp.empleados().find(f).forEach(lista::add);

        return lista;
    }

    //Ex4 Subir el salario de los analistas en 100€. A todos los analistas
    public void subirSalarioAnalistas(){
        MongoProvider mp = MongoProvider.getInstance();

        Bson f = Filters.eq("oficio", "Analista");

        mp.empleados().updateMany(f,
            new Document("$inc", new Document("salario",100)));
    }

    //Ex5 Decrementa la comisión existente en 20
    public void bajarComision(){
        MongoProvider mp = MongoProvider.getInstance();

        Bson f = Filters.exists("comision",true);

        mp.empleados().updateMany(f, 
            new Document("$inc", new Document("comision",-20)));
    }

    //Ex6 obtener media salarial
    public double mediaSalarial(){

        MongoProvider mp = MongoProvider.getInstance();

        Document media = mp.empleados().aggregate(Arrays.asList(
            Aggregates.group(null, Accumulators.avg("mediaSalario","$salario"))
        )).first();

        return media.getDouble("mediaSalario");

    }
}
