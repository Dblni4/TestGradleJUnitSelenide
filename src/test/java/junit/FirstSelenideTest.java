package junit;


import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class FirstSelenideTest {

    @Test
    public void gitAppSelenideTest() {

        open("https://github.com/");
        $(".content__-QV4lC").click();
        $(".prc-components-Input-IwWrt").setValue("Selenide").pressEnter();
        $$x("//div/a/span[@data-component='Text']").first().click();
        $("[data-testid='repo-name-link']").shouldHave(text("selenide"));
    }
}
