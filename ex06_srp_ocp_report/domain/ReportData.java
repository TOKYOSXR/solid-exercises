package domain;

import java.util.ArrayList;
import java.util.List;

public class ReportData {
    private String title;
    private List<String> lines = new ArrayList<>();
    
    public ReportData(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getLines() {
        return lines;
    }
    public void addLine(String line) {
        lines.add(line);
    }
}
