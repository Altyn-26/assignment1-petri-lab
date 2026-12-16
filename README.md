# Petri Lab

## 1. What the program does
The program simulates microbes living in a Petri dish. Each microbe eats, burns energy, can divide and can die. The dish stores microbes in an array and moves time forward one tick at a time. Invalid values are replaced or rejected, so the data stays correct.

## 2. How to compile and run
```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots
![Main 1](docs/screenshots/main1.png)
![Main 2](docs/screenshots/main2.png)
![Main 3](docs/screenshots/main3.png)
![Tests](docs/screenshots/tests.png)
![Class diagram](docs/classes.png)

## 4. Questions
**Why is there no setter for species, energy and generation?**

These values must follow the rules of the game, so nobody can just set them from outside. Energy can only change through eating, living and dividing. Species never changes after the microbe is created. Generation is set when a microbe is born (the daughter gets parent's generation + 1).

**Why does tick() save `before`?**


`before` remembers how many microbes were in the dish at the start of the tick. This way we know who takes part in this tick. New daughters are added at the end of the array, so they join the game only on the next tick. Without `before`, the loop would also include the new daughters, and they would live and divide in the same tick they were born. (A daughter cannot divide in her first tick anyway, but `before` keeps the rule clear and safe.)
**One bug I met and how I fixed it:**


**One bug I met and how I fixed it:**

My `Main.java` file was not saved, so it was empty on disk. The program showed the error "Could not find or load main class Main". I fixed it by saving the file (Cmd + S) and pasting the code again, then it compiled and ran.

## 5. AI use
I used Claude (Anthropic) as a helper. It helped me with the code (Microbe, PetriDish), the class diagram and the README structure, and it also helped me when problems appeared, for example with saving files, setting up the IDE and running the program. I ran and tested everything myself, took the screenshots and wrote the answers in section 4 in my own words.
