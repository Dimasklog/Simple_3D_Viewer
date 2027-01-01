package com.cgvsu.math;

public class Vector2f {
    public float x, y;
    private static final float eps = 1e-7f;

    public Vector2f(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public boolean equals(Vector2f other) {
        return Math.abs(x - other.x) < eps && Math.abs(y - other.y) < eps;
    }

    public float length(){
        return (float) Math.sqrt(x * x + y * y);
    }

    public Vector2f add(Vector2f other){
        return new Vector2f(x + other.x, y + other.y);
    }

    public Vector2f subtract(Vector2f other){
        return new Vector2f(x - other.x, y - other.y);
    }

    public Vector2f multiply(float sc){
        return new Vector2f(x * sc, y * sc);
    }

    public Vector2f divide(float sc){
        if (sc == 0.0f){
            throw new ArithmeticException("Division by zero");
        }
        return new Vector2f(x / sc, y / sc);
    }

    public Vector2f normalize(){
        float len = length();
        if (len < eps){
            throw new ArithmeticException("Division by very small argument");
        }
        return divide(len);
    }

    public float dot(Vector2f other){
        return x * other.x + y * other.y;
    }

    public float cross(Vector2f other){
        return x * other.y - y * other.x;
    }
}
