package pageobject;

import org.jetbrains.annotations.NotNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OrderPage {

    private WebDriverWait wait;
    private WebDriver driver;
    private By pageForWhom = By.xpath(".//div[@id ='root']"); // страница заказа "Для кого самокат"
    private By nameField = By.xpath(".//input[@placeholder = '* Имя']"); // поле  ввода имени
    private By surnameField = By.xpath(".//input[@placeholder = '* Фамилия']"); // поле ввода фамилии
    private By adressField = By.xpath(".//input[@placeholder = '* Адрес: куда привезти заказ']"); // поле ввода адреса
    private By stationField = By.xpath(".//input[@placeholder = '* Станция метро']"); // поле ввода станции метро
    private By phoneField = By.xpath(".//input[@placeholder = '* Телефон: на него позвонит курьер']"); // поле ввода телефона
    private By nextButton = By.xpath(".//button[contains(@class, 'Button_Middle__1CSJM')]"); // кнопка "Далее"
    private By deliveryDateField = By.xpath(".//input[@placeholder = '* Когда привезти самокат']"); // поле ввода даты доставки
    private By datePicker = By.className("react-datepicker__month-container"); // выпадающий календарь
    private By periodField = By.xpath (".//div[@class = 'Dropdown-root']"); // поле ввода периодааренды
    private By periodDropdown = By.xpath (".//div[contains(@class, 'Dropdown-menu')]"); // выпадающий список с выбором количества дней аренды
    private By colourBlackCheckbox = By.xpath (".//input[@id = 'black']"); // цвет самоката "черный жемчуг"
    private By colourGreyCheckbox = By.xpath (".//input[@id = 'grey']"); // цвет самоката "серая безысходность"
    private By commentField = By.xpath (".//input[@placeholder = 'Комментарий для курьера']"); //поле ввода комментария для курьера
    private By orderMiddleButton = By.xpath (".//button[contains(@class, 'Middle__1CSJM') and contains(text(), 'Заказать')]"); // нижняя кнопка для заказа под полями ввода
    private By yesButton = By.xpath(".//button[contains(@class, 'Button_Middle__1CSJM') and text()='Да']"); // кнопка для подтверждения заказа
    private By orderConfirmationModal = By.xpath(".//button[contains(@class, 'Button_Middle__1CSJM') and text() = 'Посмотреть статус']"); // окно, подтверждающее оформление заказа

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean getPageForWhom(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageForWhom));
        return driver.findElement(pageForWhom).isDisplayed();
    }

    public void setName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
        WebElement stringNameWebElement = driver.findElement(nameField);
        stringNameWebElement.clear();
        driver.findElement(nameField).sendKeys(name);
    }

    public void setSurname(String surname) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(surnameField));
        WebElement stringNameWebElement = driver.findElement(surnameField);
        stringNameWebElement.clear();
        driver.findElement(surnameField).sendKeys(surname);
    }

    public void setAdress(String adress) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(adressField));
        WebElement stringNameWebElement = driver.findElement(adressField);
        stringNameWebElement.clear();
        driver.findElement(adressField).sendKeys(adress);
    }

    public void setStation(String station) {
        WebElement stationInput = driver.findElement(stationField);
        stationInput.click();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        stationInput.sendKeys(station);
        WebElement stationOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class, 'select-search')]//div[text()='" + station + "']")));
        stationOption.click();
    }

    public void setPhone(String phone) {
        WebElement phoneLineWebElement = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneField));
        phoneLineWebElement.clear();
        phoneLineWebElement.sendKeys(phone);
    }

    public void nextButtonClick() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton));
        driver.findElement(nextButton).click();
    }

    public void selectDeliveryDate(String deliveryDate) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryDateField));
        driver.findElement(deliveryDateField).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(datePicker));
        driver.findElement(datePicker).click();
    }

    public void  selectPeriodRent(String periodRent){
        WebElement rentalPeriodWebElement = driver.findElement(this.periodField);
        rentalPeriodWebElement.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(periodDropdown));
        List<WebElement> daysOptions = driver.findElements(periodDropdown);
        WebElement firstDay = daysOptions.get(0);
        firstDay.click();
    }

    public void selectColor(@NotNull String color) {
        String colorLowerCase = color.toLowerCase();
        if (colorLowerCase.equals("чёрный жемчуг")) {
            wait.until(ExpectedConditions.elementToBeClickable(colourBlackCheckbox)).click();
        } else if (colorLowerCase.equals("серая безысходность")) {
            wait.until(ExpectedConditions.elementToBeClickable(colourGreyCheckbox)).click();
        }
    }

    public void setComment(String comment){
        wait.until(ExpectedConditions.visibilityOfElementLocated(commentField));
        WebElement commentWebElement = driver.findElement(commentField);
        commentWebElement.clear();
        driver.findElement(commentField).sendKeys(comment);
    }


    public void orderMiddleButtonClick(){
        wait.until(ExpectedConditions.elementToBeClickable(orderMiddleButton)).click();
    }

    public void yesButtonClick() {
        wait.until(ExpectedConditions.elementToBeClickable(yesButton));
        driver.findElement(yesButton).click();
    }

    public boolean getIsSavedOrder(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderConfirmationModal));
        return driver.findElement(orderConfirmationModal).isDisplayed();
    }

}
