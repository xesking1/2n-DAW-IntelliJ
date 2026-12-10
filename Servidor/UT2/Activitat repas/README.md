# Repàs pràctic d'UT2 — base

David Pons · CIFP Pau Casesnoves · IFC33C · 2026–2027. Llengua: ca-ES.

Obre aquesta carpeta com a projecte Maven amb **JDK 25**.
Arrencada: `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`).
Aplicació: http://localhost:8080. Cada arrencada restaura 21 llibres i universitat buida.
H2: http://localhost:8080/h2-console, JDBC `jdbc:h2:mem:testdb`, usuari `sa`, contrasenya buida.

Segueix el dossier PDF. Els fitxers `src/test/http/` són proporcionats pel professor.
Ordre: consultes i paginació sobre dades inicials; CRUD; reinici; restriccions; reinici; universitat.
Els IDs del CRUD pressuposen una arrencada nova. Universitat té seqüències independents.

Les dades de demostració són a `src/main/resources/data.sql`: 21 llibres del code along, sense importador ni descàrregues addicionals.

La base compila i arrenca. Els `TODO A`–`TODO D` són parts per completar.
Els mètodes provisionals llancen una excepció amb el bloc pendent; substitueix-los per la implementació o declaració indicada.
Les proves encara han de fallar: són objectius de treball. Comprovació final: `./mvnw verify` (13 proves).

Repàs voluntari, sense lliurament, nota ni termini.
