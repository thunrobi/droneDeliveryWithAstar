package org.example;

import java.util.ArrayList;
import java.util.Scanner;


public class UI {


    public static void printNodesAndLinks(ArrayList<Node> nodes) {


        Scanner scanner = new Scanner(System.in);

        System.out.println("Sortera noder A-Ö (1) eller Norr-Söder (2): ");

        String userInput = scanner.nextLine();


        if (userInput.equals("1")) {
            var sortedNodes = Utils.sortNodesByName(nodes);
            System.out.println(Utils.listNodesAndLinks(sortedNodes));
        }

        if (userInput.equals("2")) {
            var sortedNodes = Utils.sortNodesByLat(nodes);
            System.out.println(Utils.listNodesAndLinks(sortedNodes));
        }
    }

    public static void startDistanceMeasurement(ArrayList<Node> nodes) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ange startnod: ");
        String startKey = scanner.nextLine();
        Node startNode = Utils.getNodeByKey(nodes, startKey);

        while (startNode == null) {
            System.out.println("Fel: Startnod hittades inte. Försök igen.");
            System.out.print("Ange startnod: ");
            startKey = scanner.nextLine();
            startNode = Utils.getNodeByKey(nodes, startKey);
        }

        System.out.print("Ange slutnod: ");
        String endKey = scanner.nextLine();
        Node endNode = Utils.getNodeByKey(nodes, endKey);

        while (endNode == null) {
            System.out.println("Fel: Slutnod hittades inte. Försök igen.");
            System.out.print("Ange slutnod: ");
            endKey = scanner.nextLine();
            endNode = Utils.getNodeByKey(nodes, endKey);
        }

        double distance = startNode.calculateH(endNode);
        System.out.printf("Geografiskt avstånd: %.2f km\n", distance);


        System.out.println("Kortaste rutten: ");

        Route route = new Route(startNode, endNode);
        ArrayList<Node> bestRoute = route.aStar();
        double totalDistance = 0.0;


        for (Node node : bestRoute) {

            double distanceU = node.distanceToPrevious();
            totalDistance += distanceU;
            System.out.printf("Nod: (%s)  %.2f km\n",
                    node.getKey(),
                    distanceU
            );
        }
        System.out.printf("Totala längden på rutten: %.2f km\n",
                totalDistance
        );


        System.out.println("Ny sökning? (y/n)");
        if (scanner.nextLine().equals("n")) {
            System.out.println("Tack välkommen åter!");
            System.exit(0);
        }
    }


}



