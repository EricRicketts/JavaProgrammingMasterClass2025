package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class EnumSetTest {

    private List<WeekDay> annsWorkDaysList;
    private EnumSet annsWorkDays, expected, allWorkDays;

    @BeforeEach
    public void setUp() {
        annsWorkDaysList = new ArrayList<>(List.of(
            WeekDay.MONDAY, WeekDay.TUESDAY, WeekDay.THURSDAY, WeekDay.FRIDAY
        ));
        annsWorkDays = EnumSet.copyOf(annsWorkDaysList);
        allWorkDays = EnumSet.of(
            WeekDay.SUNDAY, WeekDay.MONDAY, WeekDay.TUESDAY, WeekDay.WEDNESDAY,
            WeekDay.THURSDAY, WeekDay.FRIDAY, WeekDay.SATURDAY
        );
    }

    @Test
    public void testGetAnEnumSetName() {
        assertEquals("RegularEnumSet", annsWorkDays.getClass().getSimpleName());
    }

    @Test
    public void testGetEnumSetContentForAnn() {
        expected =
            EnumSet.of(WeekDay.MONDAY, WeekDay.TUESDAY, WeekDay.THURSDAY, WeekDay.FRIDAY);
        assertEquals(expected, annsWorkDays);
    }

    @Test
    public void testGetEnumSetForAllWeekdays() {
        expected =
            EnumSet.of(
                WeekDay.SUNDAY,
                WeekDay.MONDAY,
                WeekDay.TUESDAY,
                WeekDay.WEDNESDAY,
                WeekDay.THURSDAY,
                WeekDay.FRIDAY,
                WeekDay.SATURDAY
            );
        EnumSet allDaysSet = EnumSet.allOf(WeekDay.class);

        assertEquals(expected, allDaysSet);
    }

    @Test
    public void testGetComplementOfAnnsWorkDays() {
        expected = EnumSet.of(
            WeekDay.SUNDAY, WeekDay.WEDNESDAY, WeekDay.SATURDAY
        );
        EnumSet notWorkingDaysSet = EnumSet.complementOf(annsWorkDays);

        assertEquals(expected, notWorkingDaysSet);
    }

    @Test
    public void testGetComplementOfAnnsWorkDaysSecondWay() {
        expected = EnumSet.of(
            WeekDay.SUNDAY, WeekDay.WEDNESDAY, WeekDay.SATURDAY
        );
        allWorkDays.removeAll(annsWorkDays);

        assertEquals(expected, allWorkDays);
    }

    @Test
    public void TestGetWeekDaysMinusWeekends() {
        expected = EnumSet.of(
            WeekDay.MONDAY, WeekDay.TUESDAY, WeekDay.WEDNESDAY,
            WeekDay.THURSDAY, WeekDay.FRIDAY
        );
        Set<WeekDay> businessDays = EnumSet.range(WeekDay.MONDAY, WeekDay.FRIDAY);

        assertEquals(expected, businessDays);
    }

    @Test
    public void testEnumMap() {
        Map<WeekDay, String[]> employeeMap = new EnumMap<>(WeekDay.class);
        employeeMap.put(WeekDay.FRIDAY, new String[]{"Ann", "Mary", "Bob"});
        employeeMap.put(WeekDay.MONDAY, new String[]{"Mary", "Bob"});

        String[] fridayMap = employeeMap.get(WeekDay.FRIDAY);
        assertArrayEquals(new String[]{"Ann", "Mary", "Bob"}, fridayMap);

        String[] mondayMap = employeeMap.get(WeekDay.MONDAY);
        assertArrayEquals(new String[]{"Mary", "Bob"}, mondayMap);
    }
}
