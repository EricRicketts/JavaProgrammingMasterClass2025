package org.example;

public class BaseClass {

    public final String recommendedMethod() {
        StringBuilder sb = new StringBuilder();
        sb.append("[BaseClass.recommendedMethod]: Best Way to Do it\n");
        sb.append(optionalMethod());
        sb.append(mandatoryMethod());

        return sb.toString();
    }

    protected String optionalMethod() {
        return "[BaseClass.optionalMethod]: Customize Optional Method\n";
    }

    private String mandatoryMethod() {
        return "[BaseClass.mandatoryMethod]: NON-NEGOTIABLE\n";
    }

    /*
        Note if I make the method below final -> public final static String recommendedStatic(), then
        ChildClass cannot override the method.
    */
    public static String recommendedStatic() {
        StringBuilder sb = new StringBuilder();
        sb.append("[BaseClass.recommendedStatic]: Best way to do it\n");
        sb.append(optionalStatic());
        sb.append(mandatoryStatic());

        return sb.toString();
    }

    protected static String optionalStatic() {
        StringBuilder sb = new StringBuilder();
        sb.append("[BaseClass.optionalStatic]: Optional\n");

        return sb.toString();
    }

    private static String mandatoryStatic() {
        StringBuilder sb = new StringBuilder();
        sb.append("[BaseClass.mandatoryStatic]: Mandatory\n");

        return sb.toString();
    }
}
