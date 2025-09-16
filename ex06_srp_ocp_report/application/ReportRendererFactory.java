package application;

import domain.ReportRenderer;

public class ReportRendererFactory {
    
    public static ReportRenderer create (String format){
        switch(format.toUpperCase()){
            case "PDF":
                return new infrastructure.PdfReportRenderer();
            case "CSV":
                return new infrastructure.CsvReportRenderer();
            case "XLS":
                return new infrastructure.XlsReportRenderer();
            default:
                throw new IllegalArgumentException("Unsupported format: " + format);
        }
    }
}
