package com.crim.other.lab;

public class Main {
    public static void main(String[] args) {
        test1();
    }
    
    static void test1(){
        
        Model model = new Model();
        {
            Entity entity = new Entity();
            entity.setId(1L);
            model.getEntities().add(entity);
            Data data = new Data();
            data.setX(0);
            data.setY(0);
            entity.setData(data);
        }
        
        new Thread(() -> {
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException ignored) {
            
            }
            model.getEntities().get(0).getData().setX(1);
            System.out.println("FOO");
        }).start();
        
        while(true){
            if(model.getEntities().get(0).getData().getX()>0) break;
        }
        
        System.out.println("BAR");
    }
    
    static final Object lock = new Object();
    
    static void test2(){
        
        Model model = new Model();
        {
            Entity entity = new Entity();
            entity.setId(1L);
            model.getEntities().add(entity);
            Data data = new Data();
            data.setX(0);
            data.setY(0);
            entity.setData(data);
        }
        
        new Thread(() -> {
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException ignored) {
            
            }
            model.getEntities().get(0).getData().setX(1);
            synchronized (lock){};
            System.out.println("FOO");
            try {
                Thread.sleep(30000);
            }
            catch (InterruptedException ignored) {
            
            }
        }).start();
        
        while(true){
            synchronized (lock){};
            if(model.getEntities().get(0).getData().getX()>0) break;
        }
        
        System.out.println("BAR");
    }
}