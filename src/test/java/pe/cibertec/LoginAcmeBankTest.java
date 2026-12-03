package pe.cibertec;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.By;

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

    @Test
    void loginExitoso_debeMostrarBienvenidaAdmin(){
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();

        assertEquals(mensaje, "Bienvenido, admin", mensaje);
    }

    @Test
    void credencialesInvalidas_debeMostrarMensajeDeError(){
        driver.findElement(By.id("username")).sendKeys("usuario_falso");
        driver.findElement(By.id("password")).sendKeys("clave_falsa");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Credenciales inválidas", mensaje);
    }

    @Test
    void camposVacios_debeMostrarMensajesDeCamposObligatorios() {
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();

        assertEquals("Todos los campos son obligatorios", mensaje);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
