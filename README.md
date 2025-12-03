XPAY Full Project (Kotlin + XML) - Termux build instructions
----------------------------------------------------------
This project is prepared to be edited with a mobile editor (Spck, QuickEdit) and built with Termux on an aarch64 device.

Steps to build (in Termux):
1. Update packages:
   pkg update && pkg upgrade
2. Install required packages:
   pkg install openjdk-17 wget unzip git
3. (Optional) Install Android SDK command line tools (if you have enough space).
   This is heavy—if you have a PC it's simpler. But Gradle may work if you have SDK already.
4. If you have Gradle and Android SDK set up, run:
   ./gradlew assembleDebug
   or
   ./gradlew assembleRelease
5. The APK will be at:
   app/build/outputs/apk/debug/app-debug.apk

Note: Building on Termux can be complex due to Android SDK dependencies. If build fails, consider transferring the project to a PC or using a CI service.

Project contains:
- NFC send/receive sample
- TokenBuilder HMAC demo
- Room skeleton
- Retrofit client placeholders
- Activity screens



Updated: FullTransactionEntity, repository, history UI, and DB integration for send/receive flows.
