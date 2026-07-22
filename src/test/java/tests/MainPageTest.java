package tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage;


public class MainPageTest {


    private WebDriver driver;


    @Before
    public void setUp(){

        driver = new ChromeDriver();

        driver.get("https://qa-scooter.praktikum-services.ru/");

        driver.manage().window().maximize();
        MainPage mainPage = new MainPage(driver);

        mainPage.closeCookie();
    }



    @Test
    public void checkLogoTest(){

        MainPage mainPage = new MainPage(driver);

        mainPage.clickLogo();

    }
    @Test
    public void clickTopOrderButtonTest(){

        MainPage mainPage = new MainPage(driver);

        mainPage.clickTopOrderBtn();

    }


    @Test
    public void clickBottomOrderButtonTest(){

        MainPage mainPage = new MainPage(driver);

        mainPage.clickBottomOrderBtn();

    }


    @Test
    public void checkFaqTest(){

        MainPage mainPage = new MainPage(driver);

        mainPage.clickFaqAnswer();

    }


    @After
    public void tearDown(){

        driver.quit();

    }

}