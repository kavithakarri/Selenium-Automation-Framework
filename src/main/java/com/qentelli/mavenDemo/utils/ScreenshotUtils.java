package com.qentelli.mavenDemo.utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static String captureScreenshot(
            WebDriver driver,
            String screenshotName) {

        TakesScreenshot ts =
                (TakesScreenshot) driver;

        File source =
                ts.getScreenshotAs(OutputType.FILE);

        String destinationPath =
                System.getProperty("user.dir")
                + "/screenshots/"
                + screenshotName
                + ".png";

        File destination =
                new File(destinationPath);

        try {

            FileUtils.copyFile(
                    source,
                    destination);

            System.out.println(
                    "Screenshot Saved");

        }

        catch (IOException e) {

            e.printStackTrace();
        }

        return destinationPath;
    }
}