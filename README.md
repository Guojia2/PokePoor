# PokePoor - Group 69's CS2212B Project

## What is it?
PokePoor: Pokemon for Poors! PokePoor is a free desktop game where players can care for a virtual Pokemon-themed pet. (pls don't sue us Nintendo)
You can do various activities with the pet: feeding, playing, exercise, sleep, give gift, and take to the vet.
Keep your eye on the pet statistics and inventory to keep your pet alive!

## Building the software
No third-party libraries are required other than default libraries included in JDK 23.
1. Download the group69-main.zip and extract all
2. Install JDK 23 or above
3. Have a Java IDE ready to run the software (IntelliJ recommended).
4. Select Java version in the IDE (JDK 23 or above).
5. In IntelliJ, choose File -> New -> Project from Existing Sources.
6. Open the PokePoor project directory inside group69-main folder
7. Choose Import from external model and select Gradle.
8. Click Build Project icon beside the run configurations.

## Run the built software
Continuing from previous step
1. Set the run configuration for `PokePoor.java` main class (path is PokePoor/src/main/java/ca/uwo/group69/pokepoor/PokePoor.java)
2. Run the file `PokePoor.java`

OR

1. Download the PokePoor.zip and extract all
2. Set PokePoor project as the parent directory in the terminal
3. In terminal, type `./gradlew jar` or `gradlew jar`(building the .jar file)
4. Run the command `java -jar build/libs/PokePoor-1.0-SNAPSHOT.jar` to execute the program




## How to use the software
1. Choose a save slot so you can keep track of multiple adventures. You can create, load, and delete save files at any time.
2. If your pet gets sick or injured, take them to the vet for healing.
3. Spend time playing with your Pokémon to boost their happiness and loyalty. You can also increase their happiness by giving them gifts!
4. Don't forget to feed your pets with food
5. If you pet gets too hungry for too long, they may perish and become DEAD.
6. Parents can use Parental Controls to limit playtime, view playtime statistics, and revive dead pets

## Parental control access
1. Go to main menu -> setting -> parental control
2. If password is not set, prompt to set the password
3. If password is set, password is requested
4. Access parental control features
5. Parental control mode can be turned off in this screen to return to normal player.
