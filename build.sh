#!/data/data/com.termux/files/usr/bin/sh
echo "XPAY build helper"
echo "This script only prints the commands you need to run in Termux."
echo "1) Install packages: pkg install openjdk-17 git wget unzip" 
echo "2) Ensure Android SDK & Gradle are installed (not included)." 
echo "3) Run: ./gradlew assembleDebug (requires gradle wrapper and sdk)." 
echo "If you need, I can provide a CI GitHub Actions workflow to build the APK remotely instead."
