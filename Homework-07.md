![](https://gifdb.com/images/thumbnail/kermit-keyboard-typing-4f0lo7iopip9gjjf.gif)

# README (Before Lab)

* `windowLength`

## Example

* `sourceText = "bananas";
* `windowLength = 3;`
* **Note:** In order to make our sampling "wrap around," we modify the source text adding its first `windowLength` characters to the source text's end. I.e., `sourceText += sourceText.substring(0, windowLength);` After this simple pre-processing step, `sourceText` for this example stores `"bananasban"`. The reason we do this is subtle, and we'll talk about it after you understand the example below.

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

Imagine we didn't "wrap-around" when sampling. I.e., we just dragged a window across `"bananas"` like this:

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