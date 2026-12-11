package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record CoursePurchase(String courseId, int studentId, BigDecimal price) {
    public CoursePurchase {
        price = price.setScale(2, RoundingMode.HALF_UP);
    }
}
