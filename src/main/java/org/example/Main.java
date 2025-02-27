package org.example;

import java.util.ArrayList;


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


		while(true) {

			ArrayList<Node> nodes = GraphData.createGraph();
			UI.printNodesAndLinks(nodes);
			UI.startDistanceMeasurement(nodes);

		}



	}

}

