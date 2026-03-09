package org.example;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class TimeNoAnemico {
    LocalDate fecha;

    public TimeNoAnemico(){
        this.fecha = LocalDate.now();
    }

    public String getFechaLarga(){
        DateTimeFormatter formatoLargo = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(new Locale("es","ES"));
        return fecha.format(formatoLargo);
    }
    public String getFechaCorta(){
        DateTimeFormatter formatoCorto = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT);
        return fecha.format(formatoCorto);
    }

}
