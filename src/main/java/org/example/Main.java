package org.example;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //anememico
        TimeAnemico tiempoA=new TimeAnemico();

        DateTimeFormatter formatoLargo = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(new Locale("es","ES"));
        DateTimeFormatter formatoCorto = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT);

        System.out.println(tiempoA.getFecha().format(formatoLargo));
        System.out.println(tiempoA.getFecha().format(formatoCorto));

        //no anemico
        TimeNoAnemico TiempoNoA=new TimeNoAnemico();
        System.out.println(TiempoNoA.getFechaLarga());
        System.out.println(TiempoNoA.getFechaCorta());

    }
}