package org.example;


import org.junit.jupiter.api.function.Executable;

public class ExecutableImpl implements Executable {

    @Override
    public void execute() throws Throwable {
        Calculator calculator = new Calculator();
        System.out.println("Se apeleaza metoda de execute din clasa ExecutableImpl");
        calculator.divide(5,0);
    }
}
