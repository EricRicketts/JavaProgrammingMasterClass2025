package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public record CoursePurchase(String courseId, int studentId, BigDecimal price, int year, int dayOfYear) {
    public CoursePurchase {
        price = price.setScale(2, RoundingMode.HALF_UP);
    }

    public LocalDate purchaseDate() {
        return LocalDate.ofYearDay(year, dayOfYear);
    }
}
