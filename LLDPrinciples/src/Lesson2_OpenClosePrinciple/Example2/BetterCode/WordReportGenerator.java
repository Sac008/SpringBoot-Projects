package Lesson2_OpenClosePrinciple.Example2.BetterCode;

public class WordReportGenerator implements ReportGenerator{
    @Override
    public String generateReport() {
        return "Word Report Generated";
    }
}
