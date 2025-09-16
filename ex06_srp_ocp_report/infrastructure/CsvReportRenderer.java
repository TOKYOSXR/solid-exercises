package infrastructure;

import domain.ReportData;
import domain.ReportRenderer;

public class CsvReportRenderer implements ReportRenderer {
    
    public byte[] render(ReportData data){
        String csv = String.join("\n", data.getLines());
        return csv.getBytes();
    }
}
