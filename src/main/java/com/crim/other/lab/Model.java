package com.crim.other.lab;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;


public class Model {
    
    private final List<Entity> entities = new ArrayList<>();
    // private final List<Entity> entities = new CopyOnWriteArrayList<>();
    // private final List<Entity> entities = Collections.synchronizedList(new ArrayList<>());
    
    public List<Entity> getEntities() {
        return entities;
    }
}
