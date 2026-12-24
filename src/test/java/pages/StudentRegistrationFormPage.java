package pages;

import com.codeborne.selenide.SelenideElement;
import pages.elements.Calendar;
import pages.enams.Gender;

import java.lang.foreign.StructLayout;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class StudentRegistrationFormPage extends BasePage {
    private String endpoint = "/automation-practice-form ";

    private static final SelenideElement
            firstName = $("#firstName"),
            lastName = $("#lastName"),
            email = $("#userEmail"),
            gender = $("#genterWrapper"),
            calendar = $("#dateOfBirthInput");

    public StudentRegistrationFormPage open() {
        openPage(endpoint);
        return this;
    }

    public StudentRegistrationFormPage setFirstName(String value) {
        firstName.setValue(value);
        return this;
    }

    public StudentRegistrationFormPage setLastName(String value) {
        lastName.setValue(value);
        return this;
    }

    public StudentRegistrationFormPage setEmail(String value) {
        email.setValue(value);
        return this;
    }

    public StudentRegistrationFormPage setGender(Gender genders) {
        gender.$(byText(genders.genderName)).click();
        return this;
    }

    public StudentRegistrationFormPage setPhone(String value) {
        email.setValue(value);
        return this;
    }

    public StudentRegistrationFormPage setBirthDay(String month, String year, String day) {
        calendar.click();
        Calendar.selectDate(month, year,day);
        return this;
    }

}
