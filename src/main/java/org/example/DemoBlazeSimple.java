package org.example;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoBlazeSimple {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.demoblaze.com");
            System.out.println("LOG: Navegación exitosa a DemoBlaze");

            // Verificar título
            if (driver.getTitle().contains("STORE")) {
                System.out.println("LOG: Título verificado correctamente");
            }
        } finally {
            driver.quit();
        }
    }
}