package com.shivansh.scrapper

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.nio.file.Files

class Scrapper {

    private val frontpageListing = HashSet<String>()
    private val processedListing = HashSet<String>()
    private val listingQueue = HashSet<String>()


    private fun getDriver(): WebDriver {
        System.setProperty("webdriver.chrome.driver", "/home/shivansh/Apps/chrome/chromedriver_linux64/chromedriver")

        val options = ChromeOptions()
        options.setBinary("/home/shivansh/Apps/chrome/chrome-linux64/chrome")

        // Headless mode (optional)
        options.addArguments("--headless=new")
        options.addArguments("--disable-gpu")

        // Disable images, CSS, videos, audio
        options.addArguments("--blink-settings=imagesEnabled=false") // disable images
        options.addArguments("--disable-plugins")                    // disable plugins
        options.addArguments("--mute-audio")                         // disable audio
        options.addArguments("--autoplay-policy=user-required")      // disable autoplay
        options.addArguments("--disable-animations")

        val tempProfile = Files.createTempDirectory("selenium-profile-")
        println(tempProfile.toAbsolutePath().toString())
        options.addArguments("--user-data-dir=" + tempProfile.toAbsolutePath().toString())

        return ChromeDriver(options)
    }

    private fun loadSearchPage(searchTerm: String) {
        if(searchTerm == null) {}

        val driver: WebDriver = getDriver()
        println("Driver initialized successfully !")

        val url = "https://play.google.com/store/search?q=${URLEncoder.encode(searchTerm, StandardCharsets.UTF_8)}&c=apps"
        println("Scrapping ${url}")

        driver.get(url)
        val frontPageListing: List<WebElement> = driver.findElements(By.cssSelector(".Si6A0c.Gy4nib"))

        println(frontPageListing.size)
        for(i in frontPageListing) {
            println(i.getDomAttribute("href"))
        }

    }

    fun start() {
        loadSearchPage("dress up games")
    }


}