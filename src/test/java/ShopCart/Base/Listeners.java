package ShopCart.Base;

import Project.resources.ExtentReportsNg;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners extends BaseTest implements ITestListener {
    ExtentTest test;
    ExtentReports extent=ExtentReportsNg.getReportData();
    ThreadLocal<ExtentTest> extent1=new ThreadLocal<>();//this use to remove the concurrency during the parella test .
//    during this test the error massage will overriden every time this the concurrenct problem.
    public void onTestStart(ITestResult result){
//    ITestResult is a interface
test=extent.createTest(result.getMethod().getMethodName());
extent1.set(test);//it is  set a unique key for all every testcases.

}
public void onTestSuccess(ITestResult result){
    extent1.get().log(Status.PASS,"Test Passed");
    }
    public void onTestFailure(ITestResult result){
//    test.log(Status.FAIL,"Test Failed");
//        this is the direct implementation
        extent1.get().fail(result.getThrowable());
        //        If testcase is failed the take a screenshort
//        how to take Screenshort process is define



//        here we first typecasting the result whose return type is String to convert WebDriver Type
//        the got the Testclass and grap the Realclass where testcase is failed and grap the driver and grap the error instance.
        try {
            driver= (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }


        String filepath=null;
        try {
            filepath=getScreenShort(result.getMethod().getMethodName(),driver);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        extent1.get().addScreenCaptureFromPath(filepath,result.getMethod().getMethodName());
    }

    public void onTestSkipped(ITestResult result){
    test.skip(result.getThrowable());

    }
    public void onTestFailedButWithinSuccessPercentage(ITestResult result){

    }
    public void onStart(ITestContext context){

    }
    public void onFinish(ITestContext context){
    extent.flush();
    }

}


//what is thread local why it is used
//what is file and fileutils and uses
//why we use flush();
//functionality of printStackTrace
//what is getField() ;
