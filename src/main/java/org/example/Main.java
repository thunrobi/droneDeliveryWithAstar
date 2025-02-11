package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;

import static org.example.UI.printNodesAndLinks;

/**
 * Projekt 1 - ruttsökning med A*
 *
 * Datastrukturer och algoritmer
 *
 * Programmeringsteam:
 *
 */
public class Main {
	public static void main(String[] args) {

		ArrayList<GraphData.Node> nodes = GraphData.createGraph();
		printNodesAndLinks(nodes);

       UI.startDistanceMeasurement(nodes);


	}

}

