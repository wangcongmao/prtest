package demo;

public class MyClass implements Cloneable{

    private NestClass nestClass;

    @Override
    protected Object clone() throws CloneNotSupportedException {
        nestClass.clone();
        MyClass clone = (MyClass)super.clone();
        clone.nestClass = (NestClass) nestClass.clone();
        return super.clone();
    }
}
