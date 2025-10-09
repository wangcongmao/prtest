package demo;

public class NestClass implements Cloneable{

    private int nestField;

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
