package infrastructure;

import domain.ReportData;
import domain.ReportRenderer;

public class PdfReportRenderer implements ReportRenderer {

    public byte[] render(ReportData data){
        String fakePdf = "PDF Report: " + data.getTitle() + "\n" + String.join("\n", data.getLines());
        return fakePdf.getBytes();
    }
}
