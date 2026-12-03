package pe.cibertec;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class LoginAcmeBankTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() throws Exception {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String url = getClass().getResource("/login_acmebank.html").toURI().toString();
        driver.get(url);
    }

    @Test
    void configuracion_debeAbrirLaPaginaDeLogin() {
        assertEquals("ACME Bank - Login", driver.getTitle());
    }
}
