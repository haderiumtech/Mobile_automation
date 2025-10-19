# --------------------------------------------------
# Base image with Java and Maven
# --------------------------------------------------
FROM openjdk:17-jdk-slim

LABEL maintainer="Ali QA Automation Framework"
LABEL project="Appium Android + iOS Automation Framework"

# --------------------------------------------------
# Install required dependencies
# --------------------------------------------------
RUN apt-get update && \
    apt-get install -y wget unzip curl git nodejs npm && \
    npm install -g appium@next appium-doctor && \
    apt-get clean

# --------------------------------------------------
# Install Android SDK (for Android automation)
# --------------------------------------------------
ENV ANDROID_HOME=/opt/android-sdk
RUN mkdir -p $ANDROID_HOME && \
    cd /opt && \
    wget https://dl.google.com/android/repository/commandlinetools-linux-9477386_latest.zip -O sdk-tools.zip && \
    unzip sdk-tools.zip -d $ANDROID_HOME && \
    rm sdk-tools.zip

# --------------------------------------------------
# Set Android SDK environment paths
# --------------------------------------------------
ENV PATH=$PATH:$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$ANDROID_HOME/tools/bin

# --------------------------------------------------
# Accept all Android SDK licenses
# --------------------------------------------------
RUN yes | sdkmanager --licenses || true

# --------------------------------------------------
# Install basic Android platform + emulator tools
# --------------------------------------------------
RUN sdkmanager "platform-tools" "platforms;android-34" "build-tools;34.0.0" "emulator" "system-images;android-30;google_apis;x86_64"

# --------------------------------------------------
# Create and configure Android emulator
# --------------------------------------------------
RUN echo "no" | avdmanager create avd -n test_emulator -k "system-images;android-30;google_apis;x86_64" --device "pixel"

# --------------------------------------------------
# Install Maven (for Java project)
# --------------------------------------------------
RUN apt-get install -y maven

# --------------------------------------------------
# Copy your project into container
# --------------------------------------------------
WORKDIR /app
COPY . /app

# --------------------------------------------------
# Install dependencies & build project
# --------------------------------------------------
RUN mvn clean install -DskipTests

# --------------------------------------------------
# Expose Appium port
# --------------------------------------------------
EXPOSE 4723

# --------------------------------------------------
# Start Appium server and run tests
# --------------------------------------------------
CMD appium & sleep 10 && mvn test
