package org.sistema.graduados.graduados_backend.utils;

import java.time.LocalDate;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class RandomGeneratorHelper {
    public LocalDate generateRandomLocalDateBetweenStringDates(String from, String to) {
        String[] fromDateParts = from.split("-");
        String[] toDateParts = to.split("-");

        return LocalDate.ofEpochDay(ThreadLocalRandom.current().nextLong(
            LocalDate.of(Integer.parseInt(fromDateParts[0]), Integer.parseInt(fromDateParts[1]), Integer.parseInt(fromDateParts[2])).toEpochDay(),
            LocalDate.of(Integer.parseInt(toDateParts[0]), Integer.parseInt(toDateParts[1]), Integer.parseInt(toDateParts[2])).toEpochDay()
        ));
    }

    public LocalDate generateRandomLocalDateBetweenLocalDates(LocalDate from, LocalDate to) {
        return LocalDate.ofEpochDay(ThreadLocalRandom.current().nextLong(from.toEpochDay(), to.toEpochDay()));
    }

    public String[] getRandomStringsFromArray(String[] array, int quantity) {
        Random generator = new Random();
        var result = new String[quantity];
        for (int i = 0; i < quantity; i++) {
            result[i] = array[generator.nextInt(0, array.length)];
        }
        return result;
    }
}
