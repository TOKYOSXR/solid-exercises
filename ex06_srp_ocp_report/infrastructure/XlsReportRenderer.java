package infrastructure;

import domain.ReportData;
import domain.ReportRenderer;

public class XlsReportRenderer implements ReportRenderer {
    
    public byte[] render(ReportData data){
        String fakeXls = "XLS Report: " + data.getTitle() + "\n" + String.join("\n", data.getLines());
        return fakeXls.getBytes();
    }
}
