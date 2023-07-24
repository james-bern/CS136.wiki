![](https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjExeTFiOGw1cmhhMHljOTV2bGJsZW0xdjcwMTJud2FycGVtcGhwbXI5OSZlcD12MV9pbnRlcm5hbF9naWZfYnlfaWQmY3Q9Zw/QIZUWJiKqSE8QWDUll/giphy.gif)

# Overview
* Let's get setup and start experimenting with Java!
* Take your time! The early tutorials and homeworks will set up you for future success. Please raise your hand if you get stuck 🙂👍

# Writeup

## Install Software on Your Laptop (Lab Machines Already Set Up)
### Java Development Kit (JDK)
* Download the Amazon Corretto 8 JDK. 
    * **Windows:** https://corretto.aws/downloads/latest/amazon-corretto-8-x64-windows-jdk.msi
    * **Mac:** click the Apple icon at the top left of your screen -> ```About This Mac```
        * **M1 or M2 Chip:** https://corretto.aws/downloads/latest/amazon-corretto-8-aarch64-macos-jdk.pkg
        * **Intel Chip**: https://corretto.aws/downloads/latest/amazon-corretto-8-x64-macos-jdk.pkg

* Run the installer you downloaded.

* Open a terminal and run ```java -version```.
    * **If Java prints out its version...**
        * **...and it includes the word "Corretto":** Continue onto next step.
        * **...and it does NOT include the word "Corretto"** We need to tell your computer to use the version of Java we just installed. This is going to be an adventure. [Here is a starting point for Mac.](https://stackoverflow.com/questions/21964709/how-to-set-or-change-the-default-java-jdk-version-on-macos) Please raise your hand.
    * **If you get an error...**
        * **...and you're on Windows:** We may need to add Java to your path. Please raise your hand.
        * **...and you're on Mac:** Perhaps you didn't actually run the installer? Please raise your hand.

### DrJava
* Download [drjava.jar](https://drive.google.com/file/d/14n-QncsVEq3lpa_zRUj56RX7DG6YGKPp/view?usp=drive_link) to your Desktop.
* Open DrJava.
    * **Windows:** double-click `drjava.jar`
    * **Mac:**
        * Download [cs136.command](https://drive.google.com/file/d/19A7H5JyzOlsc4ypg5MScmCxAXbUaWjF8/view?usp=drive_link) to your Desktop.
        * Make `cs136.command` executable.
            * Open a Terminal (type `⌘ + Space`; type `terminal`; press `Enter`).
            * Run `cd ~/Desktop` in the Terminal.
            * Run `chmod +x cs136.command` in the Terminal.
            * Close the Terminal.
        * double-click `cs136.command`
* Help DrJava find the JDK we downloaded.
    * **If `Compiler` is `JDK 8.0_372`:** The JDK was found automatically. Please continue to the next step.
    * **If `Compiler` is `JDK 8.0_222`:** We're going to need to tell DrJava where to look.
        * `Edit` -> `Preferences...`
        * `Resource Locations` -> `Tools.jar Location` -> `...`
            * **Windows:** Something like `C:\Program Files\Amazon Corretto\jdk1.8.0_372\lib\tools.jar`
            * **Mac:** Something like `/Library/Java/JavaVirtualMachines/amazon-corretto-8.jdk/Contents/Home/lib/tools.jar`
        * Close DrJava.
        * Reopen DrJava.
        * If `Compiler` is now `JDK 8.0_372`, please continue to the next step. Otherwise, please raise your hand.



## Get a copy of the Codebase

* Clone (or download a zip of) this repo.
    * **Option A:** Open a terminal and run ```git clone https://github.com/james-bern/CS136.git```
    * **Option B:** Go to this repo's [home](https://github.com/james-bern/CS136), click `<> Code v` and select Download Zip. Save the zipped file to your computer and extract (unzip) it. On Windows, you will need to press, e.g., `Extract All` and then `Extract`.

_**Note:** You should now have an (unzipped) folder named ```CS136``` filled with starter code._
* Move the folder somewhere that's easy to find, e.g., your Desktop.

* Rename this folder hw00.
    * **Option A:** Right click the folder in a File Explorer / Finder and select `Rename`.
    * **Option B:** Use the terminal.
        * **Windows:** `rename CS136 hw00`
        * **Mac:** `mv CS136 hw00`

## Switch Github to Light Mode

It will probably be easier to read this page in "light mode" (black text on white background).

* **If you are already in light mode (or you're happy with dark mode):** Continue to the next step.
* **To switch to light mode:**
    * **Option A:** Set you system theme to a light mode
        * **Windows:** Press `⊞ Win`, type `Turn on light mode systemwide`, and press `Enter; select `Light`
        * **Mac:** Press `⌘ + Space` type `Appearance` and press `Enter`; select a light theme.
    * **Option B:** Change theme in Github.
        * Log in to Github (make an account if you don't already have one) and click the circular icon in the top right -> `Settings` -> `Appearance`; set `Theme mode` to `Single theme` and select `Light default`.

## Experiment
* Make your computer print `Goodbye, World.` instead.
* Change `class Main` to `class HelloWorld`. How do you build and run now?
* Put all your code on one line. Does it still work?
* Try adding the line `System.out.println("|-|" + "3" + "|_" + "|_" + "0" + " " + "world.");`. Does it work?
* Try adding the line `int i = 4 / 0;`. What happens?

## Practice opening Terminals and File Explorers / Finders
### Open a Terminal from the Desktop
* **Windows:** press `⊞ Win`; type `cmd`; press `Enter`
* **Mac:** type `⌘ + Space`; type `terminal`; press `Enter`
### Open a File Explorer / Finder _from_ a Terminal
* **Windows:** `start .`
* **Mac:** `open .`
### Open a Terminal _from_ a File Explorer / Finder
* **Windows:** Click top ribbon (which says, e.g., This PC > Desktop > ...); type `cmd`; press `Enter`
    * _**Note:** If this doesn't work, you may need to click the top ribbon, press `Backspace` and try again._
* **Mac:** Right click a folder; select `New Terminal at Folder`

## Show Hidden Files
* **Mac:** (in Finder) `⌘ + Shift + .`
* **Windows:** press `⊞ Win`; type `Show hidden files`; check all boxes and click `Apply`