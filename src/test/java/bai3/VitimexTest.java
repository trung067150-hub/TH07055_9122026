package bai3;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@Tag("selenium")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class VitimexTest {
    static WebDriver driver;
    static WebDriverWait wait;
    static final String SDT = "09xxxxxxxx";

    // Nút đăng xuất (chỉ có khi đã đăng nhập)
    static final By NUT_DANG_XUAT = By.cssSelector("button[data-out]");
    static final By O_SDT = By.cssSelector("input.vto-in[type='tel']");

    @BeforeAll
    static void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private void nhapSdtVaChoOtp() {
        driver.get("https://vitimex.com.vn/account/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(O_SDT)).sendKeys(SDT);
        driver.findElement(By.cssSelector("button.vto-btn")).click();

        System.out.println(">>> Hãy nhập mã OTP trên trình duyệt...");
        new WebDriverWait(driver, Duration.ofSeconds(120))
                .until(ExpectedConditions.visibilityOfElementLocated(NUT_DANG_XUAT));
    }

    @Test @Order(1)
    void dangKy() {
        nhapSdtVaChoOtp();
        assertTrue(driver.findElement(NUT_DANG_XUAT).isDisplayed(), "Đăng ký thất bại");
    }

    @Test @Order(2)
    void dangNhapLai() {
        // 1. Bấm "Đăng xuất trên máy này"
        wait.until(ExpectedConditions.elementToBeClickable(NUT_DANG_XUAT)).click();

        // 2. Trang hỏi "Đăng xuất khỏi máy này?" -> bấm OK
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.alertIsPresent()).accept();
        } catch (TimeoutException e) {
            // Không có hộp thoại thì bỏ qua
        }

        // 3. Chờ quay về màn hình nhập số điện thoại
        wait.until(ExpectedConditions.visibilityOfElementLocated(O_SDT));

        // 4. Đăng nhập lại bằng SĐT vừa đăng ký
        nhapSdtVaChoOtp();
        assertTrue(driver.findElement(NUT_DANG_XUAT).isDisplayed(), "Đăng nhập lại thất bại");
    }

    @AfterAll
    static void tearDown() {
        if (driver != null) driver.quit();
    }
}