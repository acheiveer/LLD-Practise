package org.SOLID_Principles.ISP;

public class Main {
    public static void main(String[] args) {
        String document = "Important Document.pdf";

        // Each device implements only what it can do
        SimplePrinter simplePrinter = new SimplePrinter();
        simplePrinter.print(document);

         PhotoCopierMachine photoCopierMachine = new PhotoCopierMachine();
        photoCopierMachine.print(document);
        photoCopierMachine.scan(document);

        MultiPrinter mfp = new MultiPrinter();
        mfp.print(document);
        mfp.scan(document);
        mfp.fax(document);

        FaxMachine faxMachine = new FaxMachine();
        faxMachine.fax(document);

        // Type-safe method calls
        System.out.println("\n=== Using segregated interfaces ===");
        processPrintJob(simplePrinter, document);
        processPrintJob(mfp, document);

        processScanJob(photoCopierMachine, document);
        processScanJob(mfp, document);
    }

    public static void processPrintJob(Printable printable, String doc){
        printable.print(doc);
    }
    public static void processScanJob(Scannable scanner, String doc) {
        scanner.scan(doc);
    }

    public static void processFaxJob(Faxable fax, String doc) {
        fax.fax(doc);
    }

}
