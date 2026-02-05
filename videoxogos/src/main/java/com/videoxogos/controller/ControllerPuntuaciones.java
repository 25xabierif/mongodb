package com.videoxogos.controller;

import org.bson.Document;

import com.videoxogos.model.Puntuaciones;

public class ControllerPuntuaciones {
    
    public boolean addPuntuaciones(Puntuaciones partida){

        boolean added = false;

        try (MongoProvider mp = MongoProvider.getInstance()) {
            
            Document doc = new Document();
            doc.append("xogador", partida.getXogador()).append("xogo", partida.getXogo()).append("puntuacion",partida.getPuntuacion()).append("duracion",partida.getDuracion()).append("nivel",partida.getNivel());

            mp.puntuaciones().insertOne(doc);

            added = true;

        } catch (Exception e) {
            System.err.println("No se ha podido conectar a la BD.");
        }

        return added;

    }

}
