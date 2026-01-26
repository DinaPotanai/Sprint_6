package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.concurrent.TimeUnit;

import static java.time.Duration.ofSeconds;

public class MainPage {

    private WebDriver driver;
    public static final String MAIN_PAGE_QA_SCOOTER_URL = "https://qa-scooter.praktikum-services.ru/";
    private By buttonOrderHeader = By.xpath(".//div[@class='Header_Nav__AGCXC']//button[text()='Заказать']"); // кнопка "Заказать" в хедере
    private By buttonOrderMiddle = By.xpath("(//button[contains(@class,'Button_Button__ra12g')])[3]"); // кнопка "Заказать" в середине страницы
    private By cookieButtonClose = By.className("App_CookieButton__3cvqF"); // кнопка,закрывающая куки
    public static final String HOME_FAQ_QUESTION = ".//div[contains(@id, 'accordion__heading') and contains(text(), '%s')]";
    public static final String HOME_FAQ_ANSWER = ".//div[contains(@class, 'accordion__panel')]/p[contains(text(), '%s')]";
    public static final String HOW_MUCH_COST_QUESTION = "Сколько это стоит? И как оплатить?";
    public static final String I_WANT_SEVERAL_SCOOTERS_QUESTION = "Хочу сразу несколько самокатов! Так можно?";
    public static final String HOW_IS_THE_RENTAL_TIME_CALCULATED_QUESTION = "Как рассчитывается время аренды?";
    public static final String ORDER_SCOOTER_FOR_TODAY_QUESTION = "Можно ли заказать самокат прямо на сегодня?";
    public static final String EXTEND_THE_ORDER_OR_RETURN_SCOOTER_EARLIER_QUESTION = "Можно ли продлить заказ или вернуть самокат раньше?";
    public static final String BRING_CHARGER_WITH_SCOOTER_QUESTION = "Вы привозите зарядку вместе с самокатом?";
    public static final String CANCEL_ORDER_QUESTION = "Можно ли отменить заказ?";
    public static final String OUTSIDE_MOSCOW_RING_ROAD_QUESTION = "Я живу за МКАДом, привезёте?";
    public static final String HOW_MUCH_COST_ANSWER = "Сутки — 400 рублей. Оплата курьеру — наличными или картой.";
    public static final String I_WANT_SEVERAL_SCOOTERS_ANSWER = "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.";
    public static final String HOW_IS_THE_RENTAL_TIME_CALCULATED_ANSWER = "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.";
    public static final String ORDER_SCOOTER_FOR_TODAY_ANSWER = "Только начиная с завтрашнего дня. Но скоро станем расторопнее.";
    public static final String EXTEND_THE_ORDER_OR_RETURN_SCOOTER_EARLIER_ANSWER = "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.";
    public static final String BRING_CHARGER_WITH_SCOOTER_ANSWER = "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.";
    public static final String CANCEL_ORDER_ANSWER = "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.";
    public static final String OUTSIDE_MOSCOW_RING_ROAD_ANSWER = "Да, обязательно. Всем самокатов! И Москве, и Московской области.";

    public MainPage(WebDriver driver){
        this.driver = driver;
    }

    public void cookieButtonCloseClick(){
        WebElement cookieButton = driver.findElement(cookieButtonClose);
        if (cookieButton.isDisplayed()){
            cookieButton.click();
        }
    }

    public void buttonOrderHeaderClick() {
        WebElement orderHeader = driver.findElement(buttonOrderHeader);
        if (orderHeader.isDisplayed()) {
            orderHeader.click();
        }
    }

    public void homeFaqQuestionClick(String questionText){
        String questionLocator = String.format(HOME_FAQ_QUESTION, questionText);
        WebDriverWait wait = new WebDriverWait(driver, ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(questionLocator)));

        WebElement questionElement = driver.findElement(By.xpath(questionLocator));
        scrollToElement(questionElement);
        questionElement.click();
    }

    public void scrollToElement(WebElement element){
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    public String getFaqAnswer(String answerText) {
        String answerLocator = String.format(HOME_FAQ_ANSWER, answerText);
        WebDriverWait wait = new WebDriverWait(driver, ofSeconds(10));
        WebElement answerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(answerLocator)));
        return answerElement.getText();
    }

    public void buttonOrderMiddleClick(){
        WebElement orderMiddle = driver.findElement(buttonOrderMiddle);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", orderMiddle);
        WebDriverWait wait = new WebDriverWait(driver, ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(buttonOrderMiddle)).click();

    }

}
