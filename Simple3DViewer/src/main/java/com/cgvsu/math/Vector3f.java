package com.cgvsu.math;

// Это заготовка для собственной библиотеки для работы с линейной алгеброй
public class Vector3f {
    private static final float eps = 1e-7f;
    public Vector3f(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public boolean equals(Vector3f other) {
        // todo: желательно, чтобы это была глобальная константа
        return Math.abs(x - other.x) < eps && Math.abs(y - other.y) < eps && Math.abs(z - other.z) < eps;
    }

    public float length(){
        return (float) Math.sqrt(x * x + y * y + z * z);
    }

    public Vector3f add(Vector3f other){
        return new Vector3f(x + other.x, y + other.y, z + other.z);
    }

    public Vector3f subtract(Vector3f other){
        return new Vector3f(x - other.x, y - other.y, z - other.z);
    }

    public Vector3f multiply(float sc){
        return new Vector3f(x * sc, y * sc, z * sc);
    }

    public Vector3f divide(float sc){
        if (sc == 0.0f){
            throw new ArithmeticException("Division by zero");
        }
        return new Vector3f(x / sc, y / sc, z / sc);
    }
    public float x, y, z;
}
