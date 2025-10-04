package com.example.tp;

import java.io.Serializable;

public class Record implements Serializable {
    private static final long serialVersionUID = 1L; // version pour la sérialisation

    private int id;
    private String name;
    private double score;

    public Record(int id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getScore() { return score; }

    @Override
    public String toString() {
        return "Record{id=" + id + ", name=" + name + ", score=" + score + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Record)) return false;
        Record r = (Record) o;
        return id == r.id && Double.compare(r.score, score) == 0 && name.equals(r.name);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, name, score);
    }
}



