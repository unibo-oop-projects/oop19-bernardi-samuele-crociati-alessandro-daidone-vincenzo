# README

Progetto OOP: Battle Tactics

## Link Utili

-   [Consegna](https://docs.google.com/document/d/1c6N_0ej9reEd6GSz4nVN7jCXg4YZsgrNnna4J6DLsCk/edit?usp=sharing)
-   [UML](https://app.diagrams.net/#G1VSy7lQV5eEMtT_ourtMW2OcTTwXcrJn9)
-   [Consegna forum progetti](https://iol.unibo.it/mod/forum/discuss.php?d=97262)
## How to use Git branches:
### Create a new feature branch from develop and share it
-   git checkout develop
-   git checkout -b feature-mynewfeaturename
-   git push origin feature-mynewfeaturename

### WHILE your_feature_is_unfinished

### work on your feature :
-   git add mynewfiles
-   git add mymodifiedfiles
-   git add mydeletedfiles
-   git commit -m "my commit message "
### Merge develop in to prevent big merge conflicts!
-   git pull origin develop
### You may need to solve a merge conflict here!
### Share and save your work
-   git push

### END - WHILE

### Merge feature onto develop
-   git checkout develop
-   git merge feature-mynewfeaturename
### Push develop
-   git push
### Delete feature branch
-   git branch -d feature-mynewfeaturename
