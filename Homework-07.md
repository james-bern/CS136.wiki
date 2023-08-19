![](https://gifdb.com/images/thumbnail/kermit-keyboard-typing-4f0lo7iopip9gjjf.gif)

# README (Before Lab)

## High-Level Overview

Imagine you want a computer to write you a book, one `char` at a time. Here is one way that could work.
* You provide the computer with a `String seed;` which is how you want the book to start. For example, `String seed = "four sco";` The length of your seed is `8` (the space counts).
* The computer looks at this seed and asks, *Hm, what character do I expect to follow `"four sco"`?* Luckily the computer has been reading like A LOT, and in its experience, 90% of the time `"four sco"` is followed by `'r'` (e.g., *four score and seven years ago...*) and 10% of the time `"four sco"` is followed by `'n'` (e.g. *...four scones, four small coffees, for Jim.*). In this example, the computer has never seen `"four sco"` followed by any character other than an `'r'` or and `'n'`. What now shall it do?
* The computer could just choose the more likely character (`'r'`), but that would mean our book is never ever going to get to talk about those four scones, which would be heartbreaking. But wait! Instead of just choosing the most likely character every time, the computer can use ✨probability✨. It calls a rather clever function called `sample(...)` that uses a random number generator that something something you'll have to figure it out yourself. But in this particular case, if `sample(...)` is implemented correctly, it will return `'r'` 90% of the time and return `'n'` 10% of the time. For the sake of fun (and scones), let's say we get `'n'`.
* The computer appends `'n'` to the book its writing (which starts with the seed), so the book it's writing now says `"four scon"`. Wow!
* Next, the computer examines the last `8` characters of the book it's writing, and asks *Hm, what character do I expect to follow `"our scon"`?*
* The process continues, and in no time at all, you could have `"four scon-mediated cKO approach transforms object is a vertical matrix of NSFormCell objects"` A masterpiece!

## Algorithm

### Building `frequencyTables`

* `String sourceText;` is the text the computer read beforehand. It could be the entirety of Moby Dick, or it could literally just be the string `"bananas"`. Remember that song Hollaback Girl? I sure do.
* The process of the computer "reading" (which the story above just glossed over) works like this. The computer **samples** the source text by moving a **window** that is **int windowLength;** many characters wide along the source text. For example, if `sourceText = "bananas"` and `windowLength = 3`, then our first substring would be `"ban"`, our second window substring would be `"ana"`, our third substring would be `"nan"`, and so on.  Here's a picture:
    ```
    > bananas
    > ---
    
    > bananas
    >  ---

    > bananas
    >   ---

    > bananas
    >    ---
    ```
* As the computer moves the window, it pays special attention to what character is immediately to the right of the substring currently in our window. Our first substring `"ban"` is followed by `'a'`, our second substring `"ana"` is followed by `'n'`, our third substring `"nan"` is followed by `'a'`, and so on.  Here's a picture:
    ```
    > bananas
    > ---^
    
    > bananas
    >  ---^

    > bananas
    >   ---^

    > bananas
    >    ---^
    ```
* The computer stores all this data in a table of tables that we can call `frequencyTables`.
    * Or `HashMap<String, HashMap<Character, Integer>> frequencyTables` to be precise.
        * It looks intimidating, but it's really not so bad! `frequencyTables.get("ban").get('a')` is the *number of times the substring `"ban"` was followed by the character `'a'` in the source text.*
    ```
    > bananas
    > ---^

    frequencyTables = {ban={a=1}}

    > bananas
    >  ---^

    frequencyTables = {ana={n=1}, ban={a=1}}

    > bananas
    >   ---^

    frequencyTables = {ana={n=1}, nan={a=1}, ban={a=1}}

    > bananas
    >    ---^

    frequencyTables = {ana={s=1, n=1}, nan={a=1}, ban={a=1}}
    ```

### Generating Text

Text generation works by sampling the frequency table corresponding to the last `windowLength` characters (suffix) of the generated text.

```
ban
---^

> frequencyTables["ban"] = {a=1}
> randomly chose character 'a' 

bana
 ---^

> frequencyTables["ana"] = {s=1, n=1}
> randomly chose character 'n' 

banan
```

The tricky bit will be implementing a function something like this:
```
static char sample(HashMap<Character, Integer> frequencyTable) {
    ...
}
```

## Complete Example with Details

* `sourceText = "bananas";`
* `windowLength = 3;`
* **Note:** In order to make our sampling "wrap around," we modify the source text adding its first `windowLength` characters to the source text's end. I.e., `sourceText += sourceText.substring(0, windowLength);` After this simple pre-processing step, `sourceText` for this example stores `"bananasban"`. The reason we do this is subtle, and we'll talk about it after your look over the example below.

### Building Frequency Tables

```
> bananasban
> ---^

frequencyTables = {ban={a=1}}

> bananasban
>  ---^

frequencyTables = {ana={n=1}, ban={a=1}}

> bananasban
>   ---^

frequencyTables = {ana={n=1}, nan={a=1}, ban={a=1}}

> bananasban
>    ---^

frequencyTables = {ana={s=1, n=1}, nan={a=1}, ban={a=1}}

> bananasban
>     ---^

frequencyTables = {nas={b=1}, ana={s=1, n=1}, nan={a=1}, ban={a=1}}

> bananasban
>      ---^

frequencyTables = {nas={b=1}, asb={a=1}, ana={s=1, n=1}, nan={a=1}, ban={a=1}}

> bananasban
>       ---^

frequencyTables = {nas={b=1}, asb={a=1}, sba={n=1}, ana={s=1, n=1}, nan={a=1}, ban={a=1}}
```

### Generating Text

* `seed = "ban";`
* `numberOfCharactersToGenerate = 8;`

```
ban
---^

> frequencyTables["ban"] = {a=1}
> randomly chose character 'a' 

bana
 ---^

> frequencyTables["ana"] = {s=1, n=1}
> randomly chose character 'n' 

banan
  ---^

> frequencyTables["nan"] = {a=1}
> randomly chose character 'a' 

banana
   ---^

> frequencyTables["ana"] = {s=1, n=1}
> randomly chose character 'n' 

bananan
    ---^

> frequencyTables["nan"] = {a=1}
> randomly chose character 'a' 

bananana
     ---^

> frequencyTables["ana"] = {s=1, n=1}
> randomly chose character 's' 

banananas
      ---^

> frequencyTables["nas"] = {b=1}
> randomly chose character 'b' 

banananasb
       ---^

> frequencyTables["asb"] = {a=1}
> randomly chose character 'a' 

banananasba
```

### "Wrap-Around" Explanation

Imagine we didn't "wrap-around" when sampling, but instead just dragged our window across `"bananas"` like this:

```
> bananas
> ---^

frequencyTables = {ban={a=1}}

> bananas
>  ---^

frequencyTables = {ana={n=1}, ban={a=1}}

> bananas
>   ---^

frequencyTables = {ana={n=1}, nan={a=1}, ban={a=1}}

> bananas
>    ---^

frequencyTables = {ana={s=1, n=1}, nan={a=1}, ban={a=1}}
```

Now, let's generate text from this frequency table.

```
ban
---^

> frequencyTables["ban"] = {a=1}
> randomly chose character 'a' 

bana
 ---^

> frequencyTables["ana"] = {s=1, n=1}
> randomly chose character 'n' 

banan
  ---^

> frequencyTables["nan"] = {a=1}
> randomly chose character 'a' 

banana
   ---^

> frequencyTables["ana"] = {s=1, n=1}
> randomly chose character 'n' 

bananan
    ---^

> frequencyTables["nan"] = {a=1}
> randomly chose character 'a' 

bananana
     ---^

> frequencyTables["ana"] = {s=1, n=1}
> randomly chose character 's' 

banananas
      ---^

> frequencyTables["nas"] = null
Exception in thread "main" java.lang.NullPointerException
        at Main.sample(HW07.java:36)
        at Main.generateText(HW07.java:62)
        at Main.main(HW07.java:79)
```

Do you see what went wrong?
Everything went fine until the text we were generating had suffix/window `"nas"`.
The string `"nas"` isn't in our frequency tables at all because it only shows up at the very end of our source text (*nothing follows it*).

The cute solution to this problem is to make the source text wrap-around like I talked about earlier.
If the source text is one big loop, then it has no (dead) end. 🙂👍

# Starter Code

* straight shot through `main`
    * you're welcome to introduce functions and store data on the class, but only if you have a good reason
        * not repeating yourself is a good reason

```java
class Main {
    public static void main(String[] arguments) {
        HashMap<String, HashMap<Character, Integer>> data; {
            data = new HashMap<>();
            // TODO: read in data from file
        }

        // TODO
    }
}
```