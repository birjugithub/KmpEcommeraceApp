<img width="454" height="893" alt="Screenshot 2026-02-27 at 6 52 35 PM" src="https://github.com/user-attachments/assets/f8aba979-d59f-4167-bcd5-099042f11b0a" />
<img width="490" height="898" alt="Screenshot 2026-02-27 at 6 52 59 PM" src="https://github.com/user-attachments/assets/d1e480b1-7b26-4805-bf68-3fb6c769bda0" />
<img width="445" height="888" alt="Screenshot 2026-02-27 at 6 52 11 PM" src="https://github.com/user-attachments/assets/97e145fe-e78c-4f44-9c10-bd894d79cc08" />
<img width="467" height="895" alt="Screenshot 2026-02-27 at 6 51 59 PM" src="https://github.com/user-attachments/assets/7aac2951-867d-44af-b4e6-254fb6abe9ff" />
<img width="488" height="898" alt="Screenshot 2026-02-27 at 6 51 45 PM" src="https://github.com/user-attachments/assets/bfab3b8e-7d99-4402-9bf5-8c8707f54c75" />
<img width="458" height="891" alt="Screenshot 2026-02-27 at 6 51 17 PM" src="https://github.com/user-attachments/assets/cbe6050d-9c12-48a6-88a3-746a1c6202b2" />
This is a Kotlin Multiplatform project targeting Android, iOS.

* [/composeApp](./composeApp/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./composeApp/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./composeApp/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./composeApp/src/jvmMain/kotlin)
    folder is the appropriate location.

* [/iosApp](./iosApp/iosApp) contains iOS applications. Even if you’re sharing your UI with Compose Multiplatform,
  you need this entry point for your iOS app. This is also where you should add SwiftUI code for your project.

### Build and Run Android Application

To build and run the development version of the Android app, use the run configuration from the run widget
in your IDE’s toolbar or build it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :composeApp:assembleDebug
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:assembleDebug
  ```

### Build and Run iOS Application

To build and run the development version of the iOS app, use the run configuration from the run widget
in your IDE’s toolbar or open the [/iosApp](./iosApp) directory in Xcode and run it from there.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
