package ru.netology.web.test;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;
import ru.netology.web.data.DataHelper;
import ru.netology.web.page.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MoneyTransferTest {

    @Test
    void moneyTransferTest() {
        var info = DataHelper.getAuthInfo();
        var verificationCode = DataHelper.getVerificationCodeFor(info);
        var firstCardInfo = DataHelper.getFirstCardInfo();
        var secondCardInfo = DataHelper.getSecondCardInfo();

        var loginPage = Selenide.open("http://localhost:9999", LoginPage.class);
        var verificationPage = loginPage.validLogin(info);
        var dashboardPage = verificationPage.validVerification(verificationCode);

        int firstCardBalanceBefore = dashboardPage.getCardBalance(firstCardInfo);
        int secondCardBalanceBefore = dashboardPage.getCardBalance(secondCardInfo);

        int amount = 1000;
        var transferPage = dashboardPage.selectCard(secondCardInfo);
        dashboardPage = transferPage.makeTransfer(firstCardInfo, amount);

        int firstCardBalanceAfter = dashboardPage.getCardBalance(firstCardInfo);
        int secondCardBalanceAfter = dashboardPage.getCardBalance(secondCardInfo);

        assertEquals(firstCardBalanceBefore - amount, firstCardBalanceAfter);
        assertEquals(secondCardBalanceBefore + amount, secondCardBalanceAfter);
    }
}
