package com.testingproject.Runner;

import org.testng.TestNG;

import java.util.ArrayList;
import java.util.List;

public class TestNGRunner {

    public static void main(String args[]){

        TestNG runner=new TestNG();
        List<String> list=new ArrayList<String>();

        list.add("C:\\Users\\poonam.prasad\\IdeaProjects\\SeleniumAdvancedFramework\\test-output\\testng-failed.xml");

        runner.setTestSuites(list);
        runner.run();
    }
}
