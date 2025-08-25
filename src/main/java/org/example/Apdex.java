package org.example;

// Thiago Garcia Tonato 99404

public class Apdex {

    public double calculcarApdex(double s, double to, double ta) {
        return (s + (to / 2)) / ta;
    }

}
