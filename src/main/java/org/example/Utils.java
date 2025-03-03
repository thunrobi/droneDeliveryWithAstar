package org.example;
import java.util.*;

public class Utils {
    /**
     * Metod för att beräkna distansen mellan två geografiska koordinater
     */
    public static double getDistance(double lat1, double lon1, double lat2, double lon2) {

        // Konvertera grader till radians
        lat1 = lat1 * Math.PI / 180.0;
        lon1 = lon1 * Math.PI / 180.0;
        lat2 = lat2 * Math.PI / 180.0;
        lon2 = lon2 * Math.PI / 180.0;

        // Räkna ut distansen med haversinformeln
        double dlon = lon2 - lon1;
        double dlat = lat2 - lat1;
        double a = Math.pow(Math.sin(dlat / 2), 2)
                + Math.cos(lat1)
                * Math.cos(lat2)
                * Math.pow(Math.sin(dlon / 2), 2);
        double c = 2 * Math.asin(Math.sqrt(a));

        // Jordens radie i km
        double r = 6371;
        // returnera resultatet i km
        return (c * r);

    }

    public static String listNodesAndLinks(ArrayList<Node> nodes) {
        String ret = "";
        for (Node node : nodes) {
            ret += "[" + node.getKey() + "] " + node.getName().trim() + " ";
            String neighbors = "";
            for (Node neighbor : node.getNeighbors()) {
                neighbors += "[" + neighbor.getKey() + "] ";
            }
            ret += neighbors + "\n";
        }
        return ret;
    }

    public static Node getNodeByKey(ArrayList<Node> nodes, String key) {
        for (Node node : nodes) {
            if (node.getKey().equalsIgnoreCase(key)) {
                return node;
            }
        }
        return null;
    }


// Insertionsort från lektionen.

    public static ArrayList<Node> sortNodesByName(ArrayList<Node> nodes) {
        ArrayList<Node> sortedList = new ArrayList<>(nodes);
        for (int i = 1; i < sortedList.size(); i++) {
            Node current = sortedList.get(i);
            int j = i - 1;
            while (j >= 0 && sortedList.get(j).getKey().compareTo(current.getKey()) > 0) {
                sortedList.set(j + 1, sortedList.get(j));
                j--;
            }
            sortedList.set(j + 1, current);
        }
        return sortedList;
    }

// Insertionsort från lektionen.

    public static ArrayList<Node> sortNodesByLat(ArrayList<Node> nodes) {
        ArrayList<Node> sortedList = new ArrayList<>(nodes);
        for (int i = 1; i < sortedList.size(); i++) {
            Node current = sortedList.get(i);
            int j = i - 1;
            while (j >= 0 && sortedList.get(j).getLatitude() < current.getLatitude()) {
                sortedList.set(j + 1, sortedList.get(j));
                j--;
            }
            sortedList.set(j + 1, current);
        }
        return sortedList;
    }

}
