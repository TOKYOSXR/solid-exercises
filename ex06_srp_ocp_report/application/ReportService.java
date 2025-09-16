package application;

import domain.ReportData;
import domain.ReportRenderer;

public class ReportService {
    public byte[] generate(String format, ReportData data){
        ReportRenderer renderer = ReportRendererFactory.create(format);
        return renderer.render(data);
    }
}
