package org.SOLID_Principles.ISP;

public class SimplePrinter implements Printable{
    @Override
    public void print(String document){
        System.out.println("Printing: " + document);
    }

}
