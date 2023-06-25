# Overview

Goals:
* Learn how to get and build and run the starter code.
* Get comfortable experimenting with Java.

Notes:
* Please raise your hand if you get stuck 🙂👍

# [Video](#)

# Writeup

## (optional) Light Mode for Github

I find it easier to read Github in light mode (black text on white background).
If you are already in light mode, or are happy with dark mode, continue to the next step.

To switch to light mode:
* **Option A:** Change theme in Github.
    * Log into Github (make an account if you don't already have one) and click the circular icon in the top right -> `Settings` -> `Appearance`; set `Theme mode` to `Single theme` and select `Light default`.
* **Option B:** Set you system theme to a light mode
   * **Windows:** Press `⊞ Win` and type `Turn on light mode systemwide`
    * **Mac:** Press `⌘ + Space` type `Appearance` and press `Enter`; select a light theme.

## Install Software
### Java Development Kit
* Download the most recent [JDK](https://www.oracle.com/java/technologies/downloads/) for your operating system.
    * **Windows:** select ```x64 MSI Installer```
    * **Mac:** click the Apple icon at the top left of your screen -> select ```About This Mac```
        * **M1 or M2 Chip:** select ```ARM64 DMG Installer```
        * **Intel Chip**: select ```x64 DMG Installer```

* Run the installer you downloaded.

* Open a terminal and run ```java -version```.
    * **If Java prints out its version:** Continue onto next step.
    * **If you get an error:**
        * **If you're on Windows:** We need to add Java to your path. Please raise your hand.
        * **If you're on a Mac:** Please raise your hand.

### Sublime Text
* Download and install [Sublime Text](https://www.sublimetext.com/). If you enjoy using it during this course, please consider purchasing a license.
## Get to know your computer



TODO: what is a terminal?

TODO: what is a folder?

TODO: what is a finder / file explorer?

### How to open a terminal from the Desktop
* **Windows:** press `⊞ Win`; type `cmd`; press `Enter`
* **Mac:** type `⌘ + Space`; type `terminal`; press `Enter`
### How to open a File Explorer / Finder _from_ a terminal
* **Windows:** `start .`
* **Mac:** `open .`
### How to open a terminal _from_ a File Explorer / Finder
* **Windows:** Click top ribbon (which says, e.g., This PC > Desktop > ...); type `cmd`; press `Enter`
    * _**Note:** If this doesn't work, you may need to click the top ribbon, press `Backspace` and try again._
* **Mac:** Right click a folder; select `New Terminal at Folder`



## Get the starter code

* Clone (or download a zip of) this repo.
    * **Option A:** Open a terminal and run ```git clone https://github.com/james-bern/CS136.git```
    * **Option B:** Go to this repo's [home](https://github.com/james-bern/CS136), click `<> Code v` and select Download Zip. Save the zipped file to your computer and extract (unzip) it. On Windows, you will need to press, e.g., `Extract All` and then `Extract`.

_**Note:** You should now have an (unzipped) folder named ```CS136``` filled with starter code._

* Rename this folder hw00.
    * **Option A:** Use the terminal.
        * **Windows:** `rename CS136 hw00`
        * **Mac:** `mv CS136 hw00`
    * **Option B:** Right click the folder in a File Explorer / Finder and select `Rename`.

## Set up your development environment

**Note:** Expect to have three programs open at any given time.
1) A web browser (e.g. Chrome).
2) A terminal to build and run the code.
3) A text editor (e.g., Sublime Text) to edit the code.

---

* Open a web browser with our [docs](https://github.com/james-bern/CS136/wiki).
* Open a terminal.
    * Build and run Main.java by running `BuildAndRun.bat` as described in the docs.
* Open Sublime Text (similar to opening a terminal, only type `Sublime Text` instead of `cmd` or `Terminal`)
    * Open the hw00 folder (File -> Open Folder...)
    * Open Main.java (click Main.java in left ribbon)
    * (Optional) Configure Sublime Text
        * View -> Hide Minimap
        * Preferences -> Set Colorscheme -> Monokai
        * Preferences -> Font -> Larger/Smaller (on Windows, you can hold `Control` and scroll with your mouse)
        * Bind `Alt + Shift + F` to reindent the current file (Sublime Text will now indent your file for you when you press this key combination.)
            * Preferences -> Key Bindings -> Copy and paste `{"keys": ["alt+shift+f"], "command": "reindent", "args": {"single_line": false}}` between `[` and `]`
            * **Note:** If you would prefer not to add a custom keybinding, here is the long way to reindent:
                * **Windows:** `Control + Shift + P`; type `Reindent`; press `Enter`
                * **Mac:** `⌘ + Shift + P`; type `Reindent`; press `Enter`

## Programming FUNdaMENTALs

## Submit your homework

Upload your completed Main.java to [Gradescope](#).

---

## Misc
### Show hidden files
* **Mac:** (in Finder) `⌘ + Shift + .`
* **Windows:** press `⊞ Win`; type `Show hidden files`; ...