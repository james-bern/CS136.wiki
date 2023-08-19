![](https://gifdb.com/images/thumbnail/kermit-keyboard-typing-4f0lo7iopip9gjjf.gif)

# README (Before Lab)

* `windowLength`

## Example

* `sourceText = "bananas"; // modified to "wrap around" by appending first windowLength characters`
* `windowLength = 3;`
* **Note:** For the purpose of sampling, the source text is modified to "wrap around" by appending the first `windowLength` characters. I.e., `sourceText += sourceText.substring(0, windowLength);` After this simple pre-processing step, `sourceText` stores `"bananasban"`.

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