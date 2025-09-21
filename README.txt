
# Ocean Guardian Prototype

## Requirements
- Java 17 या उससे ऊपर का JDK इंस्टॉल होना चाहिए
- JavaFX SDK 20 (Download from https://openjfx.io/)

## How to Run (Windows)
1. JavaFX SDK को किसी folder में extract करें। उदाहरण:
   C:\javafx-sdk-20\

2. Command Prompt खोलें और project folder पर जाएं:
   cd C:\ocean_project\Ocean_Guardian

3. App चलाने के लिए यह command चलाएं:

   java --module-path "C:\javafx-sdk-20\lib" --add-modules javafx.controls,javafx.fxml,javafx.web -jar target\Ocean_Guardian-1.0-SNAPSHOT-jar-with-dependencies.jar

> ध्यान दें: C:\javafx-sdk-20\lib को अपने JavaFX SDK के सही path से बदलें।

## Alternate (Maven से Run करना)
अगर Maven install है तो बस यह command चलाएं:
   mvn javafx:run

