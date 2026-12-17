## TP 07

| Run     | Heure | Durée | Lien du run |
| ------- | ----- | ----- | ----------- |
| prévu   | 11:16 | 1min 30s | —           |
| 1er run | 11:18 | 1min  |https://github.com/Mercure95/demo-cicd-goasduff/actions/runs/49516917288|
| 2e run  | 11:26 | 12s   |https://github.com/Mercure95/demo-cicd-goasduff/actions/runs/49516917288/job/152449345915|

- 1er run - `maven cache is not found`
- 2e run - `Cache hit for: setup-java-Linux-x64-maven-d487742443d557c93d7fb93a80484cbf4450c57ce808688bc68ea41629cddc6f`
- Diagnostic - Au premier run, Maven a téléchargé les dépendances. Au deuxième, le cache a été restauré, ce qui a évité de les télécharger à nouveau.


Prédiction - build 25 réussira. build 21 échouera, car JDK 21 ne peut pas cibler Java 25.
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.15.0:compile (default-compile) on project demo-cicd: Fatal error compiling: error: release version 25 not supported -> [Help 1]

Prédiction étape 4 :
Le build 25 sera en vert, par contre le chemin ne corespondera à aucun fichier et demo-cicd-jar ne sera pas publié

Warning: No files were found with the provided path: dossier-inexistant/*.jar. No artifacts will be uploaded.

## TP 08

Prédiction étape 7 : le build échouera au seuil de 80 %, car aucun des tests n’appelle nextPatch()
[WARNING] Rule violated for class org.sebsy.cicd.Version: instructions covered ratio is 0.79, but expected minimum is 0.80

verdict final apres étape 9 :

[INFO] All coverage checks have been met.

étape 12 :

[ERROR] Medium: Comparison of String parameter using == or != in org.sebsy.cicd.App.sameText(String, String) [org.sebsy.cicd.App] At App.java:[line 25] ES_COMPARING_PARAMETER_STRING_WITH_EQ

SpotBugs dit que == compare les références des chaînes, alors que sameText doit comparer le contenu

étape 18:
[WARNING] Rule violated for class org.sebsy.cicd.Version: instructions covered ratio is 0.79, but expected minimum is 0.80

## TP 09
Prédiction étape 4 : COPY pom.xml va perdre son cache car pom.xml aura changé
résultat :
#9 [build 2/6] WORKDIR /app
#9 CACHED
#10 [build 3/6] COPY pom.xml .
#10 DONE 0.0s
#11 [build 4/6] RUN mvn -B dependency:go-offline
#12 [build 5/6] COPY src ./src
#12 DONE 0.1s
#13 [build 6/6] RUN mvn -B clean package -DskipTests