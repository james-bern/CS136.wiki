![](https://gifdb.com/images/thumbnail/kermit-keyboard-typing-4f0lo7iopip9gjjf.gif)

# README (Before Lab)

## High-Level Overview

Imagine you want a computer to write you a book, one `char` at a time. Here is one way that could work.
* You provide the computer with a `String seed;` which is how you want the book to start. For example, `String seed = "four sco";` In this case, the length of the seed is `8` (the space counts).
* The computer looks at this seed and asks, *Hm, what `char` would I expect to follow `"four sco"`?* Luckily, the computer has been reading like A LOT, and in its experience, 90% of the time `"four sco"` is followed by `'r'` (e.g., *four score and seven years ago...*) and 10% of the time `"four sco"` is followed by `'n'` (e.g. *...four scones, four small coffees, for Jim.*). In this example, the computer has never seen `"four sco"` followed by any character other than an `'r'` or and `'n'`. What now shall it do?
* The computer could just choose the more likely character (`'r'`), but that would mean our book is never ever going to get to talk about those four scones, which would be heartbreaking. But wait! Instead of just choosing the most likely character every time, the computer can use ✨probability✨. It calls a rather clever function called `sampleFrequencyTable(...)`. In this particular case, `sampleFrequencyTable(...)` returns `'r'` 90% of the time and returns `'n'` 10% of the time. For the sake of fun (and scones), let's say we get `'n'`.
* The computer appends `'n'` to the book it's writing (which starts with the seed), so the book it's writing now says `"four scon"`. Wow!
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

Text generation works by repeatedly...
1. grabbing the last `windowLength` characters (suffix) of the generated text,
1. grabbing the frequency table keyed by that suffix,
1. randomly sampling a character from that frequency table, and
1. appending that character to the generated text.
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

The tricky bit will be implementing this function:
```
static char sampleFrequencyTable(HashMap<Character, Integer> frequencyTable) {
    ...
}
```
Imagine sampling a character from the frequency table `{a=2, b=5, x=3}`.
There are `10` total occurrences of characters in the table.
That is, the function `sampleFrequencyTable(...)`, called on this frequency table, should return `'a'` 2/10 times, `'b'` 5/10 times, and `'x'` 3/10 times.

A naive solution would be to actually build an `array` of characters `['a', 'a', 'b', 'b', 'b', 'b', 'b', 'x', 'x', 'x']`, and then choose a random int `i` uniformly from the interval [0, array.length), i.e., one of these numbers { 0, 1, 2, ..., array.length - 1 }. Then we just return `array[i]`, and we're done. 🙂

This naive solution will work, but unfortunately it's reaaaaally inefficient (so inefficient that it won't score points 😔).

You will have to do better!

Good luck! 🎉🤪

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

Now, imagine generating some text from this "non-wrap-around" `frequencyTables`.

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
        at Main.sampleFrequencyTable(HW07.java:36)
        at Main.generateText(HW07.java:62)
        at Main.main(HW07.java:79)
```

Do you see what went wrong?
Everything went fine until the text we were generating had suffix/window `"nas"`.
`frequencyTables` does not contain the key `"nas"`!
This is because `"nas"` only shows up at the very end of our source text (*no characters follow it*).

The cute solution to this problem is to make the source text wrap-around like I talked about earlier.
If the source text is a big ol' loop, then it has no (dead) end. 🙂👍

# Rubric
* **To get a A:**
    * ✅ Implement a working text generator using the functions provided.
        * ✅ `buildFrequencyTables(...)`
        * ✅ `sampleFrequencyTable(...)`
            * 🚨 Code does NOT build any massive arrays of characters in order to implement `sampleFrequencyTable(...)`.
        * ✅ `generateText(...)`
    * Test your full pipeline in `main(...)`.
        * Generate 100 characters from `sourceText = "aaaabbbb"` with `windowLength = 3` and verify for yourself it looks "right."
            * If you get `aaaaaaaaaaaaaaaaaaaaaa...`, then something is wrong.
        * Generate 1000 characters `sourceText = readTxtFileIntoString("HW07.java", false)` with `windowLength = 6` and verify for yourself it looks "right."
    * Pass your code review.

# Submission Instructions
* Put the output of the tests specified in the Rubric in a comment at the top of your code file.
    * 🚨 **You must do this in order to receive points.**
* **Upload** your code file to GradeScope by the due date.
* Go over your code with Jim or a Grading TA in Lab.

# Starter Code

## HW07.cpp

Starter code is actually optional this week. It is totally valid if you would prefer to code the entire thing is `main` with no additional functions whatsoever.

```java
import java.util.*;
import java.nio.file.*;

class HW07Starter {
    static HashMap<String, HashMap<Character, Integer>> buildFrequencyTables(String sourceText, int windowLength) {
        HashMap<String, HashMap<Character, Integer>> result = new HashMap<>();
        // TODO
        return result;
    }

    static char sampleFrequencyTable(HashMap<Character, Integer> frequencyTable) {
        // TODO
        return 'X';
    }

    static String generateText(int windowLength, HashMap<String, HashMap<Character, Integer>> frequencyTables, String seed, int numberOfCharactersToGenerate) {
        String result = seed;
        // TODO
        // NOTE: This function will call sampleFrequencyTable(...)
        return result;
    }

    public static void main(String[] arguments) {
        // Definitely try out your own sourceText's and windowLength's! Very fun!
        // Also, try the "aaaabbbb" sourceText with a windowLength of 3
        // - If you get aaaaaaaaaaaaaa..., then something is wrong.

        String sourceText = "aaaabbbb";
        // String sourceText = "bananas";
        // String sourceText = "red leather yellow leather ";
        // String sourceText = readTxtFileIntoString("HW07.java", false);

        int windowLength = 3;
        int numberOfCharactersToGenerate = 8;
        String seed = sourceText.substring(0, windowLength);
        HashMap<String, HashMap<Character, Integer>> frequencyTables = buildFrequencyTables(sourceText, windowLength);
        String generatedText = generateText(windowLength, frequencyTables, seed, numberOfCharactersToGenerate);
        System.out.println(generatedText);
    }

    
    // return a random int in range [0, upperBoundExclusive)
    // e.g., getRandomInt(10) returns a random number from { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 }
    static int getRandomInt(int upperBoundExclusive) {
        return _random.nextInt(upperBoundExclusive);
    }
    
    // NOTE: As written, the behavior of getRandomInt(...)
    //       will be the same each time you run your program.
    //       To make it different each time...
    //       ...change "new Random(0)" -> "new Random()" below
    static Random _random = new Random(0);

    
    // Reads the contens of a file into a String and returns it.
    // removeExcessWhiteSpace=true condenses multiple spaces and newlines into a single space
    static String readFileIntoString(String fileName, boolean removeExcessWhiteSpace) {
        String result = null;
        try { result = new String(Files.readAllBytes(Paths.get(fileName))); }
        catch (Exception exception) { System.out.println(exception); assert false; }
        if (removeExcessWhiteSpace) { result = result.replaceAll("[ \n]+", " "); }
        return result;
    }
}
```