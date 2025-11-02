package org.SOLID_Principles.ISP;

public class FaxMachine implements Faxable {
    @Override
    public void fax(String document) {
        System.out.println("Fax Machine: Sending fax " + document);
    }
}
