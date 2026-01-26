package tests;

import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pageobject.MainPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static pageobject.MainPage.*;

public class FAQTest extends BaseTest {

    @ParameterizedTest
    @MethodSource("provideFAQTestData")
    public void faqTest(String expectedQuestion, String expectedAnswer) {
        MainPage mainPage = new MainPage(driver);
        mainPage.cookieButtonCloseClick();
        mainPage.homeFaqQuestionClick(expectedQuestion);
        String actualAnswer = mainPage.getFaqAnswer(expectedAnswer);
        assertEquals(expectedAnswer, actualAnswer);
    }

    static @NotNull Stream<Arguments> provideFAQTestData(){
        return Stream.of(
                Arguments.of(HOW_MUCH_COST_QUESTION, HOW_MUCH_COST_ANSWER),
                Arguments.of(I_WANT_SEVERAL_SCOOTERS_QUESTION, I_WANT_SEVERAL_SCOOTERS_ANSWER),
                Arguments.of(HOW_IS_THE_RENTAL_TIME_CALCULATED_QUESTION, HOW_IS_THE_RENTAL_TIME_CALCULATED_ANSWER),
                Arguments.of(ORDER_SCOOTER_FOR_TODAY_QUESTION, ORDER_SCOOTER_FOR_TODAY_ANSWER),
                Arguments.of(EXTEND_THE_ORDER_OR_RETURN_SCOOTER_EARLIER_QUESTION, EXTEND_THE_ORDER_OR_RETURN_SCOOTER_EARLIER_ANSWER),
                Arguments.of(BRING_CHARGER_WITH_SCOOTER_QUESTION, BRING_CHARGER_WITH_SCOOTER_ANSWER),
                Arguments.of(CANCEL_ORDER_QUESTION, CANCEL_ORDER_ANSWER),
                Arguments.of(OUTSIDE_MOSCOW_RING_ROAD_QUESTION, OUTSIDE_MOSCOW_RING_ROAD_ANSWER)
        );
    }

}
