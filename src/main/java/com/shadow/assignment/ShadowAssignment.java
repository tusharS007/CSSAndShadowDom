package com.shadow.assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ShadowAssignment {

	public static void main(String[] args) {

		ChromeOptions option = new ChromeOptions();
		option.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(option);
		driver.get("https://jatin99.github.io/ShadowDomAssignment/");
		// # means id
		By inputTextLocator = By.cssSelector("input#email");
		WebElement inputTextBox = driver.findElement(inputTextLocator);
		inputTextBox.sendKeys("Tushar");
		// . means class
		By divHeaderLocator = By.cssSelector("div.header");
		WebElement divHeaderElement = driver.findElement(divHeaderLocator);
		System.out.println(divHeaderElement.getText());

		By usernameLocator = By.cssSelector("input[name='username']");
		WebElement usernameElement = driver.findElement(usernameLocator);
		usernameElement.sendKeys("Tushar123");

		By combinedDivLocator = By.cssSelector("div.main.header");
		WebElement combineDiv = driver.findElement(combinedDivLocator);
		System.out.println(combineDiv.getText());

		By itemLocator = By.cssSelector("ul>li");
		WebElement itemEleement = driver.findElement(itemLocator);
		System.out.println(itemEleement.getText());

		List<WebElement> itemList = driver.findElements(itemLocator);
		System.out.println(itemList.size());

		By itemThreeLocator = By.cssSelector("ul>li:nth-child(3)");
		WebElement itemThree = driver.findElement(itemThreeLocator);
		System.out.println(itemThree.getText());

		By nestedSpanLocator = By.cssSelector("div>span");
		WebElement nestedSpan = driver.findElement(nestedSpanLocator);
		System.out.println(nestedSpan.getText());

		// * means contains
		By loginLocator = By.cssSelector("a[href*='login']");
		// ^ means starts-with
		By placeHolderLocator = By.cssSelector("input[placeholder^='Enter']");
		// $ means ends-with
		By placeHolderLocator2 = By.cssSelector("input[placeholder$='name']");

		By myComponentLocator = By.xpath("//my-component");
		WebElement myComponent = driver.findElement(myComponentLocator);
		SearchContext myComponentShadow = myComponent.getShadowRoot();
		By shadowDivLocator = By.cssSelector("div.header");
		WebElement shadowDiv = myComponentShadow.findElement(shadowDivLocator);
		System.out.println(shadowDiv.getText());
	}

}
