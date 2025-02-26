package org.example;

import java.util.ArrayList;

public class Node {
    String name;
    String key;
    double latitude;
    double longtitude;
    double f;
    double g;
    ArrayList<Node> neighbors;
    public Node previous;

    public Node(String name, Double latitude, Double longtitude) {
        this.name = name;
        this.latitude = latitude;
        this.longtitude = longtitude;
        this.f = 0.0;
        this.g = Double.POSITIVE_INFINITY;
        this.neighbors = new ArrayList<>();
        this.previous=null;
    }



    public double calculateH(Node endNode){
        return Utils.getDistance(this.getLatitude(),this.getLongtitude(),endNode.getLatitude(),endNode.getLongtitude());
    }

    public void addNeighbor(Node neighbor) {
        this.neighbors.add(neighbor);

    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getName() {
        return name;
    }


    public double getLatitude() {
        return latitude;
    }


    public double getLongtitude() {
        return longtitude;
    }

    public ArrayList<Node> getNeighbors() {
        return neighbors;
    }

    public void setNeighbors(ArrayList<Node> neighbors) {
        this.neighbors = neighbors;
    }

    @Override
    public String toString() {
        return name;
    }

}