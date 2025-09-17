package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Configs {
    boolean allow_rotation;
    int resolutionIndex;
    ArrayList<Pairss> resolutionPairs = new ArrayList<>();
    int gameDimensionIndex;
    ArrayList<Pairss> gameDimensionPairs;
    Map<String, Integer> speed ;




    void runHardCode(){
        allow_rotation =false;
        resolutionIndex=0;
        resolutionPairs.addAll(List.of(new Pairss(210,400),new Pairss(420,800),new Pairss(630,1200)));
        gameDimensionIndex=0;
        gameDimensionPairs.addAll(List.of(new Pairss(4,20),new Pairss(10,20),new Pairss(20,30),new Pairss(40,40)));
        Map<String, Integer> speed = Map.of("slow",6,"moderate",4,"fast",2);
    }
}
