package org.SOLID_Principles.ISP;

public class PhotoCopierMachine implements Printable, Scannable{
    @Override
    public void print(String document){
        System.out.println("Photocopier: Printing " + document);
    }

    @Override
    public void scan(String document){
        System.out.println("Photocopier: Scanning " + document);
    }
}
