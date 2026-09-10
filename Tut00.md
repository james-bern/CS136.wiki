<img height="128" alt="image" src="https://github.com/user-attachments/assets/d89dae5d-899c-4588-a7a3-b3d7c8a6f13e" /> 

---

![image](https://github.com/james-bern/CS136/assets/5091875/a7afb581-7290-492d-b726-087e965f2639) is the best IDE ever. It comes with a working `Debug Mode`, easy to click `Compile` and `Run` buttons, an `Interactions` pane for easy experimentation, and the simplest automatic indentation in the business (just highlight your code and press `Tab`). Meanwhile, VS Code is clocking in with...what? Agentic Dark Mode and Psychic Tab Complete? Pffff... 🙄 Don't believe the hype. DrJava is where it's at. 🩺☕🔥

Alright, let's get you set up to work from the comfort of you laptop!

(The lab Mac's are already set up if you ever want to use 'em instead.)

**NOTE:**

* **🚨 Please follow the instructions _exactly_. Otherwise it's not gon' work. 😬**
* Take your time! Ask for help! Everything is going to be oooookay! 🙂👍

# 🤖 Computer Basics

## How to copy and paste
### 🍏 Mac
- Highlight text by clicking and dragging the mouse
- Press `⌘ + C` to copy
- Press `⌘ + V` to paste
- **NOTE:** There is also `⌘ + X` to "cut," which copies the text and deletes it
### 🤷‍♂️ Windows
- Highlight text by clicking and dragging the mouse
- Press `CONTROL + C` to copy
- Press `CONTROL + V` to paste
- **NOTE:** There is also `CONTROL + X` to "cut," which copies the text and deletes it

## How to right click
### 🍏 Mac
- Click the trackpad with two fingers

## How to open a Terminal/Command Prompt and Navigate to the Desktop
### 🍏 Mac
* Open a Terminal by pressing `⌘ + SPACE`, typing `terminal`, and pressing `ENTER`
* A Terminal should pop up in the home directory (denoted by a `~`)
    * If not in the home directory, in the Terminal, type `cd ~` and press `ENTER` to **c**hange **d**irectory to the home directory
* In the Terminal, type `cd Desktop` and press `ENTER`
### 🤷‍♂️ Windows
* Open a Command Prompt by pressing `⊞ Win`, type `cmd`, and pressing `ENTER `
* A Command Prompt should pop up in the home directory (mine is `C:\Users\jbern`)
* In the Command Prompt, type `cd Desktop` and press `ENTER`

## How to open a File Explorer / Finder _from_ a Terminal
* **Windows:**
    * In the folder of your dreams, type `start .` and press `ENTER `.
* **Mac:**
    * In the folder of your dreams, type `open .` and press `ENTER `.


# 🩺 DrJava Setup

## Install Java Development Kit (JDK)
1. Uninstall any versions of Java already on your computer.
    * Open a Terminal and run `java -version`
    * **If you get an error (command java not found):** You have no Java! Please continue to the next step. 🙂👍
    * **If an ancient Java version (e.g., 1.8) is installed:** This is actually probably fine, especially if you're on a Windows laptop. Continue to the next step for now. 🙂👍
    * **If a more recent Java version (e.g., Java 19) is installed:** We need to uninstall Java!
        * **Windows:** Press `⊞ Win`, type `add or remove programs`, and press `Enter`; Uninstall Java.
        * **Mac:**
            * Open a Terminal and run the following commands (you can copy and paste them all in at once.) To copy a code block on GitHub, press the little icon with the two overlapping squares.
                ```
                sudo rm -rf /Library/Internet\ Plug-Ins/JavaAppletPlugin.plugin
                sudo rm -rf /Library/PreferencePanes/JavaControlPanel.prefPane
                sudo rm -rf /Library/Application\ Support/Oracle/Java/
                sudo rm -rf /Library/Java/JavaVirtualMachines
                ```
1. Download and Install the Amazon Corretto 8 JDK.
    * Download the Installer.
        * **Windows:** https://corretto.aws/downloads/latest/amazon-corretto-8-x64-windows-jdk.msi
        * **Mac:** click the Apple icon at the top left of your screen -> ```About This Mac```
            * **M Chip (M1, M2, etc.):** https://corretto.aws/downloads/latest/amazon-corretto-8-aarch64-macos-jdk.pkg
            * **Intel Chip**: https://corretto.aws/downloads/latest/amazon-corretto-8-x64-macos-jdk.pkg
    * Run the Installer.
        * Click the file that you just downloaded (on Mac, it will be in your Downloads) and then click all the way through the Installer.

1. (Optional) Check whether we were successful by opening a Terminal and running `java -version` (On Windows, you will need to open a brand new Terminal.)
    * **If Java prints out its version...**
        * **...and it includes the word "Corretto":** Continue onto next step.
        * **...and it does NOT include the word "Corretto":** You may have failed to uninstall existing versions of Java? Please ask for help.
    * **If you get an error...**
        * **...and you're on Windows:** We may need to add Java to your path? Please ask for help.
        * **...and you're on Mac:** Perhaps you didn't actually run the installer? Please ask for help.

## Install DrJava
1. Download [drjava.jar](https://drive.google.com/file/d/14n-QncsVEq3lpa_zRUj56RX7DG6YGKPp/view?usp=drive_link) **to your Desktop.** (The rest of this tutorial assumes you have put drjava.jar on your Desktop.)
    * ✨ If you need help getting drjava.jar moved onto your Desktop, please ask for help.
    * **If that link doesn't work (give it a couple minutes before giving up):** Click `Download Jar File` on this website: https://drjava.sourceforge.net
1. Run DrJava.
    * **Windows:** Double-click `drjava.jar`
    * **Mac:**
        * Do the following setup (you only have to do it the first time).
            * Configure your Terminal to not pop up weird windows.
                * Open a Terminal.
                * `Terminal` -> `Preferences` (or `Settings`) -> `Profiles` -> `Shell` -> `When the shell exits`; Select `Close if the shell exited cleanly`
                * Close the Terminal.
            * **Make a "Desktop shortcut":** Open a Terminal and run the following commands (you can copy and paste them all in at once.)
                ```
                cd ~/Desktop
                echo 'cd "`dirname "$0"`" && java -jar drjava*.jar &' > runDrJava
                chmod +x runDrJava
               ```
        * Double-click the `runDrJava` script on your Desktop.
1. (If you get an annoying pop-up) In `Check for New Versions of DrJava`, select `Check for:` -> `none (disabled)`; press `Close`.
1. Help DrJava find the JDK we downloaded.
    * Please click `Compiler Output` at the bottom of the screen.
    * **If `Compiler` is `JDK 8.0_372`, `JDK 8.0_492` (the case on my Mac), or `JDK 8.0_382` (usually the case on Windows), or anything besides `JDK 8.0_222`:** The JDK was likely found automatically. Please continue to the next step.
    * **If `Compiler` is `JDK 8.0_222` (usually the case on Mac):** We're going to need to tell DrJava where to look.
        * `Edit` -> `Preferences...`
        * `Resource Locations` -> `Tools.jar Location` -> `...`
            * **Windows:** Copy and paste this in -> `C:\Program Files\Amazon Corretto\jdk1.8.0_372\lib\tools.jar`
            * **Mac:** Copy and paste this in -> `/Library/Java/JavaVirtualMachines/amazon-corretto-8.jdk/Contents/Home/lib/tools.jar`
        * Close DrJava.
        * Open DrJava.
        * If `Compiler` is now `JDK 8.0_372` or `JDK 8.0_382`, please continue to the next step. Otherwise, please ask for help.

## Write Your First Java Program
1. Open DrJava.
1. Create a file and paste code into it.
    * `File` -> `Save As...`
    * Navigate to the Desktop (on Windows, pressing the 🏠 button should work; if you have trouble on Mac, please ask for help)
    * In the box next to `File Name:` type `Tut00.java`
    * Press `Save`.
    * Highlight the following code by clicking and dragging.
        ```java
         class Main {
                      public static void main(String[] arguments) {
            System.out.println("Hello World");
              }
                             }
        ```
    * Copy the code.
        * **Windows:** `Ctrl + C`
        * **Mac:** `⌘ + C`
    * Click into DrJava's document (click on the giant white box on the right hand side).
    * Paste the code.
        * **Windows:** `Ctrl + V`
        * **Mac:** `⌘ + V`
    * Automatically indent the code.
        * Highlight all your code.
            * **Windows:** `Ctrl + A`
            * **Mac:** `⌘ + A`
        * Press `Tab`
1. Compile and Run
    * Press `Compile` (you may have to make the DrJava window wider in order for this button to appear)
    * Press `Run`
        * **If you see a green `Hello World` in `Interactions`:** You did it! 😃
        * **You get an error:** Please ask for help. Don't give up we can do this. 🙂👍   
1. You can go ahead and delete `Tut00.java` from your Desktop (we won't need it again)
  
## Experiment in the ✨Interactions Pane✨
* Click on `Interactions`
* Type `2 + 2` and press `Enter`
* Type `"Foo" + "Bar"` and press `Enter`
* Type `1 + "Foo"` and press `Enter`
* Type `2 / 3` and press `Enter`
* Type `42 / 0` and press `Enter`
* Type `-(-1)` and press `Enter`

# 🐮 Cow.Java Setup
## Install Git
### 🍏 Mac
* Install Homebrew  
    * In the Terminal, type `/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"` and press `ENTER`
    * Read the bottom of the message that brew prints to your Terminal. 
        * If there are additional instructions there, follow them as well. 🙂👍
* Install Git
    * In the Terminal, type `brew install git` and press `ENTER`
### 🤷‍♂️ Windows
* [Download Installer](https://github.com/git-for-windows/git/releases/download/v2.55.0.windows.5/Git-2.55.0.5-64-bit.exe)
* Open the downloaded file (it can be found by clicking the ⬇️ button at the right-top corner of Edge)
* You may get a `User Account Control` popup
    * Press 'Yes'
* Click `Next`
* Click `Next`
* `Select Components` window
    * Uncheck all boxes
* Click `Next`
* Click `Next`
* `Choosing the default editor used by Git` window
    * Choose `Use Notepad as Git's default editor`
* Mash `Next`/`Install` until it starts actually installing
* Congratulations, you have installed Git

## Clone our Codebase
* Open a new Terminal
* Navigate to the Desktop
* Type `git clone https://github.com/james-bern/CS136.git`
* Press `Enter`

## Compile and Run HelloCow
- Open DrJava.
- Press `Open`
- Navigate to `CS136` folder (the one you just cloned, which should be on your Desktop)
- Click `HelloCow.java` and press `Open` to open `HelloCow.java`
- Press `Compile`
- Press `Run`
- Enjoy an invigorating game of tic-tac-toe


# ✨ Final Touches
## Configure DrJava
* Click and drag the bottom pane up a bit so you can see more lines inside `Interactions`, etc.
* `Edit` -> `Preferences`
    * `Miscellaneous`
        * 🚨 `Indent Level` -> Make sure is `4`
        * `Keep Emacs-style Backup Files` -> Uncheck box.
    * `Display Options`
        * 🚨 `Show All Line Numbers` -> Make sure box is checked.
        * **Mac:** (Optional) `Look and Feel` -> Select `Nimbus`.
    * `Fonts`
        * Set all font sizes to `14` (or a bigger number if `14` is too small for you to read comfortably)
        * **Windows:** Set top two fonts to `Consolas`.
        * **Windows:** Set bottom three fonts to `Arial`.
        * **Mac:** Make sure bottom three fonts are set to `Helvetica`.

## Configure Github
It will probably be easier for you to read the webpages for this course in "light mode" (black text on white background).
* **Option A (easier):** Set you system theme to a light mode
    * **Windows:** Press `⊞ Win`, type `Turn on light mode systemwide`, and press `Enter`; select `Light`
    * **Mac:** Press `⌘ + Space` type `Appearance` and press `Enter`; select a light theme.
* **Option B:** Change theme of Github only.
    * Log in to Github (make an account if you don't already have one) and click the circular icon in the top right -> `Settings` -> `Appearance`; set `Theme mode` to `Single theme` and select `Light default`.