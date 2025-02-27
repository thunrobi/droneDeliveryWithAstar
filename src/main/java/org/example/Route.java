package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Route extends Utils {

    public Node start;
    public Node goal;
    public ArrayList<Node> bestRoute;

    public Route(Node start, Node goal) {
        this.start = start;
        this.goal = goal;
        this.bestRoute = new ArrayList<>();
    }

    public ArrayList<Node> aStar() {
        Set<Node> openNodes = new HashSet<>();
        openNodes.add(start);
        start.g = 0;
        start.f = start.g + getDistance(start.getLatitude(), start.getLongitude(), goal.getLatitude(), goal.getLongitude());

        while (!openNodes.isEmpty()) {
            Node current = null;
            for (Node node : openNodes) {
                if (current == null || node.f < current.f) {
                    current = node;
                }
            }

            if (current.equals(goal)) {
                while (current != start) {
                    bestRoute.add(0, current);
                    current = current.previous;
                }
                bestRoute.add(0, start);
                return bestRoute;
            }
            openNodes.remove(current);

            for (Node neighbor : current.getNeighbors()) {
                double checkG = current.g + getDistance(current.getLatitude(), current.getLongitude(), neighbor.getLatitude(), neighbor.getLongitude());

                if (checkG < neighbor.g) {
                    neighbor.previous = current;
                    neighbor.g = checkG;
                    neighbor.f = neighbor.g + getDistance(neighbor.getLatitude(), neighbor.getLongitude(), goal.getLatitude(), goal.getLongitude());
                    if (!openNodes.contains(neighbor)) {
                        openNodes.add(neighbor);
                    }
                }
            }
        }
        return null;
    }


}
