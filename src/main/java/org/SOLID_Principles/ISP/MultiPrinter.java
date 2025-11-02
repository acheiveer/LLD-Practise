package org.SOLID_Principles.ISP;

public class MultiPrinter implements Printable, Scannable, Faxable{
    @Override
    public void print(String document) {
        System.out.println("MFP Printing: " + document);
    }

    @Override
    public void scan(String document) {
        System.out.println("MFP Scanning: " + document);
    }

    @Override
    public void fax(String document) {
        System.out.println("MFP Faxing: " + document);
    }
}
