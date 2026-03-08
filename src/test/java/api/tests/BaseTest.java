package api.tests;

import api.base.BaseRequest;
import io.qameta.allure.Allure;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import java.util.logging.Logger;

public class BaseTest {

    protected static final Logger logger = Logger.getLogger(BaseTest.class.getName());

    @BeforeSuite
    public void globalSetup() {
        logger.info(">>> Inicijalizacija Test Suite-a. Učitavanje konfiguracija...");
        // Ovde možeš dodati npr. proveru da li je API uopšte dostupan pre nego što kreneš
    }

    @BeforeMethod
    public void beforeTest(ITestResult result) {
        logger.info(">>> Running test: " + result.getMethod().getMethodName());
        // Ovde Allure automatski može da beleži početak
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            logger.severe("!!! TEST FAILED: " + result.getMethod().getMethodName());
            // Ovde možemo dodati logiku da se u Allure attach-uje screenshot ili dodatni log
            Allure.addAttachment("FAILED", "Test failed on a method: " + result.getName());
        }

        BaseRequest.clear();
        logger.info(">>> Specification cleared for thread: " + Thread.currentThread().getId());
    }

    @AfterSuite
    public void globalTearDown() {
        logger.info(">>> Svi testovi su završeni. Generisanje izveštaja...");
        // Ovde možeš dodati slanje obaveštenja na Slack/Email ako želiš
    }
}