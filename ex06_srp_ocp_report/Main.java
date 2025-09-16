import application.ReportService;
import domain.ReportData;

public class Main {
    public static void main(String[] args) {
        ReportService service = new ReportService();
        ReportData data = new ReportData("Sample Report");

        data.addLine("Line 1");
        data.addLine("Line 2");

        byte[] csvBytes = service.generate("CSV", data);
        System.out.println(new String(csvBytes));

        byte[] pdfBytes = service.generate("PDF", data);
        System.out.println(new String(pdfBytes));
        
        byte[] xlsBytes = service.generate("XLS", data);
        System.out.println(new String(xlsBytes));
    }
}
