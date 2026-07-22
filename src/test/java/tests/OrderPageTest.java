package tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage;
import pages.OrderPage;


public class OrderPageTest {


    private WebDriver driver;


    @Before
    public void setUp(){

        driver = new ChromeDriver();

        driver.get("https://qa-scooter.praktikum-services.ru/");

        driver.manage().window().maximize();


        driver.findElement(By.id("rcc-confirm-button")).click();

    }


    @Test
    public void createOrderWithTopButton(){

        MainPage mainPage = new MainPage(driver);
        mainPage.clickTopOrderBtn();

        OrderPage orderPage = new OrderPage(driver);

        orderPage.fillName("Артём");
        orderPage.fillSurname("Иванов");
        orderPage.fillAddress("Москва");
        orderPage.selectMetro();
        orderPage.fillPhone("+4567890235");

        orderPage.clickNext();

        orderPage.setDate("25.07.2026");
        orderPage.selectRentPeriod();
        orderPage.selectBlackColor();
        orderPage.fillComment("Позвонить");

        orderPage.clickOrder();
        orderPage.confirm();

    }



    @Test
    public void createOrderWithBottomButton(){

        MainPage mainPage = new MainPage(driver);
        mainPage.clickBottomOrderBtn();

        OrderPage orderPage = new OrderPage(driver);

        orderPage.fillName("Вася");
        orderPage.fillSurname("Пупкин");
        orderPage.fillAddress("Минск");
        orderPage.selectMetro();
        orderPage.fillPhone("+4567890235");

        orderPage.clickNext();

        orderPage.setDate("28.07.2026");
        orderPage.selectRentPeriod();
        orderPage.selectBlackColor();
        orderPage.fillComment("Позвонить");

        orderPage.clickOrder();
        orderPage.confirm();

    }



    @After
    public void tearDown(){

        driver.quit();

    }

}