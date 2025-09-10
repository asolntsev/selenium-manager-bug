package io.github.asolntsev;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class About1Test {
    @Test
    void tempFile() throws IOException {
        Path tmp = Files.createTempFile("selenium-manager-test-", ".tmp");
        System.out.println(getClass().getName() + ": " + tmp.toAbsolutePath());
    }

    @Test
    void startWebdriver() {
        ChromeDriver driver = new ChromeDriver();
        driver.navigate().to("about:blank");
        driver.quit();
    }
}
