package tests;

import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pageobject.MainPage;
import pageobject.OrderPage;
import org.junit.jupiter.params.ParameterizedTest;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static pageobject.MainPage.MAIN_PAGE_QA_SCOOTER_URL;

public class ScooterOrderTest extends BaseTest {

    @ParameterizedTest
    @MethodSource("provideTestData")
    public void scooterOrderTest(String name, String surname, String address, String station, String phone, String deliveryDate, String period, String colour, String comment) {
        driver.get(MAIN_PAGE_QA_SCOOTER_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.cookieButtonCloseClick();
        mainPage.buttonOrderHeaderClick();
        OrderPage orderPage = new OrderPage(driver);
        orderPage.setName(name);
        orderPage.setSurname(surname);
        orderPage.setAdress(address);
        orderPage.setStation(station);
        orderPage.setPhone(phone);
        orderPage.nextButtonClick();
        System.out.println("delyveryDate = " + deliveryDate);
        orderPage.selectDeliveryDate(deliveryDate);
        orderPage.setComment(comment);
        orderPage.selectPeriodRent(period);
        orderPage.selectColor(colour);
        orderPage.orderMiddleButtonClick();
        orderPage.yesButtonClick();
        boolean isSavedOrder = orderPage.getIsSavedOrder();
        assertTrue(isSavedOrder);
        }

        static @NotNull Stream<Arguments> provideTestData(){
        return Stream.of(
                Arguments.of("Дина","Потанай", "ул. Тверская, 2", "Пушкинская", "+70000000000", "23.01.2026", "5", "grey", "позвонить за час"),
                Arguments.of("Леонардо","Дикаприо", "ул. Щипок, дом 7", "Воробьевы горы", "+79999999999", "30.01.2026", "1", "black", "не звонить")
        );
    }

        @Test
        public void orderMiddleButtonTest(){
            MainPage mainPage = new MainPage(driver);
            OrderPage orderPage = new OrderPage(driver);
            mainPage.buttonOrderMiddleClick();
            boolean isPageForWhom = orderPage.getPageForWhom();
            assertTrue(isPageForWhom);
        }

    }

