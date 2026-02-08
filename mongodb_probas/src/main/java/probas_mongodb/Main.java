package probas_mongodb;

import org.bson.Document;

import com.mongodb.client.model.Filters;

public class Main {
    public static void main(String[] args) {

        try (MongoProvider mp = MongoProvider.getInstance()) {
            
            

        } catch (Exception e) {
            System.err.println("La conexión a la bd ha fallado");
        }
        

    }
} 