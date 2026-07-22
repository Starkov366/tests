package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {
    private WebDriver driver;

    private final By topOrderBtn = By.xpath("(//button[text()='Заказать'])[1]");
    private final By bottomOrderBtn = By.xpath("(//button[text()='Заказать'])[2]");
    private final By logo = By.className("Header_Logo__23yGT");
    private final By faqAnswer =  By.className("accordion__item");
    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickTopOrderBtn() {
        driver.findElement(topOrderBtn).click();
    }
    public void clickBottomOrderBtn() {
        driver.findElement(bottomOrderBtn).click();
    }
    public void clickLogo() {
        driver.findElement(logo).click();
    }

    public void clickFaqAnswer() {
        driver.findElement(faqAnswer).click();
    }
}
