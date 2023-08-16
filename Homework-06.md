<img width="454" alt="image" src="https://github.com/james-bern/CS136/assets/5091875/8629464a-28ce-403a-9f72-8ffe7d8212e6">

# (Before Class) README

## PostScript Overview
* PostScript is a cool programming language.
    * Like Python, it is an **interpreted language**.
        * PostScript programs are not compiled.
        * Instead, they are _interpreted_ by another program called an **interpreter**
            * In this homework, we will write the world's simplest PostScript interpreter! 🎉

* our PostScript programs will consist of **tokens**, which include...
    * **doubles** (numbers) like `4.0`
    * **booleans** like `true` and `false`
    * **Strings**, including...
        * built-in **functions** like `add`
        * non-command **symbols** like `pi` or `pythag` (which let us define our own constants and functions)

* a PostScript interpreter chews through a PostScript program one token a time, from top to bottom
    * the interpreter will make use of a stack
    * the interpreter ignores comments, which start with a `%`
    
## [PostScript Reference (`Control + F` / `⌘ + F` is your friend)](https://personal.math.ubc.ca/~cass/courses/ps.html)
## simple example program
```ps
% (((4 + 2) - 1) == 5)
4.0    % 1
2.0    % 2
add    % 3
1.0    % 4
sub    % 5
5.0    % 6
eq     % 7
pstack % 8
```
1. `4.0` is pushed to the stack
    ```
     4.0
    -----
    stack
    ```
1. `2.0` is pushed to the stack
    ```
     2.0
     4.0
    -----
    stack
    ```
1. `add` pops `2.0` and `4.0`, and pushes `4.0 + 2.0 = 6.0` to the stack
    ```
     6.0
    -----
    stack
    ```
1. `1.0` is pushed to the stack
    ```
     1.0
     6.0
    -----
    stack
    ```
1. `sub` pops `1.0` and `6.0`, and pushes `(6.0 - 1.0) => 5.0` to the stack
    ```
     5.0
    -----
    stack
    ```
1. `5.0` is pushed to the stack
    ```
     5.0
     5.0
    -----
    stack
    ```
1. `eq` pops `5.0` and `5.0`, and pushes `(5.0 == 5.0) => true` to the stack
    ```
    true
    -----
    stack
    ```
1. `pstack` prints the stack (which only contains `true`)