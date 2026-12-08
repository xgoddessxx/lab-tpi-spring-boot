package com.example.TPI;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ConversionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double celsius;
    private double fahrenheit;

    public ConversionRecord() {}

    public ConversionRecord(double celsius, double fahrenheit) {
        this.celsius = celsius;
        this.fahrenheit = fahrenheit;
    }

    public Long getId() { return id; }
    public double getCelsius() { return celsius; }
    public double getFahrenheit() { return fahrenheit; }
}
