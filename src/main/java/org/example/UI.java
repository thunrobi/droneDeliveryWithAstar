package org.example;

import java.util.ArrayList;
import java.util.Scanner;


public class UI {
        public static void printNodesAndLinks(ArrayList<Node> nodes) {
            System.out.print(Utils.listNodesAndLinks(nodes));
        }
    public static void startDistanceMeasurement(ArrayList<Node> nodes) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Ange startnod: ");
        String startKey = scanner.nextLine();


        System.out.print("Ange slutnod: ");
        String endKey = scanner.nextLine();


        Node startNode = Utils.getNodeByKey(nodes, startKey);
        Node endNode = Utils.getNodeByKey(nodes, endKey);


        if (startNode == null || endNode == null) {
            System.out.println("Fel: En eller båda noderna hittades inte.");
            return;
        }

        double distance = startNode.calculateH(endNode);
        System.out.printf("Geografiskt avstånd: %.2f km\n", distance);
    }




}
