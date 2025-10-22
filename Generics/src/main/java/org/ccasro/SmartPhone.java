package org.ccasro;

public class SmartPhone implements Phone{
    private String model;

    public SmartPhone(String model){
        this.model = model;
    }

    @Override
    public void call(){
        System.out.println("Calling... with " + model);
    }

    public void makePhotos(){
        System.out.println("Taking photos with " + model);
    }

    @Override
    public String toString() {
        return "SmartPhone{" +
                "model='" + model + '\'' +
                '}';
    }
}
