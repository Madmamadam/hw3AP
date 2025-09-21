package model;

import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

import static model.MessyTetris_model.logger;

public class Configs {
    private ArrayList<Sshape> shapes = new ArrayList<>();
    private boolean allow_rotation;
    private int resolutionIndex;
    private ArrayList<Pairss> resolutionPairs = new ArrayList<>();
    private int gameDimensionIndex;
    private ArrayList<Pairss> gameDimensionPairs=new ArrayList<>();
    private Map<String, Integer> speed ;

    private Configs(){}

    private static Configs instance;
    public static Configs getInstance(){
        if(instance==null){
            logger.error("configs not initialized");
        }
        return instance;
    }

    public static void setInstance(Configs configs){
        instance = configs;
    }


//    public void runHardCode(){
//        allow_rotation =false;
//        resolutionIndex=0;
//        resolutionPairs.addAll(List.of(new Pairss(210,400),new Pairss(420,800),new Pairss(630,1200)));
//        gameDimensionIndex=0;
//        gameDimensionPairs.addAll(List.of(new Pairss(4,20),new Pairss(10,20),new Pairss(20,30),new Pairss(40,40)));
//        Map<String, Integer> speed = Map.of("slow",6,"moderate",4,"fast",2);
//
//
//        int[][] LShapeX = { {1, 0, 0, 0}, {0, 1, 2, 2}, {1, 1, 1, 0}, {0, 0, 1, 2} };
//        int[][] LShapeY = { {2, 2, 1, 0}, {1, 1, 1, 0}, {2, 1, 0, 0}, {1, 0, 0, 0} };
//        int[][] SShapeX = { {0, 1, 1, 2}, {1, 1, 0, 0}, {0, 1, 1, 2}, {1, 1, 0, 0} };
//        int[][] SShapeY = { {1, 1, 0, 0}, {2, 1, 1, 0}, {1, 1, 0, 0}, {2, 1, 1, 0} };
//        int[][] ZShapeX = { {2, 1, 1, 0}, {1, 1, 0, 0}, {2, 1, 1, 0}, {1, 1, 0, 0} };
//        int[][] ZShapeY = { {1, 1, 0, 0}, {0, 1, 1, 2}, {1, 1, 0, 0}, {0, 1, 1, 2} };
//        int[][] RevLShapeX = { {0, 1, 1, 1}, {2, 2, 1, 0}, {0, 0, 0, 1}, {2, 1, 0, 0} };
//        int[][] RevLShapeY = { {2, 2, 1, 0}, {1, 0, 0, 0}, {2, 1, 0, 0}, {1, 1, 1, 0} };
//        int[][] TShapeX = { {1, 2, 1, 0}, {0, 0, 0, 1}, {2, 1, 0, 1}, {1, 1, 1, 0} };
//        int[][] TShapeY = { {1, 0, 0, 0}, {2, 1, 0, 1}, {1, 1, 1, 0}, {2, 1, 0, 1} };
//        int[][] SquareShapeX = { {1, 0, 1, 0}, {1, 0, 1, 0}, {1, 0, 1, 0}, {1, 0, 1, 0} };
//        int[][] SquareShapeY = { {1, 1, 0, 0}, {1, 1, 0, 0}, {1, 1, 0, 0}, {1, 1, 0, 0} };
//        int[][] IShapeX = { {0, 0, 0, 0}, {0, 1, 2, 3}, {0, 0, 0, 0}, {0, 1, 2, 3} };
//        int[][] IShapeY = { {3, 2, 1, 0}, {0, 0, 0, 0}, {3, 2, 1, 0}, {0, 0, 0, 0} };
//
//        shapes.addLast(new Sshape("L",LShapeX,LShapeY));
//        shapes.addLast(new Sshape("S",SShapeX,SShapeY));
//        shapes.addLast(new Sshape("Z",ZShapeX,ZShapeY));
//        shapes.addLast(new Sshape("RL",RevLShapeX,RevLShapeY));
//        shapes.addLast(new Sshape("T",TShapeX,TShapeY));
//        shapes.addLast(new Sshape("SQ",SquareShapeX,SquareShapeY));
//        shapes.addLast(new Sshape("I",IShapeX,IShapeY));
//
//    }


    //getter and setter


    public static int getIndex(String targetValue) {
        if(targetValue=="resolutionIndex"){
            return instance.resolutionIndex;
        }
        else if(targetValue=="gameDimensionIndex"){
            return instance.gameDimensionIndex;
        }
        else {
            logger.error("target value is not valid");
            throw new IllegalArgumentException("target value is not valid");
        }

    }
//    public static Pairss getPairss(String targetValue) {
//
//    }

    public void setIndexes(String targetValue , int appliedIndex){
        if(targetValue == "resolutionIndex"){
            setSafeResolutionIndex(appliedIndex);
        }
        else if(targetValue == "gameDimensionIndex"){
            setSafeGameDimensionIndex(appliedIndex);
        }
        else {
            logger.error("targetValue is not set correctly (your key:-"+targetValue+"-)");
            throw new IllegalArgumentException("targetValue is not set correctly");
        }
    }




    public ArrayList<Sshape> getShapes() {
        return shapes;
    }

    public void setShapes(ArrayList<Sshape> shapes) {
        this.shapes = shapes;
    }

    public boolean isAllow_rotation() {
        return allow_rotation;
    }

    public void setAllow_rotation(boolean allow_rotation) {
        this.allow_rotation = allow_rotation;
    }

    public int getResolutionIndex() {
        return resolutionIndex;
    }

    public void setSafeResolutionIndex(int resolutionIndex) {
        if(resolutionIndex < 0){
            resolutionIndex = 0;
            logger.error("resolutionIndex out of bounds");
        }
        if(resolutionIndex >= resolutionPairs.size()){
            resolutionIndex = resolutionPairs.size()-1;
            logger.error("resolutionIndex out of bounds");
        }
        this.resolutionIndex = resolutionIndex;

    }

    public ArrayList<Pairss> getResolutionPairs() {
        return resolutionPairs;
    }

    public void setResolutionPairs(ArrayList<Pairss> resolutionPairs) {
        this.resolutionPairs = resolutionPairs;
    }

    public int getGameDimensionIndex() {
        return gameDimensionIndex;
    }

    public void setSafeGameDimensionIndex(int gameDimensionIndex) {
        if(gameDimensionIndex < 0){
            gameDimensionIndex = 0;
            logger.error("gameDimensionIndex out of bounds");
        }
        if(gameDimensionIndex >= gameDimensionPairs.size()){
            gameDimensionIndex = gameDimensionPairs.size()-1;
            logger.error("gameDimensionIndex out of bounds");
        }
        this.gameDimensionIndex = gameDimensionIndex;
    }

    public ArrayList<Pairss> getGameDimensionPairs() {
        return gameDimensionPairs;
    }

    public void setGameDimensionPairs(ArrayList<Pairss> gameDimensionPairs) {
        this.gameDimensionPairs = gameDimensionPairs;
    }

    public Map<String, Integer> getSpeed() {
        return speed;
    }

    public void setSpeed(Map<String, Integer> speed) {
        this.speed = speed;
    }

}
