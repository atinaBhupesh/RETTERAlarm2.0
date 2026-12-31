package function;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.JavascriptExecutor;

public class U_MonitorLogIn extends b_baseClass {

	@FindBy(xpath = "//input[@id=\"username\"]")
	private WebElement userName;
	@FindBy(xpath = "//input[@id=\"password\"]")
	private WebElement password;
	@FindBy(xpath = "//button[@type=\"submit\"]")
	private WebElement logInButton;
	@FindBy(xpath = "//span[contains(@class,'titletext')]")
	private List<WebElement> alarmTitle;
	@FindBy(xpath = "(//i[@class=\"fa fa-times ng-tns-c139150237-0\"])[1]")
	private WebElement cloeseAlarm;
	@FindBy(xpath = "//button[text()=\"Bestätigen\" or text()=\"Yes, close it!\"]")
	private WebElement yesCloseAlarm;
	@FindBy(xpath = "(//span[@class=\"titletext ng-tns-c139150237-0\"])[1]")
	private WebElement alarmTitle1;;

	@FindBy(xpath = "//span[@class=\"titletext ng-tns-c139150237-3\"]")
	private WebElement activeAlarmTitle;;
	@FindBy(xpath = "//img[@src=\"assets/img/icon/gear_white.png\"]")
	private WebElement setting;
	@FindBy(xpath = "//a[text()=\"Logout\"]")
	private WebElement logOut;
	@FindBy(xpath = "//h1[text()=\"RETTERAlarm Monitor - Login\"]")
	private WebElement logInPageMessage;
	@FindBy(xpath = "(//div[@class=\"side-right form-check form-switch\"])[11]")
	private WebElement nightModeToggle;
	@FindBy(xpath = "//div[@class=\"time-box\"]")
	private WebElement timePanel;

	@FindBy(xpath = "(//div[@class=\"side-right form-check form-switch\"])[11]")
	private List<WebElement> nightModeToggleWE;
	@FindBy(xpath = "(//strong[@_ngcontent-ng-c4015216518])[1]")
	private WebElement userResponce;
	// @FindBy(xpath="")private WebElement ;
	// @FindBy(xpath="")private WebElement ;
	// @FindBy(xpath="")private WebElement ;
	// @FindBy(xpath="")private WebElement ;
	// @FindBy(xpath="")private WebElement ;
	// @FindBy(xpath="")private WebElement ;
	// @FindBy(xpath="")private WebElement ;
	// @FindBy(xpath="")private WebElement ;
	// @FindBy(xpath="")private WebElement ;
	// @FindBy(xpath="")private WebElement ;

