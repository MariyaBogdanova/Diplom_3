package ui;

import io.qameta.allure.Allure;
import org.junit.Before;
import org.junit.Rule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import ui.driver.DriverFactory;

import java.io.ByteArrayInputStream;

public class BaseUiTest {

    protected WebDriver driver;

    /**
     * JUnit4 оборачивает @Rule СНАРУЖИ вокруг @Before/@Test/@After — то есть если
     * закрывать драйвер в обычном @After, к моменту failed() сессии уже не будет.
     * Поэтому driver.quit() тоже перенесён сюда, в finished(), которая всегда
     * срабатывает последней (после failed()/succeeded()).
     */
    @Rule
    public final TestWatcher driverLifecycle = new TestWatcher() {
        @Override
        protected void failed(Throwable e, Description description) {
            if (driver instanceof TakesScreenshot) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment(description.getMethodName(), new ByteArrayInputStream(screenshot));
            }
        }

        @Override
        protected void finished(Description description) {
            if (driver != null) {
                driver.quit();
            }
        }
    };

    @Before
    public void setUpDriver() {
        driver = DriverFactory.createDriver();
        driver.manage().window().maximize();
    }

}
