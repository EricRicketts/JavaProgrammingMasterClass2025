package org.example;

public class ChildClass extends BaseClass {

    @Override
    protected String optionalMethod() {
        StringBuilder sb = new StringBuilder();
        sb.append("[Child.optionalMethod]: EXTRA Stuff here\n");
        sb.append(super.optionalMethod());

        return sb.toString();
    }

    public static String recommendedStatic() {
        StringBuilder sb = new StringBuilder();
        sb.append("[Child.recommendedStatic]: Best way to do it\n");
        sb.append(optionalStatic());

        return sb.toString();
    }
}