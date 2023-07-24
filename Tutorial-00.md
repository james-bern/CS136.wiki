![](https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjExeTFiOGw1cmhhMHljOTV2bGJsZW0xdjcwMTJud2FycGVtcGhwbXI5OSZlcD12MV9pbnRlcm5hbF9naWZfYnlfaWQmY3Q9Zw/QIZUWJiKqSE8QWDUll/giphy.gif)

# Overview
* Let's get setup and start experimenting with Java!
* Take your time! The early tutorials and homeworks will set up you for future success. Please raise your hand if you get stuck 🙂👍

# Writeup

## Switch Github to Light Mode

It will probably be easier to read this page in "light mode" (black text on white background).

* **If you are already in light mode (or you're happy with dark mode):** Continue to the next step.
* **To switch to light mode:**
    * **Option A:** Change theme in Github.
        * Log in to Github (make an account if you don't already have one) and click the circular icon in the top right -> `Settings` -> `Appearance`; set `Theme mode` to `Single theme` and select `Light default`.
    * **Option B:** Set you system theme to a light mode
        * **Windows:** Press `⊞ Win` and type `Turn on light mode systemwide`
        * **Mac:** Press `⌘ + Space` type `Appearance` and press `Enter`; select a light theme.

## Install Software
### Java Development Kit
* Download the Amazon Corretto 8 JDK. 
    * **Windows:** https://corretto.aws/downloads/latest/amazon-corretto-8-x64-windows-jdk.msi
    * **Mac:** click the Apple icon at the top left of your screen -> select ```About This Mac```
        * **M1 or M2 Chip:** https://corretto.aws/downloads/latest/amazon-corretto-8-aarch64-macos-jdk.pkg
        * **Intel Chip**: https://corretto.aws/downloads/latest/amazon-corretto-8-x64-macos-jdk.pkg

* Run the installer you downloaded.

* Open a terminal and run ```java -version```.
    * **If Java prints out its version...AND it includes the word Corretto:** Continue onto next step.
        * **...and it includes the word "Corretto":** Continue onto next step.
        * **...and it does NOT include the word "Corretto"** We need to tell your computer to use the version of Java we just installed. Please raise your hand.
    * **If you get an error:**
        * **If you're on Windows:** We may need to add Java to your path. Please raise your hand.
        * **If you're on a Mac:** Perhaps you didn't actually run the installer? Please raise your hand.

### DrJava
* Download and install [Sublime Text](https://www.sublimetext.com/). If you enjoy using it during this course, consider purchasing a license.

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

## Set up your Development Environment

_**Note:** Expect to have three programs open at any given time._
1. A text editor (e.g., Sublime Text) to write code.
1. A web browser (e.g. Chrome) to read our documentation and Google.
1. A terminal to build and run.

---

* Open Sublime Text (similar to opening a terminal, only type `Sublime Text` instead of `cmd` or `Terminal`)
    * Open the hw00 folder (File -> Open Folder...)
    * Create a new file
    * Copy and paste this code inside
      ```java
      class Main {
          public static void main(String[] args) {
              System.out.println("Hello, World!"); 
          }
      }
      ```
    * Save the file with the name `Main.java`
    * Configure Sublime Text
        * View -> Hide Minimap
        * Preferences -> Set Colorscheme -> ??? (Celeste is a nice light theme)
        * Preferences -> Font -> Larger/Smaller (on Windows, you can hold `Control` and scroll with your mouse)
        * Bind `Alt + Shift + F` to reindent the current file (Sublime Text will now indent your file for you when you press this key combination.)
            * Preferences -> Key Bindings -> Copy and paste `{"keys": ["alt+shift+f"], "command": "reindent", "args": {"single_line": false}}` between `[` and `]`
            * **Note:** If you would prefer not to add a custom keybinding, here is the long way to reindent:
                * **Windows:** `Control + Shift + P`; type `Reindent`; press `Enter`
                * **Mac:** `⌘ + Shift + P`; type `Reindent`; press `Enter`
* Open a web browser with our [documentation](https://github.com/james-bern/CS136/wiki/Documentation).
* Open a terminal.
    * Build and run Main.java by running `buildAndRun.bat Main` as described in the documentation.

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