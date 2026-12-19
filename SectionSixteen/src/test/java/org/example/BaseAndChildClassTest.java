package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BaseAndChildClassTest {

    private String expected = """
        [BaseClass.recommendedMethod]: Best Way to Do it
        [BaseClass.optionalMethod]: Customize Optional Method
        [BaseClass.mandatoryMethod]: NON-NEGOTIABLE
        """;
    BaseClass parent, childReferredToAsBase;
    ChildClass child;

    @BeforeEach
    public void setUp() {
        parent = new BaseClass();
        child = new ChildClass();
        childReferredToAsBase = new ChildClass();
    }

    @Nested
    @DisplayName("Test all three methods")
    class TestAllThreeMethods {

        @Test
        public void testRecommendedMethodOnParent() {
            assertEquals(expected, parent.recommendedMethod());
        }

        @Test
        public void testRecommendedMethodOnChild() {
            assertEquals(expected, child.recommendedMethod());
        }

        @Test
        public void testRecommendedMethodOnChildReferredToAsBase() {
            assertEquals(expected, childReferredToAsBase.recommendedMethod());
        }
    }
}
