package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import pages.StudentRegistrationFormPage;

public class BaseTest {

    StudentRegistrationFormPage registrationPage = new StudentRegistrationFormPage();

    @BeforeAll
    public static void setUp(){
        Configuration.browserSize = "1980x1080";
        Configuration.baseUrl = "https://demoqa.com";
    }

}
