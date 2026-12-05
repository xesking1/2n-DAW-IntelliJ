---
lang: ca-ES
author: David Pons
date: 2026-10-28
---

# UT3 — Base del code along

**CIFP Pau Casesnoves · IFC33C · 2026–2027 · David Pons**

Projecte inicial per construir l'API de cursos i estudiants a classe. Java 25,
Spring Boot 3.5.7, JPA i H2. Importa `pom.xml` a IntelliJ i executa
`Unitat3Application`, o bé `./mvnw spring-boot:run` (`mvnw.cmd` a Windows).

Ja hi ha les entitats `Course` i `Student`, els dos repositoris, els serveis,
`NotFoundException`, la configuració H2 i la càrrega de tres cursos i cinc estudiants.
Són les peces de persistència que es proporcionen fetes per centrar la unitat
en la capa REST. Les dades es recreen amb cada arrencada.

Programarem DTO, mappers, controladors, validació i errors. Després afegirem
Spring Security al POM i programarem els comptes, els permisos i l'endpoint privat.
El projecte inicial arrenca però encara no ofereix les rutes de l'API.

Els fitxers `http/01-api.http` i `http/02-seguretat.http` són els casos de comprovació
del projecte acabat. Els seus resultats esperats s'assoleixen a mesura que
implementam cada bloc; no són comprovacions superades a la base inicial.
Les capçaleres Basic del primer fitxer s'empraran quan afegim la seguretat.

La connexió H2 del servidor no és el compte d'accés del consumidor de l'API.
La consola H2 està desactivada; l'aplicació només escolta a l'ordinador local.
