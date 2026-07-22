package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;



public class OrderPage {

    private WebDriver driver;

    private final By nameInput = By.xpath("//input[@placeholder='* Имя']");
    private final By surnameInput = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroInput = By.xpath("//input[@placeholder='* Станция метро']");
    private final By phoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    private final By nextButton = By.xpath("//button[text()='Далее']");


    private final By deliveryDateInput = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By rentPeriod = By.className("Dropdown-placeholder");
    private final By rentPeriodDropdown = By.xpath("//div[contains(@class,'Dropdown-control')]");
    private final By oneDayRent = By.xpath("//div[contains(@class,'Dropdown-option') and text()='сутки']");

    private final By blackColor = By.id("black");
    private final By greyColor = By.id("grey");

    private final By commentInput = By.xpath("//input[@placeholder='Комментарий для курьера']");

    private final By orderButton = By.xpath("//button[text()='Заказать']");

    private final By confirmButton = By.xpath("//button[text()='Да']");

    private final By cancelButton = By.xpath("//button[text()='Нет']");


    public OrderPage(WebDriver driver){

        this.driver = driver;

    }

    public void fillName(String name) {
        driver.findElement(nameInput).sendKeys(name);
    }
    public void setSurname(String surname){
        driver.findElement(surnameInput).sendKeys(surname);
    }


    public void setAddress(String address){
        driver.findElement(addressInput).sendKeys(address);
    }


    public void selectMetro(){
        driver.findElement(metroInput).click();
        driver.findElement(By.xpath("//div[text()='Сокольники']")).click();
    }


    public void setPhone(String phone){
        driver.findElement(phoneInput).sendKeys(phone);
    }


    public void clickNext(){
        driver.findElement(nextButton).click();
    }


    public void setDeliveryDate(String date){
        driver.findElement(deliveryDateInput).sendKeys(date);
    }


    public void selectRentPeriod(){
        driver.findElement(rentPeriod).click();
        driver.findElement(oneDayRent).click();
    }


    public void selectBlackColor(){
        driver.findElement(blackColor).click();
    }


    public void setComment(String comment){
        driver.findElement(commentInput).sendKeys(comment);
    }


    public void clickOrder(){
        driver.findElement(orderButton).click();
    }


    public void confirmOrder(){
        driver.findElement(confirmButton).click();
    }


}