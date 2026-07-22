package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;

public class OrderPage {

    private WebDriver driver;

    private final By nameInput = By.xpath("//input[@placeholder='* Имя']");
    private final By surnameInput = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroInput = By.xpath("//input[@placeholder='* Станция метро']");
    private final By phoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    private final By nextButton = By.xpath("//button[text()='Далее']");


    private final By dateInput = By.xpath("//input[@placeholder='* Когда привезти самокат']");

    private final By rentDropdown = By.className("Dropdown-control");
    private final By oneDay = By.xpath("//div[contains(@class,'Dropdown-option') and text()='сутки']");


    private final By blackColor = By.id("black");

    private final By comment = By.xpath("//input[@placeholder='Комментарий для курьера']");

    private final By orderButton = By.xpath("//button[text()='Заказать']");

    private final By confrimBtn = By.xpath("//button[text()='Да'");
    private final By yesButton = By.xpath("//button[text()='Да']");


    public OrderPage(WebDriver driver){
        this.driver = driver;
    }


    public void fillName(String name){
        driver.findElement(nameInput).sendKeys(name);
    }


    public void fillSurname(String surname){
        driver.findElement(surnameInput).sendKeys(surname);
    }


    public void fillAddress(String address){
        driver.findElement(addressInput).sendKeys(address);
    }





    public void fillPhone(String phone){
        driver.findElement(phoneInput).sendKeys(phone);
    }


    public void clickNext(){
        driver.findElement(nextButton).click();
    }
    public void selectMetro(){

        driver.findElement(metroInput).click();

        driver.findElement(metroInput)
                .sendKeys("Сокольники");


        driver.findElement(By.xpath("//div[contains(text(),'Сокольники')]"))
                .click();

    }

    public void setDate(String date){
        driver.findElement(dateInput).click();
        driver.findElement(dateInput).sendKeys(date);
        driver.findElement(By.xpath("//div")).click();

    }


    public void selectRentPeriod(){

        driver.findElement(rentDropdown).click();

        driver.findElement(oneDay).click();

    }


    public void selectBlackColor(){

        driver.findElement(blackColor).click();

    }




    public void fillComment(String text){

        driver.findElement(comment).sendKeys(text);

    }


    public void clickOrder(){

        scroll();

        driver.findElement(orderButton).click();

    }


    public void confirm(){

        driver.findElement(yesButton).click();

    }


    private void scroll(){

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "window.scrollTo(0, document.body.scrollHeight)"
        );

    }

}