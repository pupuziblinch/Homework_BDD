package ru.netology.web.page;

import com.codeborne.selenide.SelenideElement;
import ru.netology.web.data.DataHelper;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class VerificationPage {

    private final SelenideElement verificationField = $("[data-test-id=code] input");
    private final SelenideElement verificationButton = $("[data-test-id=action-verify]");

    public VerificationPage() {
        verificationField.shouldBe(visible);
    }

    public DashboardPage validVerification(DataHelper.VerificationCode verificationCode) {
        verificationField.setValue(verificationCode.getCode());
        verificationButton.click();
        return new DashboardPage();
    }
}
