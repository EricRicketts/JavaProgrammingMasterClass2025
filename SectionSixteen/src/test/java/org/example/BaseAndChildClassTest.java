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
        /*
            Let us explain how these three tests are behaving.  You have one instance who is a BaseClass instance
            which can call the static method on the base class, which is the "recommendedMethod".  Note the
            recommendedMethod, as part of its body calls the protected method optionalMethod and the private
            method, mandatoryMethod.  Since an instance of the BaseClass can call any static method on the BaseClass,
            this executes (of course it is not a good practice).

            In the second case, child, an instance of the ChildClass can call recommendedMethod because the
            ChildClass is a subclass of BaseClass, so it inherits all its methods.  Note the ChildClass overrides
            the recommendedMethod, so when an instance of ChildClass calls recommendedMethod the overridden method
            defined in the ChildClass gets called.  This is why the output is different from the BaseClass call to
            recommendedMethod.

            In the final situation, the instance "childReferredToAsBase" though declared as a BaseClass is actually
            an instance of the ChildClass, thus the output is the result of calling the overridden recommendedMethod
            in the ChildClass.
        */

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

        /* This is just for demonstration that parent and child can call a static method.
           This is not the best practice, the BaseClass needs to call the static method in a best practice.
           In the case of an instance of the ChildClass calling the recommendedStatic method, since this
           static class is overridden in the ChildClass this static method is called by the ChildClass instance.

           For static methods, the base type determines which static method is called.  So in the case of the
           childReferredToAsBase, though it is an instance of the ChildClass, it was declared as a BaseClass, thus
           when calling the recommendedStatic method it will call the BaseClass implementation of that method.
        */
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
    }

    @Nested
    @DisplayName("test best practices for calling a static method")
    class TestBestPracticesForCallingAStaticMethod {

        @Test
        public void testBaseClassCallsStaticMethod() {
            assertEquals(expectedStatic, BaseClass.recommendedStatic());
        }

        @Test
        public void testChildClassCallsStaticMethod() {
            assertEquals(expectedStaticChild, ChildClass.recommendedStatic());
        }
    }
}
