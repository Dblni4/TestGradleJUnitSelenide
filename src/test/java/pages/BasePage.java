package pages;

import static com.codeborne.selenide.Selenide.open;

public class BasePage {

    public BasePage openPage(String endpoint) {
        open(endpoint);
        return this;


    }
}
