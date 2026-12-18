package ru.netology.web.page;

import com.codeborne.selenide.SelenideElement;
import ru.netology.web.data.DataHelper;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class TransferPage {

    private final SelenideElement amountField = $("[data-test-id=amount] input");
    private final SelenideElement fromField = $("[data-test-id=from] input");
    private final SelenideElement transferButton = $("[data-test-id=action-transfer]");
    private final SelenideElement cancelButton = $("[data-test-id=action-cancel]");
    private final SelenideElement errorMessage = $("[data-test-id=error-notification]");

    public TransferPage() {
        amountField.shouldBe(visible);
    }

    public DashboardPage makeTransfer(DataHelper.CardInfo from, int amount) {
        amountField.setValue(String.valueOf(amount));
        fromField.setValue(from.getCardNumber());
        transferButton.click();
        return new DashboardPage();
    }

    public DashboardPage cancel() {
        cancelButton.click();
        return new DashboardPage();
    }

    public void checkErrorMessage(String text) {
        errorMessage.shouldBe(visible).should(com.codeborne.selenide.Condition.text(text));
    }
}
