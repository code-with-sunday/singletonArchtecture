package com.architecture.singleton;

public class DBSingleton {

    private static class LazyHolder{
        static final DBSingleton INSTANCE = new DBSingleton();
    }

    private DBSingleton(){}

    public static DBSingleton getInstance(){
        return LazyHolder.INSTANCE;
    }
}
