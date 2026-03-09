package org.example;

import java.time.LocalDate;
public class TimeAnemico {
    LocalDate fecha;

    public  TimeAnemico(){
        this.fecha = LocalDate.now();
    }

    public LocalDate getFecha(){
        return fecha;
    }
}
