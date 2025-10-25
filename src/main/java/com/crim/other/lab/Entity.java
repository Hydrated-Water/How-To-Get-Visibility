package com.crim.other.lab;

import java.util.Objects;


public class Entity {
    
    private long id;
    
    private Data data;
    
    public long getId() {
        return id;
    }
    
    public void setId(long id) {
        this.id = id;
    }
    
    public Data getData() {
        return data;
    }
    
    public void setData(Data data) {
        this.data = data;
    }
    
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Entity entity = (Entity) o;
        return id == entity.id && Objects.equals(data, entity.data);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id, data);
    }
}
