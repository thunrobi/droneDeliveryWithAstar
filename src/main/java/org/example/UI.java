package org.example;

import java.util.ArrayList;
import java.util.Scanner;


public class UI {
        public static void printNodesAndLinks(ArrayList<GraphData.Node> nodes) {
            System.out.print(Utils.listNodesAndLinks(nodes));
        }
    public static void startDistanceMeasurement(ArrayList<GraphData.Node> nodes) {
        Scanner scanner = new Scanner(System.in);

        // Ta emot startnod
        System.out.print("Ange startnod: ");
        String startKey = scanner.nextLine();

        // Ta emot slutnod
        System.out.print("Ange slutnod: ");
        String endKey = scanner.nextLine();

        // Hämta noderna
        GraphData.Node startNode = Utils.getNodeByKey(nodes, startKey);
        GraphData.Node endNode = Utils.getNodeByKey(nodes, endKey);

        // Kontrollera om noderna finns
        if (startNode == null || endNode == null) {
            System.out.println("Fel: En eller båda noderna hittades inte.");
            return;
        }

        // Beräkna avståndet och skriv ut resultatet
        double distance = startNode.calculateH(endNode);
        System.out.printf("Geografiskt avstånd: %.2f km\n", distance);
    }




}