	public U_MonitorLogIn(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void verifedDetailsOfAlarmBewtenWebAndMonitor(WebDriver driver, String branchName, String St01M1,
			String filePath, String activeAlarmTitleText, String activeAlarmDateText, String alarmTimeText,
			String activeAlarmAddressText, String activeAlarmEmergencyNumberText, String activeAlarmDetailsText,
			String activeAlarmAdditionalInformationText, String activeAlarmObjectText, String activeAlarmAnnotationText)
			throws Throwable {

		String parentWindow = driver.getWindowHandle();

		try {

//			loginToMonitors(driver, branchName, St01M1);

			Thread.sleep(3000);

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("document.body.style.zoom='60%'");

			Thread.sleep(1000);

			System.out.println("\n========== ALARM DETAILS VERIFICATION ==========");

			System.out.println("Alarm Title: "
					+ (verifyTextPresentOnScreen(driver, activeAlarmTitleText) ? GREEN + "PASS - Present"
							: RED + "FAIL - Not Present"));

			System.out.println(
					"Alarm Date: " + (verifyTextPresentOnScreen(driver, activeAlarmDateText) ? GREEN + "PASS - Present"
							: RED + "FAIL - Not Present"));

			System.out.println(
					"Alarm Time: " + (verifyTextPresentOnScreen(driver, alarmTimeText) ? GREEN + "PASS - Present"
							: RED + "FAIL - Not Present"));

			System.out.println("Alarm Address: "
					+ (verifyTextPresentOnScreen(driver, activeAlarmAddressText) ? GREEN + "PASS - Present"
							: RED + "FAIL - Not Present"));

			System.out.println("Emergency Number: "
					+ (verifyTextPresentOnScreen(driver, activeAlarmEmergencyNumberText) ? GREEN + "PASS - Present"
							: RED + "FAIL - Not Present"));

			System.out.println("Alarm Details: "
					+ (verifyTextPresentOnScreen(driver, activeAlarmDetailsText) ? GREEN + "PASS - Present"
							: RED + "FAIL - Not Present"));

			System.out.println("Additional Information: "
					+ (verifyTextPresentOnScreen(driver, activeAlarmAdditionalInformationText)
							? GREEN + "PASS - Present"
							: RED + "FAIL - Not Present"));

			System.out.println("Alarm Object: "
					+ (verifyTextPresentOnScreen(driver, activeAlarmObjectText) ? GREEN + "PASS - Present"
							: RED + "FAIL - Not Present"));

			System.out.println("Alarm Annotations: "
					+ (verifyTextPresentOnScreen(driver, activeAlarmAnnotationText) ? GREEN + "PASS - Present"
							: RED + "FAIL - Not Present"));

			System.out.println("================================================");

		} finally {
			if (driver.getWindowHandles().size() > 1) {
				System.out.println("Hello");
				Thread.sleep(3000);
				setting.click();
				Thread.sleep(2000);
				Actions act = new Actions(driver);
				act.moveToElement(logOut).click().perform();
				Thread.sleep(2000);
				driver.close();

			}

			driver.switchTo().window(parentWindow);
		}
	}

	public boolean verifyTextPresentOnScreen(WebDriver driver, String expectedText) {

		if (expectedText == null || expectedText.trim().isEmpty()) {
			return false;
		}

		try {
			List<WebElement> elements = driver.findElements(
					By.xpath("//*[contains(normalize-space(.), " + xpathLiteral(expectedText.trim()) + ")]"));

			return elements.stream().anyMatch(element -> {
				try {
					return element.isDisplayed() && element.getText().contains(expectedText.trim());
				} catch (StaleElementReferenceException e) {
					return false;
				}
			});

		} catch (Exception e) {
			return false;
		}
	}

	private String xpathLiteral(String value) {
		if (!value.contains("'")) {
			return "'" + value + "'";
		}

		if (!value.contains("\"")) {
			return "\"" + value + "\"";
		}

		String[] parts = value.split("'", -1);
		return "concat('" + String.join("',\"'\",'", parts) + "')";
	}

	public void checkAlarmDisplayedOnMonitors(WebDriver driver, String branchName, String St01M1,
			List<String> createdAlarmTitles) throws Throwable {
//		String parentWindow = driver.getWindowHandle();

		Actions act = new Actions(driver);
//		driver.switchTo().newWindow(WindowType.TAB);

		String password1 = null;

		switch (branchName) {
		case "1": {
			driver.navigate().to("https://am2.retteralarm.de/");
			password1 = "Atina@123";
			break;
		}

		case "1.1": {
			driver.navigate().to("https://am2.retteralarm.de/");
			password1 = "Atina@123";
			break;
		}

		case "2": {
			driver.navigate().to("https://am2.testing.retteralarm.de/monitor/dashboard");
			password1 = "Qwerty@123";

			break;
		}

		case "3": {
			driver.navigate().to("https://am2.testing.retteralarm.de/monitor/dashboard");
			break;
		}

		}

		userName.click();
		Thread.sleep(1000);
		act.sendKeys(St01M1).perform();

		password.click();

		act.sendKeys(password1).perform();
		logInButton.click();
		Thread.sleep(5000);

		int nightModeCount = nightModeToggleWE.size();

		if (nightModeCount > 0) {
//			System.out.println(GREEN + "Night Mode toggle is available on monitor");

			nightModeToggle.click();
			Thread.sleep(3000);
		}

		int alarmCount = alarmTitle.size();
		Thread.sleep(2000);

		// Create array according to alarm count
		String[] actualTitles = new String[alarmCount];

		if (alarmCount == 0) {
			System.out.println(GREEN + "No alarms displayed on monitor");
		}

		else {
			System.out.println(GREEN + "Number of alarms displayed on monitor: " + alarmCount);
//			System.out.println("alarmCount"+alarmCount);


			// Store all alarm titles in array
			for (int i = 0; i < alarmCount; i++) {

				actualTitles[i] = alarmTitle1.getText().trim();
				Thread.sleep(1000);
				System.out.print("Alarm on monitor No-" + (i+1)+ " = " + actualTitles[i]);

//			

				if (actualTitles[i].contains("BG-C")) {
					String userResponceOnAlarm = userResponce.getText().trim();

					int responseCount = Integer.parseInt(userResponceOnAlarm);
					if (responseCount > 0) {
						System.out.println(" ----->>" + GREEN + GREEN + "User responded Yes to alarm.");
						

					} else {

						System.out.println(" ----->>" + RED + RED + "User did not respond Yes to alarm.");
					}

				}
				
				else 
				{
					System.out.println();
				}

				Thread.sleep(2000);
				cloeseAlarm.click();
				Thread.sleep(2000);
				yesCloseAlarm.click();
				Thread.sleep(4000);

			}
			
			System.out.println(GREEN+GREEN+"Alarm successfully closed from the monitor.");
			System.out.println();

			String[] createdAlarms = createdAlarmTitles.toArray(new String[0]);

			for (String expectedTitle : createdAlarms) {

				if (Arrays.asList(actualTitles).contains(expectedTitle.trim())) {
					System.out.println(GREEN + expectedTitle + " - Available");
				} else {
					System.out.println(RED + expectedTitle + " - Not Available");
				}
			}
		}

		Thread.sleep(1000);
		driver.navigate().refresh();
		Thread.sleep(4000);

		if (nightModeCount > 0) {
//			System.out.println(GREEN + "Night Mode toggle is available on monitor");

			nightModeToggle.click();
			Thread.sleep(3000);
		}

		setting.click();
		Thread.sleep(2000);
		act.moveToElement(logOut).click().perform();
		Thread.sleep(5000);

		if (logInButton.isDisplayed()) {
			System.out.println(GREEN + "Monitor Logout successfully");
		}

		else if (!logInButton.isDisplayed()) {
			System.out.println(RED + "Monitor Not Logout properly");
		}

	}

	public void loginToMonitors2(WebDriver driver, String branchName, String St01M1, List<String> createdAlarmTitles)
			throws Throwable {
//		String parentWindow = driver.getWindowHandle();

		Actions act = new Actions(driver);
//		driver.switchTo().newWindow(WindowType.TAB);

		String password1 = null;

		switch (branchName) {
		case "1": {
			driver.navigate().to("https://am2.retteralarm.de/");
			password1 = "Atina@123";
			break;
		}

		case "1.1": {
			driver.navigate().to("https://am2.retteralarm.de/");
			password1 = "Atina@123";
			break;
		}

		case "2": {
			driver.navigate().to("https://am2.testing.retteralarm.de/monitor/dashboard");
			password1 = "Qwerty@123";

			break;
		}

		case "3": {
			driver.navigate().to("https://am2.testing.retteralarm.de/monitor/dashboard");
			break;
		}

		}

		userName.click();
		Thread.sleep(1000);
		act.sendKeys(St01M1).perform();

		password.click();

		act.sendKeys(password1).perform();
		logInButton.click();
		Thread.sleep(5000);

		try {
			if (timePanel.isDisplayed()) {

				nightModeToggle.click();
				Thread.sleep(3000);
			}

		} catch (NoSuchElementException e) {

			System.out.println("Time panel is not available. Skipping Night Mode.");

		} finally {

			int alarmCount = alarmTitle.size();
			Thread.sleep(2000);

			// Create array according to alarm count
			String[] actualTitles = new String[alarmCount];

			if (alarmCount == 0) {
				System.out.println(GREEN + "No alarms displayed on monitor");
			}

			else {
				System.out.println(GREEN + "Number of alarms displayed on monitor: " + alarmCount);

				// Store all alarm titles in array
				for (int i = 0; i < alarmCount; i++) {

					actualTitles[i] = alarmTitle1.getText().trim();
					Thread.sleep(1000);
					System.out.println("actualTitles[" + i + "] = " + actualTitles[i]);
//			    driver.findElement(By.xpath("//span[text()=\"" + actualTitles[1] + "\"]")).click();
					Thread.sleep(2000);
					cloeseAlarm.click();
					Thread.sleep(2000);
					yesCloseAlarm.click();
					Thread.sleep(2000);

				}
				System.out.println();

				String[] createdAlarms = createdAlarmTitles.toArray(new String[0]);

				for (String expectedTitle : createdAlarms) {

					if (Arrays.asList(actualTitles).contains(expectedTitle.trim())) {
						System.out.println(GREEN + expectedTitle + " - Available");
					} else {
						System.out.println(RED + expectedTitle + " - Not Available");
					}
				}
			}

			Thread.sleep(1000);
			driver.navigate().refresh();
			Thread.sleep(4000);

			try {
				if (timePanel.isDisplayed()) {

					nightModeToggle.click();
					Thread.sleep(3000);
				}

			} catch (NoSuchElementException e) {

				System.out.println("Time panel is not available. Skipping Night Mode.");

			} finally {
				setting.click();
				Thread.sleep(2000);
				act.moveToElement(logOut).click().perform();
				Thread.sleep(5000);
				System.out.println(GREEN + "Monitor Logout successfully");

			}

		}

	}

	public void cloesedAlarmFromMonitor(WebDriver driver, String branchName, String St01M1) throws Throwable {
		String parentWindow = driver.getWindowHandle();

//		loginToMonitors(driver, branchName, St01M1);

		int alarmCount = alarmTitle.size();
		Thread.sleep(2000);
		int totalAlarms = 0;

		System.out.println("Number of alarms displayed on monitor: " + alarmCount);

		if (alarmCount == 0) {
			System.out.println(GREEN + "No alarms for closed on monitor");
		}

		else {
			for (int i = 0; i < alarmCount; i++) {

				Thread.sleep(2000);
				cloeseAlarm.click();
				Thread.sleep(2000);
				yesCloseAlarm.click();
				Thread.sleep(2000);
				System.out.println(GREEN + "Alarm no-" + i + " closed successfully");
				totalAlarms++;

			}

		}
		System.out.println(GREEN + "Total alarms closed from monitor: " + totalAlarms);
		driver.close();
		driver.switchTo().window(parentWindow);

	}

}
