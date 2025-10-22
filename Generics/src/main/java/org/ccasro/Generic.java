package org.ccasro;

public class Generic {
    public <T extends Phone> void phoneMethod(T arg){
        arg.call();
        //arg.makePhotos(); Cannot be called, only Object and interface methods
    }

    public <T extends SmartPhone> void smartphoneMethod(T arg){
        arg.call();
        arg.makePhotos();
    }
}
