<img width="454" alt="image" src="https://github.com/james-bern/CS136/assets/5091875/8629464a-28ce-403a-9f72-8ffe7d8212e6">

# (Before Class) README

## PostScript Overview
* PostScript is a cool programming language.
    * Like Python, it is an **interpreted language**.
        * PostScript programs are not compiled.
        * Instead, they are _interpreted_ by another program called an **interpreter**
            * In this homework, we will write the world's simplest PostScript interpreter! 🎉

* Our PostScript programs will consist of **tokens**, including...
    * **booleans** like `true` and `false`
    * **doubles** like `4.0`
    * **Strings**, including...
        * built-in **functions** like `add`
        * other (non-built-in) **symbols** like `pi` or `pythag` (which let us define our own constants and functions)

* a PostScript interpreter chews through a PostScript program one token a time, from top to bottom
    * the interpreter will make use of a stack
    * the interpreter ignores comments, which start with a `%`
    
## [PostScript Reference (`Control + F` / `⌘ + F` is your friend)](https://personal.math.ubc.ca/~cass/courses/ps.html)
## examples
### simple
```ps
4.0 2.0 add 1.0 sub 5.0 eq
```
```
> 4.0

4.0
----- 
stack

> 2.0

2.0
4.0
----- 
stack

> add

6.0
----- 
stack

> 1.0

1.0
6.0
----- 
stack

> sub

5.0
----- 
stack

> 5.0

5.0
5.0
----- 
stack

> eq

true
----- 
stack
```
### using def
```ps
pi 3.14 def tau pi pi add def
```
```
> pi

pi
----- 
stack

> 3.14

3.14
pi
----- 
stack

> def

----- 
stack + map {pi=3.14}

> tau

tau
----- 
stack + map {pi=3.14}

> pi

3.14
tau
----- 
stack + map {pi=3.14}

> pi

3.14
3.14
tau
----- 
stack + map {pi=3.14}

> add

6.28
tau
----- 
stack + map {pi=3.14}

> def

----- 
stack + map {pi=3.14, tau=6.28}
```