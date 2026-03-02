import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PruebasNegativasTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.get("https://www.demoblaze.com");
    }

    @Test
    @DisplayName("Prueba negativa: Formulario de contacto vacío")
    public void testFormularioVacio() {
        driver.findElement(By.linkText("Contact")).click();
        // Esperar a que el botón de enviar sea visible
        WebElement btnSend = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Send message']")));
        btnSend.click();

        // Validar que aparece una alerta de error/validación
        Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
        assertNotNull(alerta, "No apareció la alerta de validación");
        System.out.println("LOG: Alerta detectada: " + alerta.getText());
        alerta.accept();
    }

    @Test
    @DisplayName("Prueba negativa: Capturar alerta sin acción")
    public void testCapturarAlertaSinAccion() {
        // Intentamos capturar alerta sin hacer clic en nada que la dispare
        assertThrows(TimeoutException.class, () -> {
            wait.until(ExpectedConditions.alertIsPresent());
        }, "Se esperaba un error porque no debería haber alerta sin hacer clic.");
        System.out.println("LOG: Confirmado: No hay alerta fantasma.");
    }

    @Test
    @DisplayName("Prueba negativa: Eliminar producto que no existe en carrito")
    public void testCarritoVacio() {
        driver.findElement(By.id("cartur")).click();
        // Al no haber productos, no debería existir el link "Delete"
        boolean existeBotonDelete = driver.findElements(By.linkText("Delete")).size() > 0;
        assertFalse(existeBotonDelete, "El botón Delete no debería existir en un carrito vacío");
        System.out.println("LOG: Validación correcta: Carrito vacío no permite eliminar.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}