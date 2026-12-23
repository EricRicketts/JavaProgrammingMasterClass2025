package org.example;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BaseAndChildClassTest {

    private String expectedBase = """
        [BaseClass.recommendedMethod]: Best Way to Do it
        [BaseClass.optionalMethod]: Customize Optional Method
        [BaseClass.mandatoryMethod]: NON-NEGOTIABLE
        """;

    private String expectedChild = """
        [BaseClass.recommendedMethod]: Best Way to Do it
        [Child.optionalMethod]: EXTRA Stuff here
        [BaseClass.optionalMethod]: Customize Optional Method
        [BaseClass.mandatoryMethod]: NON-NEGOTIABLE
        """;

    private String expectedStatic = """
        [BaseClass.recommendedStatic]: Best way to do it
        [BaseClass.optionalStatic]: Optional
        [BaseClass.mandatoryStatic]: Mandatory
        """;

    private String expectedStaticChild = """
        [Child.recommendedStatic]: Best way to do it
        [BaseClass.optionalStatic]: Optional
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
    @DisplayName("Test all three instance methods")
    class TestAllThreeInstanceMethods {

        @Test
        public void testRecommendedMethodOnParent() {
            assertEquals(expectedBase, parent.recommendedMethod());
        }

        @Test
        public void testRecommendedMethodOnChild() {
            assertEquals(expectedChild, child.recommendedMethod());
        }

        @Test
        public void testRecommendedMethodOnChildReferredToAsBase() {
            assertEquals(expectedChild, childReferredToAsBase.recommendedMethod());
        }
    }

    @Nested
    @DisplayName("tst all three static methods")
    class TestAllThreeStaticMethods {

        // This is just for demonstration that parent and child can call a static method.
        // This is not the best practice, the BaseClass needs to call the static method.
        @Test
        public void testRecommendedStaticMethodOnParent() {
            assertEquals(expectedStatic, parent.recommendedStatic());
        }

        @Test
        public void testRecommendedStaticMethodOnChild() {
            assertEquals(expectedStaticChild, child.recommendedStatic());
        }

        @Test
        public void testRecommendedStaticMethodOnkReferredChild() {
            assertEquals(expectedStatic, childReferredToAsBase.recommendedStatic());
        }

        @Test
        public void testRecommendedStaticMethodOnBaseClass() {
            assertEquals(expectedStatic, BaseClass.recommendedStatic());
        }
    }
}
