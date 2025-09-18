package model;

public class Pairss {
    private int first;
    private int second;
    private String name;

    public Pairss(){}

    public Pairss(int first, int second) {
        this.first = first;
        this.second = second;
        this.name = first+"X"+second;
    }
    public int getFirst() {return first;}
    public int getSecond() {return second;}
    public String getName() {return name;}
}
