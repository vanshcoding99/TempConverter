# TempConverter

COMP 3520 Software Engineering, Assignment 5: Clean Code, Testing and CI/CD Pipeline.

A Java console program that converts temperatures (Celsius to Fahrenheit, Fahrenheit to Celsius, Celsius to Kelvin), refactored with clean code principles and tested with JUnit 5.

Every push to `main` runs a 4-stage GitHub Actions pipeline: **Source → Build → Test → Deploy**. The project website is only deployed to GitHub Pages when all tests pass.

- Live site: https://vanshcoding99.github.io/TempConverter/
- Run locally: `mvn package` then `java -jar target/TempConverter-1.0.jar`
