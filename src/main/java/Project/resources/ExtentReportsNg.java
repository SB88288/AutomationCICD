package Project.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsNg {

    public static ExtentReports getReportData(){
        String path=System.getProperty("D.dir")+"//reports//report.html";
        ExtentSparkReporter ex=new ExtentSparkReporter(path);
        ex.config().setReportName("Automation Report");
        ex.config().setDocumentTitle("Testing Result");
        ExtentReports extent=new ExtentReports();
        extent.attachReporter(ex);
        extent.setSystemInfo("Tester","Sayan");
        extent.createTest(path);
        return extent;
    }
}
