package model;

public class Pairss {
    public int first;
    public int second;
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
