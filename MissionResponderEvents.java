package events;

import io.appium.java_client.MobileBy;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

import org.apache.poi.ss.formula.functions.T;
import org.esri.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.python.antlr.ast.Exec;
import org.testng.Assert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.awt.Color;
import java.util.List;
import java.util.Random;

import static util.MissionResponderLocators.*;
import static util.MissionResponderLocators.CHAT_SEARCH_SCROLLABLE;
import static util.MissionResponderLocators.RETURN_TO_MISSION;
import static util.MissionResponderLocators.TRACK_VIEW_1_CHAT_TILE;


public class MissionResponderEvents extends BaseTest {

    private static final Logger logger = LogManager.getLogger(MissionResponderEvents.class);

    // Constants for swipe actions
    private static final int START_X = 1000;
    private static final int START_Y = 500;
    private static final int END_X = 100;
    private static final int END_Y = 500;

    static Random rand = new Random();


    public static int getRandomNumber(int min, int max) {
        return rand.nextInt(max - min + 1) + min; // inclusive range [min, max]
    }



    /**
     * **DO NOT MODIFY THIS METHOD**
     * waitUntil waits until a WebElement is visible in the Appium Inspector, then returns that WebElement.
     * This method helps verify that UI elements are present before interacting with them.
     */
    public static WebElement waitUntil(By locator) {
        WebDriverWait webDriverWait = new WebDriverWait(getDriver(), 20);
        return webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // ----------------------------------------
    // START YOUR TEST EVENT METHODS FROM HERE
    // ----------------------------------------

    /**
     * **START HERE: Modify or add new test event methods**
     * This is a standard UI interaction test.
     * - You can copy and paste this method to create new event-based tests.
     * - Modify only the test event methods (e.g., `testing()`).
     * - DO NOT modify core framework functions like `waitUntil()` or swipe constants.
     */
    public static void testing() throws InterruptedException {


        try {
            // Clicking on different UI elements after ensuring they are visible
            waitUntil(By.xpath(ENTERPRISE_LOGIN_BUTTON)).click();
            WebElement urlField = waitUntil(By.className(ENTERPRISE_URL_FIELD));
            urlField.click();
            urlField.sendKeys("https://rpubs22501.ags.esri.com/portal/");
            waitUntil(By.xpath(ENTERPRISE_URL_SUBMIT_BUTTON)).click();
            waitUntil(By.xpath(PORTAL_USERNAME)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(PORTAL_USERNAME)).sendKeys("viewer1");
            waitUntil(By.xpath(PORTAL_PASSWORD)).click();
            waitUntil(By.xpath(PORTAL_PASSWORD)).sendKeys("portalpassword01");
            Thread.sleep(2000);
            waitUntil(By.xpath(PORTAL_SIGN_IN)).click();



            try {
                WebElement viewerErrMessage = waitUntil(By.xpath(VIEWER_LOGON_ERROR));
                Assert.assertTrue(viewerErrMessage.isDisplayed());
                System.out.println("✅ Error message displayed correctly.");
            } catch (TimeoutException e) {
                Assert.fail("❌ Error message did not appear after invalid login.");
            }
            waitUntil(By.xpath(BACK_BUTTON)).click();

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Element not found or not interactable: " + e.getMessage());// Consider replacing with logging for better debugging
        }
    }

    public static void CancelLoginTesting() throws InterruptedException {
        try {
            // Clicking on different UI elements after ensuring they are visible
            waitUntil(By.xpath(ENTERPRISE_LOGIN_BUTTON)).click();
            WebElement urlField = waitUntil(By.className(ENTERPRISE_URL_FIELD));
            urlField.click();
            urlField.sendKeys("https://rpubs22501.ags.esri.com/portal/");
            waitUntil(By.xpath(ENTERPRISE_URL_SUBMIT_BUTTON)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(PORTAL_CANCEL_BUTTON)).click();
            try {
                WebElement PortalURLPage = waitUntil(By.xpath(PORTAL_ENTER_URL_TEXT));
                Assert.assertTrue(PortalURLPage.isDisplayed());
                System.out.println("Returned to Portal Config page after pressing cancel.");
            } catch (TimeoutException e) {
                Assert.fail("❌ Did not return to Portal Config page after pressing cancel.");
            }
            waitUntil(By.xpath(BACK_BUTTON)).click();
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Element not found or not interactable: " + e.getMessage());// Consider replacing with logging for better debugging
        }
    }

    public static void BlankUsernameAndPasswordFieldsTesting() throws InterruptedException {
        try {
            // Clicking on different UI elements after ensuring they are visible
            waitUntil(By.xpath(ENTERPRISE_LOGIN_BUTTON)).click();
            WebElement urlField = waitUntil(By.className(ENTERPRISE_URL_FIELD));
            urlField.click();
            urlField.sendKeys("https://rpubs22501.ags.esri.com/portal/");
            waitUntil(By.xpath(ENTERPRISE_URL_SUBMIT_BUTTON)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(PORTAL_SIGN_IN)).click();
            Thread.sleep(2000);
            try {
                WebElement NoUsernameErr = waitUntil(By.xpath(NO_USERNAME_ENTERED_ERROR));
                WebElement NoPasswordErr = waitUntil(By.xpath(NO_PASSWORD_ENTERED_ERROR));
                Assert.assertTrue(NoUsernameErr.isDisplayed() && NoPasswordErr.isDisplayed());
                System.out.println("Error Messages popped up when submitting with no username or password entered");
            } catch (TimeoutException e) {
                Assert.fail("❌ No error messages displayed when submitting with no username or password entered");
            }




        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Element not found or not interactable: " + e.getMessage());// Consider replacing with logging for better debugging
        }
    }

    public static void InvalidLoginTest() throws InterruptedException {


        try {
            // Clicking on different UI elements after ensuring they are visible

            waitUntil(By.xpath(PORTAL_USERNAME)).click();
            Thread.sleep(3000);
            PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger2, 1);
            tap.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 540, 1200));
            tap.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(tap));
            waitUntil(By.xpath(PORTAL_USERNAME)).sendKeys("viewer");
            waitUntil(By.xpath(PORTAL_PASSWORD)).click();
            waitUntil(By.xpath(PORTAL_PASSWORD)).sendKeys("portal");
            waitUntil(By.xpath(PORTAL_SIGN_IN)).click();

            try {
                WebElement InvalidLoginErrMessage = waitUntil(By.xpath(INVALID_LOGIN));
                Assert.assertTrue(InvalidLoginErrMessage.isDisplayed());
                System.out.println("✅ Error message displayed correctly.");
            } catch (TimeoutException e) {
                Assert.fail("❌ Error message did not appear after invalid login.");
            }


        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Element not found or not interactable: " + e.getMessage());// Consider replacing with logging for better debugging
        }


    }

    public static void ValidLoginTest() throws InterruptedException {


        try {
            // Clicking on different UI elements after ensuring they are visible
            waitUntil(By.xpath(PORTAL_USERNAME)).click();
            waitUntil(By.xpath(PORTAL_USERNAME)).sendKeys("gisproadv2");
            getDriver().hideKeyboard();
            waitUntil(By.xpath(PORTAL_PASSWORD)).click();
            waitUntil(By.xpath(PORTAL_PASSWORD)).sendKeys("portalpassword01");
            getDriver().hideKeyboard();
            waitUntil(By.xpath(PORTAL_SIGN_IN)).click();
            waitUntil(By.xpath(PORTAL_SIGN_IN)).click();

            Thread.sleep(2000);

            try {
                WebElement HomePageScreen = waitUntil(By.xpath(HOME_PAGE_SCREEN));
                Assert.assertTrue(HomePageScreen.isDisplayed());
                System.out.println("✅ Login was successful.");
            } catch (TimeoutException e) {
                Assert.fail("❌ Successful Login did not go to homepage");
            }

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Element not found or not interactable: " + e.getMessage());// Consider replacing with logging for better debugging
        }


    }

    public static void NoChatsTest() throws InterruptedException {


        try {

            waitUntil(By.xpath(NON_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();

            try {
                WebElement NoChatsMessage = waitUntil(By.xpath(NO_CHATS_TO_DISPLAY));
                WebElement AddChatButton = waitUntil(By.xpath((ADD_CHAT_BUTTON)));
                Assert.assertTrue(NoChatsMessage.isDisplayed() && AddChatButton.isDisplayed());
                System.out.println("✅ No Chats message displayed.");
            } catch (TimeoutException e) {
                Assert.fail("No Chats message did not display.");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Element not found or not interactable: " + e.getMessage());// Consider replacing with logging for better debugging
        }


    }



    public static void AddNewChat() throws InterruptedException {


        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            waitUntil(By.xpath(ADD_CHAT_BUTTON)).click();
            waitUntil(By.xpath(NEW_CHAT_MEMBER)).click();
            try {
                WebElement ChatBox = waitUntil(By.xpath(CHAT_BOX));
                Assert.assertTrue(ChatBox.isDisplayed());
                System.out.println("✅ New Chat was added.");
            } catch (TimeoutException e) {
                Assert.fail("No New Chats were added.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Element not found or not interactable: " + e.getMessage());// Consider replacing with logging for better debugging
        }
        ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
        Thread.sleep(3000);
        ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
        Thread.sleep(3000);


    }

    public static void ChatDetails() throws InterruptedException {


        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            waitUntil(By.xpath(ADD_CHAT_BUTTON)).click();
            waitUntil(By.xpath(CREATOR_DEFAULT_CHAT)).click();
            Thread.sleep(3000);
            waitUntil(By.xpath(CHAT_HEADER)).click();
            try {
                WebElement ChatDetails = waitUntil(By.xpath(CHAT_DETAILS_SCREEN));
                Assert.assertTrue(ChatDetails.isDisplayed());
                System.out.println("✅ Chat details screen shown.");
            } catch (TimeoutException e) {
                Assert.fail("Chat details screen not shown");
            }

            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Element not found or not interactable: " + e.getMessage());// Consider replacing with logging for better debugging
        }

    }

    public static void NewTask() throws InterruptedException {


        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(TASK_LIST_BUTTON)).click();
            try {
                WebElement NewTask = waitUntil(By.xpath(ASSIGNED_TASK));
                Assert.assertTrue(NewTask.isDisplayed());
                System.out.println("✅ Chat details screen shown.");
            } catch (TimeoutException e) {
                Assert.fail("Chat details screen not shown");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Element not found or not interactable: " + e.getMessage());// Consider replacing with logging for better debugging
        }
        ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
        Thread.sleep(3000);

    }

    public static void ChatSearch() throws InterruptedException {


        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            waitUntil(By.xpath(ADD_CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).click();
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).sendKeys("Creator Default");
            try {
                WebElement CreatorDefaultTile = waitUntil(By.xpath(CREATOR_DEFAULT_CHAT));
                Assert.assertTrue(CreatorDefaultTile.isDisplayed());
                System.out.println("✅ Creator Default is shown in search.");
            } catch (TimeoutException e) {
                Assert.fail("Creator Default account not shown");
            }
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).clear();
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).click();
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).sendKeys("CreatorDefault");
            try {
                WebElement CreatorDefaultTile = waitUntil(By.xpath(CREATOR_DEFAULT_CHAT));
                Assert.assertTrue(CreatorDefaultTile.isDisplayed());
                System.out.println("✅ Creator Default is shown in search.");
            } catch (TimeoutException e) {
                Assert.fail("Creator Default account not shown");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);


        } catch (Exception e) {
            e.printStackTrace();// Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void AddChatMembersFromSearch() throws InterruptedException {


        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            waitUntil(By.xpath(ADD_CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).click();
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).sendKeys("Creator Default");
            waitUntil(By.xpath(CREATOR_DEFAULT_CHAT)).click();
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).click();
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).sendKeys("mission responder4");
            waitUntil(By.xpath(DISCONNECTED)).click();
            Thread.sleep(3000);
            waitUntil(By.xpath(CHAT_BOX)).click();
            waitUntil(By.xpath(CHAT_BOX)).click();
            try {
                WebElement NewMessagePrompt = waitUntil(By.xpath(FIRST_MESSAGE));
                Assert.assertTrue(NewMessagePrompt.isDisplayed());
                System.out.println("✅ Chat shows new chat room when starting a chat with no history");
            } catch (TimeoutException e) {
                Assert.fail("New chat room message not shown");
            }
            waitUntil(By.xpath(TRACK_VIEW_1_CHAT_TILE)).click();
            try {
                WebElement PreviousChats = waitUntil(By.xpath(CHAT_MESSAGE));
                Assert.assertTrue(PreviousChats.isDisplayed());
                System.out.println("✅ Previous chats are shown when adding a member with chat history");
            } catch (TimeoutException e) {
                Assert.fail("No previous chats are shown when adding a member with history");
            }
            waitUntil(By.xpath(CREATOR_DEFAULT_PILL)).click();
            try {
                WebElement NewChatScreen = waitUntil(By.xpath(NEW_CHAT_SCREEN));
                Assert.assertTrue(NewChatScreen.isDisplayed());
                System.out.println("✅ New Chat Screen is shown when no members are added");
            } catch (TimeoutException e) {
                Assert.fail("New chat screen is not shown when no members are added");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);


        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void LargeMessageSend() throws InterruptedException {


        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            waitUntil(By.xpath(ADD_CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).click();
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).sendKeys("Creator Default");
            waitUntil(By.xpath(MISSION_MANAGER_CHAT_TILE)).click();
            waitUntil(By.xpath(FIELD_WORKER_CHAT_TILE)).click();



            waitUntil(By.xpath(CREATOR_DEFAULT_CHAT)).click();


            try {
                WebElement NewChatScreen = waitUntil(By.xpath(NEW_CHAT_SCREEN));
                Assert.assertTrue(NewChatScreen.isDisplayed());
                System.out.println("✅ New Chat Screen is shown when no members are added");
            } catch (TimeoutException e) {
                Assert.fail("New chat screen is not shown when no members are added");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);


        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void SendImageTest() throws InterruptedException {


        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            waitUntil(By.xpath(ADD_CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).click();
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).sendKeys("Creator Default");
            waitUntil(By.xpath(CREATOR_DEFAULT_CHAT)).click();
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).click();
            waitUntil(By.xpath(ADD_ATTACHMENT_CHAT)).click();
            waitUntil(By.xpath(ADD_IMAGE_BUTTON)).click();
            waitUntil(By.xpath(TAKE_PHOTO_OPTION)).click();
            waitUntil(MobileBy.AccessibilityId(TAKE_PICTURE)).click();
            waitUntil(MobileBy.AccessibilityId(ACCEPT_PICTURE)).click();

            try {
                WebElement AttachedImage = waitUntil(By.xpath(ATTACHED_IMAGE));
                Assert.assertTrue(AttachedImage.isDisplayed());
                System.out.println("✅ New Chat Screen is shown when no members are added");
            } catch (TimeoutException e) {
                Assert.fail("New chat screen is not shown when no members are added");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void AttachImageTest() throws InterruptedException {


        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            waitUntil(By.xpath(ADD_CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).click();
            waitUntil(By.xpath(CREATE_CHAT_FIELD)).sendKeys("Creator Default");
            waitUntil(By.xpath(CREATOR_DEFAULT_CHAT)).click();
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).click();
            waitUntil(By.xpath(ADD_ATTACHMENT_CHAT)).click();
            waitUntil(By.xpath(ADD_IMAGE_BUTTON)).click();
            waitUntil(By.xpath(CHOOSE_PHOTO)).click();
            waitUntil(By.xpath(IMAGE)).click();
            waitUntil(By.id(ADD_PHOTOS_BUTTON)).click();


            try {
                WebElement AttachedImage = waitUntil(By.xpath(ATTACHED_IMAGE));
                Assert.assertTrue(AttachedImage.isDisplayed());
                System.out.println("✅ New Chat Screen is shown when no members are added");
            } catch (TimeoutException e) {
                Assert.fail("New chat screen is not shown when no members are added");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void AttachImageAndTextTest() throws InterruptedException {

        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(TRACK_VIEW_1_CHAT_TILE)).click();
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).click();
            waitUntil(By.xpath(ADD_ATTACHMENT_CHAT)).click();
            waitUntil(By.xpath(ADD_IMAGE_BUTTON)).click();
            waitUntil(By.xpath(CHOOSE_PHOTO)).click();
            waitUntil(By.xpath(IMAGE)).click();
            waitUntil(By.id(ADD_PHOTOS_BUTTON)).click();
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).click();
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).sendKeys("test");
            waitUntil(By.xpath(SEND_CHAT_BUTTON)).click();

            try {
                WebElement AttachedImage = waitUntil(By.xpath(TEST_IMAGE));
                WebElement TestText = waitUntil(By.xpath(TEST_TEXT));
                Assert.assertTrue(AttachedImage.isDisplayed() && TestText.isDisplayed());
                System.out.println("✅ New Chat Screen is shown when no members are added");
            } catch (TimeoutException e) {
                Assert.fail("New chat screen is not shown when no members are added");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void TeamPlusOneChatTest() throws InterruptedException {

        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            waitUntil(By.xpath(ADD_CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(TEAM_CREATOR)).click();
            Thread.sleep(3000);
            waitUntil(By.xpath(GIS_PROFESSIONAL_STANDARD_ALLAPPS)).click();
            Thread.sleep(3000);
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).click();
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).sendKeys("test");
            waitUntil(By.xpath(SEND_CHAT_BUTTON)).click();
            Thread.sleep(3000);

            try {
                WebElement TeamPlusOneName = waitUntil(By.xpath(TEAM_PLUS_ONE_CHAT_NAME));
                WebElement TestText = waitUntil(By.xpath(TEST_TEXT));
                Assert.assertTrue(TeamPlusOneName.isDisplayed() && TestText.isDisplayed());
                System.out.println("✅ New Chat Screen is shown when no members are added");
            } catch (TimeoutException e) {
                Assert.fail("New chat screen is not shown when no members are added");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void UpdateTask() throws InterruptedException {

        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(TASK_TAB)).click();
            waitUntil(By.xpath(TASK)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(EDIT_STATUS_BUTTON)).click();
            waitUntil(By.xpath(IN_PROGRESS_BUTTON)).click();
            waitUntil(By.xpath(UPDATE_TASK_BUTTON)).click();
            waitUntil(By.xpath(SUCCESSFUL_UPDATE_OK)).click();
            waitUntil(By.xpath(EXIT_TASK_UPDATE_SCREEN)).click();
            try {
                WebElement InProgressStatus = waitUntil(By.xpath(IN_PROGRESS_STATUS));
                Assert.assertTrue(InProgressStatus.isDisplayed());
                System.out.println("✅ New Chat Screen is shown when no members are added");
            } catch (TimeoutException e) {
                Assert.fail("New chat screen is not shown when no members are added");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void ViewCreatedReports() throws InterruptedException {

        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(REPORT_TAB)).click();
            waitUntil(By.xpath(VIEW_ALL_TAB)).click();

            try {
                WebElement ReportCreated = waitUntil(By.xpath(REPORT_CREATED));
                WebElement ReportAuthor = waitUntil(By.xpath(REPORT_AUTHOR));
                Assert.assertTrue(ReportAuthor.isDisplayed() && ReportCreated.isDisplayed());
                System.out.println("✅ New Chat Screen is shown when no members are added");
            } catch (TimeoutException e) {
                Assert.fail("New chat screen is not shown when no members are added");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void ViewEmptyCreatedReports() throws InterruptedException {

        try {
            waitUntil(By.xpath(NON_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(REPORT_TAB)).click();
            waitUntil(By.xpath(VIEW_ALL_TAB)).click();

            try {
                WebElement BlankReportTab = waitUntil(By.xpath(BLANK_REPORT_TAB));
                Assert.assertTrue(BlankReportTab.isDisplayed());
                System.out.println("✅ New Chat Screen is shown when no members are added");
            } catch (TimeoutException e) {
                Assert.fail("New chat screen is not shown when no members are added");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void ViewReportDetails() throws InterruptedException {

        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(REPORT_TAB)).click();
            waitUntil(By.xpath(VIEW_ALL_TAB)).click();
            waitUntil(By.xpath(REPORT_CREATED)).click();

            try {
                WebElement ReportOpen = waitUntil(By.xpath(CREATED_REPORT_OPEN));
                Assert.assertTrue(ReportOpen.isDisplayed());
                System.out.println("✅ New Chat Screen is shown when no members are added");
            } catch (TimeoutException e) {
                Assert.fail("New chat screen is not shown when no members are added");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void MultipleChatTypes() throws InterruptedException {

        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            Thread.sleep(3000);
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 540, 1400));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 540, 1100));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe));
            Thread.sleep(5000);

            try {
                WebElement JustTextPreview = waitUntil(By.xpath(TEXT_ONLY_PREVIEW));
                Assert.assertTrue(JustTextPreview.isDisplayed());
                System.out.println("✅ Text only chat displays correctly");

            } catch (Exception e) {
                Assert.fail("Text only chat not displayed");
            }

            try {
                WebElement TextAndSketchPreview = waitUntil(By.xpath(SKETCH_AND_TEXT_PREVIEW));
                WebElement SketchSymbol = waitUntil(By.xpath(SKETCH_AND_TEXT_SYMBOL));
                Assert.assertTrue(TextAndSketchPreview.isDisplayed() && SketchSymbol.isDisplayed());
                System.out.println("✅ Text and Sketch chat displays correctly");

            } catch (Exception e) {
                Assert.fail("Text and sketch chat not displayed");
            }
            try {
                WebElement SketchPreview = waitUntil(By.xpath(SKETCH_ONLY_PREVIEW));
                WebElement SketchSymbol = waitUntil(By.xpath(SKETCH_ONLY_SYMBOL));
                Assert.assertTrue(SketchPreview.isDisplayed() && SketchSymbol.isDisplayed());
                System.out.println("✅  Sketch chat displays correctly");

            } catch (Exception e) {
                Assert.fail("Sketch chat not displayed");
            }
            try {
                WebElement ImageAndSketchPreview = waitUntil(By.xpath(SKETCH_AND_IMAGE_PREVIEW));
                WebElement ImageAndSketchSymbol = waitUntil(By.xpath(IMAGE_AND_SKETCH_ICON_1));
                Assert.assertTrue(ImageAndSketchPreview.isDisplayed() && ImageAndSketchSymbol.isDisplayed());
                System.out.println("✅ Image and sketch chat displays correctly");

            } catch (Exception e) {
                Assert.fail("Image and sketch chat not displayed");
            }
            try {
                WebElement ImageAndTextPreview = waitUntil(By.xpath(IMAGE_AND_TEXT_PREVIEW));
                WebElement ImageAndTextSymbol = waitUntil(By.xpath(IMAGE_ICON_1));
                Assert.assertTrue(ImageAndTextPreview.isDisplayed() && ImageAndTextSymbol.isDisplayed());
                System.out.println("✅ Image and text chat displays correctly");

            } catch (Exception e) {
                Assert.fail("Image and text chat not displayed");
            }
            try {
                WebElement ImagePreview = waitUntil(By.xpath(IMAGE_ONLY_PREVIEW));
                WebElement ImageSymbol = waitUntil(By.xpath(IMAGE_ICON_2));
                Assert.assertTrue(ImagePreview.isDisplayed() && ImageSymbol.isDisplayed());
                System.out.println("✅ Image chat displays correctly");

            } catch (Exception e) {
                Assert.fail("Image chat not displayed");
            }
            try {
                WebElement ImageTextAndSketchPreview = waitUntil(By.xpath(TEXT_SKETCH_AND_IMAGE_PREVIEW));
                WebElement ImageTextAndSketchSymbol = waitUntil(By.xpath(IMAGE_AND_SKETCH_ICON_2));
                Assert.assertTrue(ImageTextAndSketchPreview.isDisplayed() && ImageTextAndSketchSymbol.isDisplayed());
                System.out.println("✅ Image chat displays correctly");

            } catch (Exception e) {
                Assert.fail("Image chat not displayed");
            }

            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void HalfAndFullChatScreenTest() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            Thread.sleep(3000);

            // Locate the element before swipe
            WebElement elementBeforeSwipe = waitUntil(By.xpath(CHAT_PREVIEW_SCREEN)); // Replace with actual element
            String boundsBefore = elementBeforeSwipe.getAttribute("bounds");
            System.out.println("Bounds before swipe: " + boundsBefore);

            // Swipe up
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 540, 1400));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 540, 1100));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe));
            Thread.sleep(5000);

            // Locate the same element after swipe
            WebElement elementAfterSwipe = waitUntil(By.xpath(CHAT_PREVIEW_SCREEN)); // same XPath
            String boundsAfter = elementAfterSwipe.getAttribute("bounds");
            System.out.println("Bounds after swipe: " + boundsAfter);

            // Extract the Y value of the top-left corner from the bounds string
            int topYBefore = Integer.parseInt(boundsBefore.split("[\\[\\],]")[2].trim());
            int topYAfter = Integer.parseInt(boundsAfter.split("[\\[\\],]")[2].trim());

            // Validate that Y position moved up
            if (topYBefore != 1367 || topYAfter != 338) {
                throw new AssertionError("Expected bounds to change from [0,1367] to [0,235], but got: " +
                        topYBefore + " -> " + topYAfter);
            } else {
                System.out.println("✅ Bounds changed as expected: " + topYBefore + " -> " + topYAfter);
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace(); // Consider using logging instead
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }

    public static void ChatOverflowTest() throws InterruptedException {


        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            waitUntil(By.xpath(ADD_CHAT_BUTTON)).click();
            waitUntil(By.xpath(NEW_CHAT_MEMBER)).click();
            Thread.sleep(500);
            waitUntil(By.xpath(GIS_PRO_STANDARD_DEFAULT_CHAT_TILE)).click();
            Thread.sleep(500);
            waitUntil(By.xpath(FIELD_WORKER_CHAT_TILE)).click();
            Thread.sleep(500);
            waitUntil(By.xpath(CREATOR_DEFAULT_CHAT)).click();
            Thread.sleep(500);
            waitUntil(By.xpath(FIELD_WORKER2_CHAT_TILE)).click();
            Thread.sleep(500);
            waitUntil(By.className(CHAT_SEARCH_SCROLLABLE)).click();
            Thread.sleep(4000);
            try {
                WebElement recycler = waitUntil(By.className(CHAT_SEARCH_SCROLLABLE));
                String scrollable = recycler.getAttribute("scrollable");
                Assert.assertEquals(scrollable, "true");
                System.out.println("✅ Search is now scrollable.");
            } catch (TimeoutException e) {
                Assert.fail("Search bar is not scrollable.");
            }
            waitUntil(By.xpath(CREATOR_DEFAULT_PILL)).click();
            Thread.sleep(5000);
            try {
                WebElement elements = waitUntil(By.xpath(CREATOR_DEFAULT_PILL));
                Assert.assertTrue(elements.isDisplayed());
                System.out.println("✅ Pills can be deleted");
            } catch (TimeoutException e) {
                Assert.fail("Pill was not deleted");
            }

            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);



        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }


    }

    public static void ChatDownloadImageTest() throws InterruptedException {


        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            waitUntil(By.xpath(CREATOR_DEFAULT_CHAT)).click();
            Thread.sleep(4000);
            waitUntil(By.xpath(DOWNLOAD_IMAGE_BUTTON)).click();
            Thread.sleep(5000);

            try {
                WebElement DownloadedImage = waitUntil(By.xpath(DOWNLOADED_IMAGE));
                Assert.assertTrue(DownloadedImage.isDisplayed());
                System.out.println("✅ Image was successfully downloaded.");
            } catch (TimeoutException e) {
                Assert.fail("Image was not downloaded successfully");
            }

            waitUntil(By.xpath(DOWNLOADED_IMAGE_CHAT)).click();

            try {
                WebElement DownloadedImageViewer = waitUntil(By.id(DOWNLOADED_IMAGE_VIEWER));
                Assert.assertTrue(DownloadedImageViewer.isDisplayed());
                System.out.println("✅ Image was successfully downloaded.");
            } catch (TimeoutException e) {
                Assert.fail("Image was not downloaded successfully");
                ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
                Thread.sleep(3000);
                ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
                Thread.sleep(3000);
            }

            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }


    }

    public static void NewTaskFullScreen() throws InterruptedException {


        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(TASK_LIST_BUTTON)).click();
            Thread.sleep(2000);

            WebElement elementBeforeSwipe = waitUntil(By.xpath(TASK_SCREEN));
            String boundsBefore = elementBeforeSwipe.getAttribute("bounds");
            System.out.println("Bounds before swipe: " + boundsBefore);

            // Swipe up
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 540, 1400));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 540, 1100));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe));
            Thread.sleep(5000);

            // Locate the same element after swipe
            WebElement elementAfterSwipe = waitUntil(By.xpath(TASK_SCREEN)); // same XPath
            String boundsAfter = elementAfterSwipe.getAttribute("bounds");
            System.out.println("Bounds after swipe: " + boundsAfter);

            // Extract the Y value of the top-left corner from the bounds string
            int topYBefore = Integer.parseInt(boundsBefore.split("[\\[\\],]")[2].trim());
            int topYAfter = Integer.parseInt(boundsAfter.split("[\\[\\],]")[2].trim());

            // Validate that Y position moved up
            if (topYBefore != 1367 || topYAfter != 338) {
                throw new AssertionError("Expected bounds to change from [0,1367] to [0,235], but got: " +
                        topYBefore + " -> " + topYAfter);
            } else {
                System.out.println("✅ Bounds changed as expected: " + topYBefore + " -> " + topYAfter);
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void ViewSketchDetails() throws InterruptedException {

        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            Thread.sleep(2000);
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 540, 1400));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 540, 1100));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe));
            waitUntil(By.xpath(SKETCH_CHAT_ROOM)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(SKETCH_PILL)).click();
            Thread.sleep(3000);
            try {
                WebElement GisProAdvTaskName = waitUntil(By.xpath(GIS_PRO_ADV_TASK_NAME));
                WebElement TaskDateAndTime = waitUntil(By.xpath(TASK_DATE_AND_TIME));
                WebElement TaskCoordinates = waitUntil(By.xpath(TASK_COORDINATES));
                WebElement OpenChatButton = waitUntil(By.xpath(OPEN_CHAT_BUTTON));
                WebElement UserAvatar = waitUntil(By.xpath(USER_AVATAR));
                Assert.assertTrue(
                        GisProAdvTaskName.isDisplayed() &&
                                TaskDateAndTime.isDisplayed() &&
                                TaskCoordinates.isDisplayed() &&
                                OpenChatButton.isDisplayed() &&
                                UserAvatar.isDisplayed()
                );
                System.out.println("✅ Image was successfully downloaded.");
            } catch (TimeoutException e) {
                Assert.fail("Image was not downloaded successfully");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void CheckReportTab() throws InterruptedException {

        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(REPORT_BUTTON)).click();
            Thread.sleep(2000);
            try {
                WebElement ReportPage = waitUntil(By.xpath(REPORT_PAGE));
                WebElement Report_Button = waitUntil(By.xpath(REPORT_BUTTON));
                Assert.assertTrue(
                        ReportPage.isDisplayed() && Report_Button.isDisplayed()
                );
                System.out.println("✅ Image was successfully downloaded.");
            } catch (TimeoutException e) {
                Assert.fail("Image was not downloaded successfully");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }

    }

    public static void AttachedImagesScrollable() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep((5000));
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(TRACK_VIEW_1_CHAT_TILE)).click();
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).click();
            waitUntil(By.xpath(ADD_ATTACHMENT_CHAT)).click();
            waitUntil(By.xpath(ADD_IMAGE_BUTTON)).click();
            waitUntil(By.xpath(CHOOSE_PHOTO)).click();
            Thread.sleep(5000);



            Thread.sleep(5000);
            waitUntil(By.xpath(ATTACHED_IMAGE_1)).click();
            waitUntil(By.xpath(ATTACHED_IMAGE_2)).click();
            waitUntil(By.xpath(ATTACHED_IMAGE_3)).click();
            waitUntil(By.xpath(ATTACHED_IMAGE_4)).click();
            waitUntil(By.xpath(ATTACHED_IMAGE_5)).click();
            waitUntil(By.xpath(ATTACHED_IMAGE_6)).click();
            waitUntil(By.xpath(ATTACHED_IMAGE_7)).click();
            waitUntil(By.xpath(ATTACHED_IMAGE_8)).click();
            waitUntil(By.xpath(ATTACHED_IMAGE_9)).click();
            waitUntil(By.xpath(ATTACHED_IMAGE_10)).click();
            waitUntil(By.id(ADD_PHOTOS_BUTTON)).click();
            Thread.sleep(3000);

            try {
                WebElement recycler = getDriver().findElement(By.xpath(ATTACHED_IMAGE_SCROLLER));
                String scrollable = recycler.getAttribute("scrollable");
                Assert.assertEquals(scrollable, "true");
                System.out.println("✅ Selected images are now scrollable.");
            } catch (TimeoutException e) {
                Assert.fail("Selected images are not scrollable.");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }

    public static void FreehandImagesText() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep((5000));
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(TRACK_VIEW_1_CHAT_TILE)).click();
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).click();
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).sendKeys("test");
            waitUntil(By.xpath(ADD_ATTACHMENT_CHAT)).click();
            waitUntil(By.xpath(ADD_IMAGE_BUTTON)).click();
            waitUntil(By.xpath(CHOOSE_PHOTO)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(ATTACHED_IMAGE_3)).click();
            waitUntil(By.id(ADD_PHOTOS_BUTTON)).click();
            Thread.sleep(3000);
            waitUntil(By.xpath(ADD_ATTACHMENT_CHAT)).click();
            waitUntil(By.xpath(ADD_IMAGE_BUTTON)).click();
            waitUntil(By.xpath(TAKE_PHOTO_OPTION)).click();
            waitUntil(MobileBy.AccessibilityId(TAKE_PICTURE)).click();
            waitUntil(MobileBy.AccessibilityId(ACCEPT_PICTURE)).click();
            Thread.sleep(3000);
            waitUntil(By.xpath(SKETCH_BUTTON)).click();
            waitUntil(By.xpath(FREEHAND_SKETCH_OPTION)).click();
            Thread.sleep(3000);


            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 540, 1600));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 540, 1100));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe));

            waitUntil(By.xpath(APPROVE_SKETCH_BUTTON)).click();
            Thread.sleep(3000);
            waitUntil(By.xpath(SEND_CHAT_BUTTON)).click();
            Thread.sleep(5000);


            try {
                WebElement SketchPill = waitUntil(By.xpath(SKETCH_PILL));
                WebElement FirstImage = waitUntil(By.xpath(SENT_CHOSEN_IMAGE));
                WebElement SecondImage = waitUntil(By.xpath(SENT_CAPTURED_IMAGE));
                WebElement TestText = waitUntil(By.xpath(TEST_TEXT));
                Assert.assertTrue(SketchPill.isDisplayed() && FirstImage.isDisplayed() && SecondImage.isDisplayed() && TestText.isDisplayed());
                System.out.println("✅ Selected images are now scrollable.");
            } catch (TimeoutException e) {
                Assert.fail("Selected images are not scrollable.");
            }

            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());

        }
    }

    public static void PointSketch() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep((5000));
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(TRACK_VIEW_1_CHAT_TILE)).click();
            waitUntil(By.xpath(ADD_ATTACHMENT_CHAT)).click();
            Thread.sleep(3000);
            waitUntil(By.xpath(SKETCH_BUTTON)).click();
            waitUntil(By.xpath(ADD_POINT_SKETCH)).click();
            Thread.sleep(4000);
            waitUntil(By.xpath(SKETCH_BACK_BUTTON)).click();

            try {
                WebElement ChatRoom = waitUntil(By.xpath(TRACK_VIEW_1_CHAT_TILE));
                Assert.assertTrue(ChatRoom.isDisplayed());
                System.out.println("✅ Selected images are now scrollable.");
            } catch (TimeoutException e) {
                Assert.fail("Selected images are not scrollable.");
            }

            waitUntil(By.xpath(SKETCH_BUTTON)).click();
            waitUntil(By.xpath(ADD_POINT_SKETCH)).click();
            Thread.sleep(4000);


            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger, 1);
            tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 540, 900));
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(tap));

            Thread.sleep(3000);

            waitUntil(By.xpath(CHOOSE_COLOR_POINT)).click();
            waitUntil(By.xpath(ORANGE_COLOR_OPTION)).click();

            File screenshot = getDriver().getScreenshotAs(OutputType.FILE);
            BufferedImage img = ImageIO.read(screenshot);

            // Target pixel
            int x = 540;
            int y = 900;

            Color actualColor = new Color(img.getRGB(x, y));
            Color expectedColor = new Color(255, 197, 0); // adjust this

            if (!actualColor.equals(expectedColor)) {
                throw new AssertionError("Expected color: " + expectedColor + ", but got: " + actualColor);
            }

            Thread.sleep(3000);

            waitUntil(By.xpath(APPROVE_SKETCH_BUTTON)).click();


            waitUntil(By.xpath(SEND_CHAT_BUTTON)).click();

            try {
                WebElement SentSketch = waitUntil(By.xpath(SENT_SKETCH));
                Assert.assertTrue(SentSketch.isDisplayed());
                System.out.println("✅ Selected images are now scrollable.");
            } catch (TimeoutException e) {
                Assert.fail("Selected images are not scrollable.");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }

    public static void FreehandSketch() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep((5000));
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(TRACK_VIEW_1_CHAT_TILE)).click();
            waitUntil(By.xpath(ADD_ATTACHMENT_CHAT)).click();
            Thread.sleep(3000);
            waitUntil(By.xpath(SKETCH_BUTTON)).click();
            waitUntil(By.xpath(FREEHAND_SKETCH_OPTION)).click();
            Thread.sleep(4000);
            waitUntil(By.xpath(SKETCH_BACK_BUTTON)).click();

            try {
                WebElement ChatRoom = waitUntil(By.xpath(TRACK_VIEW_1_CHAT_TILE));
                Assert.assertTrue(ChatRoom.isDisplayed());
                System.out.println("✅ Selected images are now scrollable.");
            } catch (TimeoutException e) {
                Assert.fail("Selected images are not scrollable.");
            }

            waitUntil(By.xpath(SKETCH_BUTTON)).click();
            waitUntil(By.xpath(FREEHAND_SKETCH_OPTION)).click();
            Thread.sleep(7000);


            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 640, 1400));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 640, 900));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe));

            Thread.sleep(5000);

            MobileElement elementToCheck = getDriver().findElement(By.xpath("//android.widget.HorizontalScrollView/android.widget.ImageView[1]"));

            // Get the 'bounds' attribute (returns string like "[0,1367][1080,2190]")
            String bounds = elementToCheck.getAttribute("bounds");
            System.out.println("Element bounds: " + bounds);

            // Define the expected bounds string
            String expectedBounds = "[531,2071][594,2134]";

            // Conditional click based on bounds
            if (bounds != null && bounds.trim().equals(expectedBounds)) {
                System.out.println("Bounds matched, clicking first item...");
                waitUntil(By.xpath(CHOOSE_COLOR_FREEHAND)).click();
            } else {
                System.out.println("Bounds did not match, clicking alternative...");
                waitUntil(By.xpath(CHOOSE_COLOR_FREEHAND_ALT)).click();
            }


            waitUntil(By.xpath(ORANGE_COLOR_OPTION)).click();

            Thread.sleep(5000);

            PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger2, 1);
            tap.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 300, 900));
            tap.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(tap));

            Thread.sleep(3000);


            File screenshot = getDriver().getScreenshotAs(OutputType.FILE);
            BufferedImage img = ImageIO.read(screenshot);

            // Target pixel
            int x = 640;
            int y = 1200;

            Color actualColor = new Color(img.getRGB(x, y));
            Color expectedColor = new Color(255, 197, 0); // adjust this

            if (!actualColor.equals(expectedColor)) {
                throw new AssertionError("Expected color: " + expectedColor + ", but got: " + actualColor);
            }

            Thread.sleep(3000);

            waitUntil(By.xpath(APPROVE_SKETCH_BUTTON)).click();


            waitUntil(By.xpath(SEND_CHAT_BUTTON)).click();

            try {
                WebElement SentSketch = waitUntil(By.xpath(SENT_SKETCH));
                Assert.assertTrue(SentSketch.isDisplayed());
                System.out.println("✅ Selected images are now scrollable.");
            } catch (TimeoutException e) {
                Assert.fail("Selected images are not scrollable.");
            }
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());

        }
    }

    public static void SmartShape() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep((5000));
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(TRACK_VIEW_1_CHAT_TILE)).click();
            waitUntil(By.xpath(ADD_ATTACHMENT_CHAT)).click();
            Thread.sleep(3000);
            waitUntil(By.xpath(SKETCH_BUTTON)).click();
            waitUntil(By.xpath(FREEHAND_SKETCH_OPTION)).click();
            Thread.sleep(7000);


            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 640, 1400));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 680, 1300));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 700, 1150));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 680, 1000));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 640, 900));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe));

            Thread.sleep(5000);

            MobileElement elementToCheck = getDriver().findElement(By.xpath(SMART_SHAPE_BUTTON));


            String bounds = elementToCheck.getAttribute("bounds");
            System.out.println("Element bounds: " + bounds);


            String expectedBounds = "[531,2071][594,2134]";


            try {
                Assert.assertTrue(bounds != null && bounds.trim().equals(expectedBounds));
                System.out.println("Smart Shape button displayed");
                waitUntil(By.xpath(SMART_SHAPE_BUTTON)).click();
            } catch (TimeoutException e) {
                Assert.fail("Smart Shape did not display");
            }

            waitUntil(By.xpath(SKETCH_ERASE)).click();



            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);



        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());

        }
    }

    public static void ErrorMessageChat() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep((5000));
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(TRACK_VIEW_1_CHAT_TILE)).click();
            Thread.sleep(3000);
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 150, 5));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), 150, 1200));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe));

            Thread.sleep(3000);

            PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger2, 1);
            tap.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 150, 150));
            tap.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(tap));


            Thread.sleep(2000);

            waitUntil(MobileBy.AccessibilityId(CELLULAR_DATA)).click();
            waitUntil(MobileBy.AccessibilityId(WIFI)).click();


            waitUntil(By.id(NETWORK_DONE_BUTTON)).click();

            Sequence swipe2 = new Sequence(finger, 1);
            swipe2.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 150, 2390));
            swipe2.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe2.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), 150, 200));
            swipe2.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe2));

            Thread.sleep(2000);

            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).click();
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).sendKeys("test");
            waitUntil(By.xpath(SEND_CHAT_BUTTON)).click();

            try {
                WebElement NotDeliveredError = waitUntil(By.xpath(NOT_DELIVERED_ERROR));
                Assert.assertTrue(NotDeliveredError.isDisplayed());
                System.out.println("Error message displayed ✅");
            } catch (TimeoutException e) {
                Assert.fail("Error message did not display");
            }


            getDriver().perform(Arrays.asList(swipe));

            Thread.sleep(3000);

            getDriver().perform(Arrays.asList(tap));

            Thread.sleep(3000);

            waitUntil(MobileBy.AccessibilityId(CELLULAR_DATA)).click();
            waitUntil(MobileBy.AccessibilityId(WIFI)).click();


            waitUntil(By.id(NETWORK_DONE_BUTTON)).click();
            getDriver().perform(Arrays.asList(swipe2));

            waitUntil(By.className(RETURN_TO_MISSION)).click();

            Thread.sleep(3000);

            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);


        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());

        }
    }

    public static void ErrorMessageChatImageSketch() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            Thread.sleep((5000));
            waitUntil(By.xpath(CHAT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(TRACK_VIEW_APPS_CHAT_TILE)).click();
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).click();
            waitUntil(By.xpath(CHAT_BOX_EDITABLE)).sendKeys("test");
            waitUntil(By.xpath(ADD_ATTACHMENT_CHAT)).click();
            waitUntil(By.xpath(ADD_IMAGE_BUTTON)).click();
            waitUntil(By.xpath(CHOOSE_PHOTO)).click();
            Thread.sleep(5000);
            waitUntil(By.xpath(ATTACHED_IMAGE_3)).click();
            waitUntil(By.id(ADD_PHOTOS_BUTTON)).click();
            Thread.sleep(3000);
            waitUntil(By.xpath(ADD_ATTACHMENT_CHAT)).click();
            waitUntil(By.xpath(ADD_IMAGE_BUTTON)).click();
            waitUntil(By.xpath(TAKE_PHOTO_OPTION)).click();
            waitUntil(MobileBy.AccessibilityId(TAKE_PICTURE)).click();
            waitUntil(MobileBy.AccessibilityId(ACCEPT_PICTURE)).click();
            Thread.sleep(3000);
            waitUntil(By.xpath(SKETCH_BUTTON)).click();
            waitUntil(By.xpath(FREEHAND_SKETCH_OPTION)).click();
            Thread.sleep(3000);


            PointerInput finger3 = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe3 = new Sequence(finger3, 1);
            swipe3.addAction(finger3.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 540, 1600));
            swipe3.addAction(finger3.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe3.addAction(finger3.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 540, 1100));
            swipe3.addAction(finger3.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe3));

            waitUntil(By.xpath(APPROVE_SKETCH_BUTTON)).click();


            Thread.sleep(3000);
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 150, 5));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), 150, 1200));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe));

            Thread.sleep(3000);

            PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger2, 1);
            tap.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 150, 150));
            tap.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(tap));


            Thread.sleep(2000);

            waitUntil(MobileBy.AccessibilityId(CELLULAR_DATA)).click();
            waitUntil(MobileBy.AccessibilityId(WIFI)).click();


            waitUntil(By.id(NETWORK_DONE_BUTTON)).click();

            Sequence swipe2 = new Sequence(finger, 1);
            swipe2.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 150, 2390));
            swipe2.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe2.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), 150, 200));
            swipe2.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe2));

            Thread.sleep(2000);

            waitUntil(By.xpath(SEND_CHAT_BUTTON)).click();


            try {
                WebElement NotDeliveredError = waitUntil(By.xpath(NOT_DELIVERED_ERROR));
                WebElement SketchPill = waitUntil(By.xpath(SKETCH_PILL));
                WebElement FirstImage = waitUntil(By.xpath(SENT_CHOSEN_IMAGE));
                WebElement SecondImage = waitUntil(By.xpath(SENT_CAPTURED_IMAGE));
                WebElement TestText = waitUntil(By.xpath(TEST_TEXT));
                Assert.assertTrue(SketchPill.isDisplayed() && FirstImage.isDisplayed() && SecondImage.isDisplayed() && TestText.isDisplayed());
                Assert.assertTrue(NotDeliveredError.isDisplayed());
                System.out.println("Error message displayed ✅");
            } catch (TimeoutException e) {
                Assert.fail("Error message did not display");
            }


            getDriver().perform(Arrays.asList(swipe));

            Thread.sleep(3000);

            getDriver().perform(Arrays.asList(tap));

            Thread.sleep(3000);

            waitUntil(MobileBy.AccessibilityId(CELLULAR_DATA)).click();
            waitUntil(MobileBy.AccessibilityId(WIFI)).click();


            waitUntil(By.id(NETWORK_DONE_BUTTON)).click();
            getDriver().perform(Arrays.asList(swipe2));

            waitUntil(By.className(RETURN_TO_MISSION)).click();

            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }

    public static void ZoomToTask() throws InterruptedException, IOException {
        waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
        waitUntil(By.xpath(TASK_LIST_BUTTON)).click();
        Thread.sleep(4000);
        waitUntil(By.xpath(ZOOM_TO_TASK_BUTTON)).click();

        Thread.sleep(4000);

        File screenshot = getDriver().getScreenshotAs(OutputType.FILE);
        BufferedImage img = ImageIO.read(screenshot);

        // Target pixel
        int x = 540;
        int y = 750;

        Color actualColor = new Color(img.getRGB(x, y));
        Color expectedColor = new Color(159, 77, 214); // adjust this

        try {
            Assert.assertEquals(expectedColor, actualColor);
            System.out.println("Successfully zoomed to task");

        } catch (Exception e) {
            Assert.fail("Zoom to task button failed" );
        }
        ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
        Thread.sleep(3000);

    }
    public static void UpdateTaskSuccessFailure() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            waitUntil(By.xpath(TASK_LIST_BUTTON)).click();
            Thread.sleep(4000);
            waitUntil(By.xpath(TASK_2_CARD)).click();
            waitUntil(By.className(TASK_NOTES_SECTION)).click();
            waitUntil(By.className(TASK_NOTES_SECTION)).sendKeys("Test" + getRandomNumber(0,100));
            Thread.sleep(2000);
            waitUntil(By.xpath(UPDATE_TASK_BUTTON)).click();

            try {
                WebElement SuccessElement = waitUntil(By.xpath(UPDATE_SUCCESS));
                Assert.assertTrue(SuccessElement.isDisplayed());
                System.out.println("Update message appeared");
            } catch (RuntimeException e) {
                Assert.fail("Update message did not appear");
            }

            Thread.sleep(10000);
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 150, 5));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), 150, 1200));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe));

            Thread.sleep(3000);

            PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger2, 1);
            tap.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 150, 150));
            tap.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(tap));


            Thread.sleep(2000);

            waitUntil(MobileBy.AccessibilityId(CELLULAR_DATA)).click();
            waitUntil(MobileBy.AccessibilityId(WIFI)).click();


            waitUntil(By.id(NETWORK_DONE_BUTTON)).click();

            Sequence swipe2 = new Sequence(finger, 1);
            swipe2.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 150, 2390));
            swipe2.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe2.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), 150, 200));
            swipe2.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe2));


            waitUntil(By.className(TASK_NOTES_SECTION)).click();
            waitUntil(By.className(TASK_NOTES_SECTION)).sendKeys("Test" + getRandomNumber(0,100));


            Thread.sleep(2000);
            waitUntil(By.xpath(UPDATE_TASK_BUTTON)).click();


            try {
                WebElement UnsuccessfulUpdate = waitUntil(By.xpath(UPDATE_FAIL));
                Assert.assertTrue(UnsuccessfulUpdate.isDisplayed());
                System.out.println("Update not successful message appeared");

            } catch (Exception e) {
                Assert.fail("Update not successful message did not appear");
            }

            getDriver().perform(Arrays.asList(swipe));

            Thread.sleep(3000);

            getDriver().perform(Arrays.asList(tap));

            Thread.sleep(3000);

            waitUntil(MobileBy.AccessibilityId(CELLULAR_DATA)).click();
            waitUntil(MobileBy.AccessibilityId(WIFI)).click();


            waitUntil(By.id(NETWORK_DONE_BUTTON)).click();
            getDriver().perform(Arrays.asList(swipe2));

            waitUntil(By.className(RETURN_TO_MISSION)).click();

            Thread.sleep(3000);

            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);


        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());

        }
    }
    public static void DefineLocationForTask() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            waitUntil(By.xpath(TASK_LIST_BUTTON)).click();
            Thread.sleep(4000);
            waitUntil(By.xpath(TASK_2_CARD)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(SET_REPORT_LOCATION)).click();
            waitUntil(By.xpath(USE_DEVICE_LOCATION_OPTION)).click();

            try {
                WebElement DeviceLocation = waitUntil(By.xpath(DEVICE_LOCATION));
                Assert.assertTrue(DeviceLocation.isDisplayed());
                System.out.println("Successfully defined device location");
            } catch (TimeoutException e) {
                Assert.fail("Did not define device location successfully");
            }

            waitUntil(By.xpath(UPDATE_DEVICE_LOCATION)).click();
            waitUntil(By.xpath(SET_POINT_LOCATION)).click();

            Thread.sleep(10000);

            PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger2, 1);
            tap.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 400, 1200));
            tap.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(tap));

            Thread.sleep(3000);



            waitUntil(By.xpath(DONE_BUTTON_SET_POINT)).click();

            try {
                WebElement DeviceLocation = waitUntil(By.xpath(SET_POINT_LOCATION_COORDINATES));
                Assert.assertTrue(DeviceLocation.isDisplayed());
                System.out.println("Successfully edited device location");
            } catch (TimeoutException e) {
                Assert.fail("Did not edit device location successfully");
            }


            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);



        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }
    public static void SaveReport() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            waitUntil(By.xpath(TASK_LIST_BUTTON)).click();
            Thread.sleep(4000);
            waitUntil(By.xpath(TASK_3_CARD)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(SET_REPORT_LOCATION)).click();
            waitUntil(By.xpath(USE_DEVICE_LOCATION_OPTION)).click();

            waitUntil(By.xpath(EDIT_SUBJECT_REPORT)).click();
            waitUntil(By.xpath(EDIT_SUBJECT_REPORT)).sendKeys("Test" + getRandomNumber(1,100));
            Thread.sleep(1000);

            waitUntil(By.xpath(SAVE_DRAFT_BUTTON)).click();


            try {
                WebElement TaskSave = waitUntil(By.xpath(REPORT_SAVE_SUCCESS));
                Assert.assertTrue(TaskSave.isDisplayed());
                System.out.println("Successfully saved report draft");
            } catch (TimeoutException e) {
                Assert.fail("Did not save report draft successfully");
            }

            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);





        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }
    public static void SubmitReport() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            waitUntil(By.xpath(TASK_LIST_BUTTON)).click();
            Thread.sleep(4000);
            waitUntil(By.xpath(TASK_3_CARD)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(SET_REPORT_LOCATION)).click();
            waitUntil(By.xpath(USE_DEVICE_LOCATION_OPTION)).click();

            waitUntil(By.xpath(EDIT_SUBJECT_REPORT)).click();
            waitUntil(By.xpath(EDIT_SUBJECT_REPORT)).sendKeys("Test" + getRandomNumber(1,100));
            getDriver().hideKeyboard();


            Thread.sleep(3000);
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 150, 5));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), 150, 1200));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe));

            Thread.sleep(3000);

            PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger2, 1);
            tap.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 150, 150));
            tap.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(tap));


            Thread.sleep(2000);

            waitUntil(MobileBy.AccessibilityId(CELLULAR_DATA)).click();
            waitUntil(MobileBy.AccessibilityId(WIFI)).click();


            waitUntil(By.id(NETWORK_DONE_BUTTON)).click();

            Sequence swipe2 = new Sequence(finger, 1);
            swipe2.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 150, 2390));
            swipe2.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe2.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), 150, 200));
            swipe2.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe2));

            Thread.sleep(2000);



            waitUntil(By.xpath(SUBMIT_REPORT_BUTTON)).click();



            try {
                WebElement ReportFail = waitUntil(By.xpath(UPDATE_FAIL));
                Assert.assertTrue(ReportFail.isDisplayed());
                System.out.println("Report Failed to submit.");
            } catch (TimeoutException e) {
                Assert.fail("No Report error message given.");
            }

            getDriver().perform(Arrays.asList(swipe));
            Thread.sleep(3000);
            getDriver().perform(Arrays.asList(tap));
            Thread.sleep(2000);

            waitUntil(MobileBy.AccessibilityId(CELLULAR_DATA)).click();
            waitUntil(MobileBy.AccessibilityId(WIFI)).click();


            waitUntil(By.id(NETWORK_DONE_BUTTON)).click();
            getDriver().perform(Arrays.asList(swipe2));

            Thread.sleep(3000);
            waitUntil(By.className(RETURN_TO_MISSION)).click();


            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            getDriver().perform(Arrays.asList(tap));





        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }

    public static void TaskFinish() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            waitUntil(By.xpath(TASK_TAB)).click();
            waitUntil(By.xpath(TASK_3_CARD)).click();

            waitUntil(By.xpath(EDIT_STATUS)).click();
            waitUntil(By.xpath(COMPLETED_TASK_OPTION)).click();
            waitUntil(By.xpath(COMPLETE_TASK_BUTTON)).click();
            waitUntil(By.xpath(TASK_COMPLETE_OK_BUTTON)).click();
            waitUntil(By.xpath(UPDATE_SUCCESS_BACK_BUTTON)).click();

            Thread.sleep(3000);

            try {
                WebElement TaskFinished = waitUntil(By.xpath(TASK_3_CARD
                ));
                Assert.assertTrue(!TaskFinished.isDisplayed() && !TaskFinished.isEnabled());
                System.out.println("Report Failed to submit.");
            } catch (TimeoutException e) {
                Assert.fail("No Report error message given.");
            }




            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);



        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }
    public static void DefineLocationForReport() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            waitUntil(By.xpath(REPORT_BUTTON)).click();
            Thread.sleep(4000);
            waitUntil(By.xpath(ADD_REPORT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.id(USE_DEVICE_LOCATION_ID)).click();
            Thread.sleep(5000);



            try {
                WebElement DeviceLocation = waitUntil(By.xpath(DEVICE_LOCATION));
                Assert.assertTrue(DeviceLocation.isDisplayed());
                System.out.println("Successfully defined device location");
            } catch (TimeoutException e) {
                Assert.fail("Did not define device location successfully");
            }

            waitUntil(By.xpath(UPDATE_DEVICE_LOCATION)).click();
            waitUntil(By.xpath(SET_POINT_LOCATION)).click();

            Thread.sleep(10000);

            PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger2, 1);
            tap.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 400, 1200));
            tap.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(tap));

            Thread.sleep(3000);



            waitUntil(By.xpath(CANCEL_SET_LOCATION)).click();

            try {
                WebElement DeviceLocation = waitUntil(By.xpath(DEVICE_LOCATION));
                Assert.assertTrue(DeviceLocation.isDisplayed());
                System.out.println("Successfully edited device location");
            } catch (TimeoutException e) {
                Assert.fail("Did not edit device location successfully");
            }



            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);


        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }
    public static void OpenPanelFromReport() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();


            Thread.sleep(12000);




            PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger2, 1);
            tap.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 600, 800));
            tap.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(tap));

            Thread.sleep(3000);




            try {
                WebElement TSRTab = waitUntil(By.xpath(TACTICAL_SUMMARY_REPORT_CLICKED));
                Assert.assertTrue(TSRTab.isDisplayed());
                System.out.println("Successfully edited device location");
            } catch (TimeoutException e) {
                Assert.fail("Did not edit device location successfully");
            }

            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);




        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }
    public static void OpenFullPanelFromReport() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();


            Thread.sleep(8000);



            PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger2, 1);
            tap.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 600, 800));
            tap.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(tap));

            Thread.sleep(3000);




            try {
                WebElement TSRTab = waitUntil(By.xpath(TACTICAL_SUMMARY_REPORT_CLICKED));
                Assert.assertTrue(TSRTab.isDisplayed());
                System.out.println("Successfully edited device location");
            } catch (TimeoutException e) {
                Assert.fail("Did not edit device location successfully");
            }

            WebElement elementBeforeSwipe = waitUntil(By.xpath(T_S_R_TAB)); // Replace with actual element
            String boundsBefore = elementBeforeSwipe.getAttribute("bounds");
            System.out.println("Bounds before swipe: " + boundsBefore);

            // Swipe up
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 540, 1460));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 540, 1100));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            getDriver().perform(Arrays.asList(swipe));
            Thread.sleep(5000);

            // Locate the same element after swipe
            WebElement elementAfterSwipe = waitUntil(By.xpath(T_S_R_TAB)); // same XPath
            String boundsAfter = elementAfterSwipe.getAttribute("bounds");
            System.out.println("Bounds after swipe: " + boundsAfter);

            // Extract the Y value of the top-left corner from the bounds string
            int topYBefore = Integer.parseInt(boundsBefore.split("[\\[\\],]")[2].trim());
            int topYAfter = Integer.parseInt(boundsAfter.split("[\\[\\],]")[2].trim());

            // Validate that Y position moved up
            if (topYBefore != 1455 || topYAfter != 352) {
                throw new AssertionError("Expected bounds to change from [0,1455] to [0,242], but got: " +
                        topYBefore + " -> " + topYAfter);
            } else {
                System.out.println("✅ Bounds changed as expected: " + topYBefore + " -> " + topYAfter);
            }



            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);
            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);



        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }
    public static void ReportWorkflow() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            waitUntil(By.xpath(REPORT_BUTTON)).click();
            Thread.sleep(4000);
            waitUntil(By.xpath(ADD_REPORT_BUTTON)).click();
            Thread.sleep(2000);
            waitUntil(By.id(USE_DEVICE_LOCATION)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(REPORT_SUBJECT)).click();
            waitUntil(By.xpath(REPORT_SUBJECT)).sendKeys("TEST");
            getDriver().hideKeyboard();
            waitUntil(By.className(REPORT_SUBMIT)).click();

            Thread.sleep(4000);

            waitUntil(By.xpath(VIEW_ALL_REPORTS)).click();

            try {
                WebElement NewReport = waitUntil(By.xpath(NEW_REPORT));
                Assert.assertTrue(NewReport.isDisplayed());
                System.out.println("New Report Successfully Created");
            } catch (TimeoutException e) {
                Assert.fail("New Report creation failed");
            }

            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);






        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }
    public static void CustomReportWorkflow() throws InterruptedException {
        try {
            waitUntil(By.xpath(PRE_POPULATED_MISSION_TILE)).click();
            waitUntil(By.xpath(REPORT_BUTTON)).click();
            Thread.sleep(4000);
            waitUntil(By.xpath(ADD_CUSTOM_REPORT)).click();
            Thread.sleep(2000);
            waitUntil(By.id(USE_DEVICE_LOCATION)).click();
            Thread.sleep(2000);
            waitUntil(By.xpath(CUSTOM_REPORT_TEST_FIELD)).click();
            waitUntil(By.xpath(CUSTOM_REPORT_TEST_FIELD)).sendKeys("TEST");
            getDriver().hideKeyboard();
            waitUntil(By.className(REPORT_SUBMIT)).click();

            Thread.sleep(4000);

            waitUntil(By.xpath(VIEW_ALL_REPORTS)).click();


            try {
                WebElement NewReport = waitUntil(By.xpath(NEW_REPORT));
                Assert.assertTrue(NewReport.isDisplayed());
                System.out.println("New Report Successfully Created");
            } catch (TimeoutException e) {
                Assert.fail("New Report creation failed");
            }

            ((AndroidDriver<?>) getDriver()).pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(3000);








        } catch (Exception e) {
            e.printStackTrace(); // Consider replacing with logging for better debugging
            Assert.fail("Element not found or not interactable: " + e.getMessage());
        }
    }


}
