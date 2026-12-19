package org.example;

public class BaseClass {

    public String recommendedMethod() {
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
}
