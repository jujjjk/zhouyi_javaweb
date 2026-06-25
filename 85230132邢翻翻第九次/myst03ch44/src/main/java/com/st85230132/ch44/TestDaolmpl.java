package com.st85230132.ch44;

import org.springframework.stereotype.Repository;

@Repository("testDao")
public class TestDaolmpl implements TestDao {

    @Override
    public void save() {
        System.out.println(" save !");
    }

    @Override
    public void delete() {
    System.out.println(" delete !");
    }

    @Override
    public void update() {
        System.out.println(" update !");
    }
}
