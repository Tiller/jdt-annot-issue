package test;

public class Test extends Test2 {

    @Override
    public void close() {
        //Startable.super.close();
        super.close();
    }
}
