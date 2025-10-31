package Lesson2_OpenClosePrinciple.Example2.BetterCode;

public class PdfReportGenerator implements ReportGenerator{
    @Override
    public String generateReport() {
        return "PDF report generated";
    }
}
