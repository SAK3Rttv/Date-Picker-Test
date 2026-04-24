# Selenium: Advanced Datepicker Interaction & Iframe Handling

This project demonstrates a robust method for automating **Datepicker** widgets inside **iframes**. Instead of simple clicking, this implementation uses the **Java Calendar API** to dynamically calculate and input dates.

## 🎯 Objectives
*   **Context Switching**: Correctly handle `iframe` navigation to access embedded elements.
*   **Dynamic Date Calculation**: Use Java's `Calendar` and `SimpleDateFormat` classes to retrieve the current system date.
*   **Direct Input Interaction**: Simulate professional data entry by clearing input fields and using `Keys.TAB` to commit changes.

## 🛠️ Implementation Details
1.  **Target Website**: [JQueryUI Datepicker](https://jqueryui.com/datepicker/)
2.  **Logic Workflow**:
    *   Initialize the browser and navigate to the JQueryUI demo page.
    *   Locate and switch to the `.demo-frame` iframe.
    *   **Date Generation**: Use `Calendar.getInstance()` to fetch today's date and format it into `dd/MM/yyyy` format.
    *   **Interaction**: Click the datepicker, clear any existing text, and use `sendKeys()` to enter the formatted date string.
    *   **Verification**: Retrieve the `value` attribute from the input field to confirm the date was successfully selected.

## 🚀 How to Run

### Installation & Cloning
```bash
git clone https://github.com/SAK3Rttv/Date-Picker-Test.git
```

### Execution
1.  Open the project in **Eclipse**.
2.  Navigate to the `ch8_4` package.
3.  Right-click `DatePickerTest.java` and select **Run As > TestNG Test**.

## 💻 Code Highlight
```java
// Calculating and formatting the date dynamically
Calendar calendar = Calendar.getInstance();
SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
String formattedDate = sdf.format(calendar.getTime());

// Switching frame and sending formatted text
driver.switchTo().frame(frameElement);
dataPickerE.sendKeys(formattedDate, Keys.TAB);
```

## 📁 Project Structure
*   **Test Class**: `DatePickerTest.java`
*   **Frameworks**: Selenium WebDriver, TestNG, WebDriverManager.
