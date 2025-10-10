# Tic-Tac-Toe Game
## Get started
### Clone this repo
```bash
git clone https://github.com/doansamquoc/TicTacToe.git
```
### After clone repo, open on VSCode or some IDE that supports Java
First step, install libraries
```bash
mvn clean install
```
Next step, build .jar file
```bash
mvn clean package
```
Last step, build
```bash
jpackage `
--name TicTacToe ` # Game folder, you can change this name if you want
--input target `
--main-jar TicTacToe-1.0-SNAPSHOT-jar-with-dependencies.jar `
--main-class org.doansamquoc.Main `
--type app-image
```
