package com.st85230132.testproxy03;

public class TestDaoImpl implements TestDao {

    @Override
    public void save() {
        System.out.println("save");
    }

    @Override
    public void delete() {
        System.out.println("delete");

    }

    @Override
    public void update() {
        System.out.println("update");

    }
}
