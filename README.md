# Vizsgaremek

A feladatod egy backend API projekt elkészítése, általad választott témában.  
A témákhoz összeszedtünk néhány ötletet, kérlek írd be magad ahhoz a témához, amit te választanál. Érdemes mindenkinek egyedi alkalmazást készíteni, próbáljatok meg osztozkodni a témákon.  
Nem csak ezek közül a témák közül lehet választani, ha saját ötleted van, akkor nyugodtan írd hozzá a listához.

[témaötletek](https://docs.google.com/document/d/1ct21ZzbqeV0_Zvw_0k_dwjtEQVKa7aLqE49pB1Uq1eI/edit?usp=sharing)


# Feladat:

Összeszerelő gépek termelési adatainak, és a legyártott termékek adatainak adatbázisban rögzitése. 

Kontollerek:

USER:
  - A gépen dolgozó operátor/gépkezelő 

     A gyár dolgozóinak adatait egy adatbázisban,törzsszám (id) alapján tartjuk nyilván. A termelési adatokban csak a törzsszám 
     fog megjelenni.
 

Végpontok:

  - POST api/users: Új felhasználó létrehozása
  - GET api/users: Felhasználók listázása
  - GET api/users/id: Felhasználó keresése id alapján
  - DELETE api/users/id: Felhasználó törlése
  - PUT api/users/id: Felhasználó nevének módositása
  

MACHINE:
  - Az összeszerelő gép
     A gépeket gépszám alapján tartjuk nyilván. A gépek rögzitik, hogy melyik dolgozó dolgozott a gépen, milyen termékkódú 
     terméket gyártott, illetve a státuszváltozásait, azok időpontjával együtt. 

Végpontok:

- POST api/machines: Új gép létrehozása
- GET api/machines: Gépek listázása
- GET api/machines/id: Gép keresése id alapján
- DELETE api/status: Gépek listázása jelenlegi státusz alapján 
- PUT api/status/id: Gép státuszának módositása


PRODUCT:
- A legyártott termék


  Az egyszerűség kedvéért 3 alkatrészből álló terméket szerelnek össze a gépek. A termékeket a termékkódjuk alapján
  tartjuk nyilván. A rögzitett adatok tartalmazzák a gép, és a dolgozó számát, a gyártás időpontját, a beépülő
  alkatrészek gyártási azonositóját, és ha van, akkor az egyedi azonositóját is.

Végpontok:

- POST api/recipes: Új recept létrehozása
- GET api/recipes: Receptek listázása
- GET api/recipes/id: Recept keresése id alapján
- DELETE api/recipes/id: Recept törlése
- PUT api/recipes/id: Recept adatainak módositása
- POST api/products: Új termék létrehozása
- GET api/products: Termékek listázása

## Követelmények

* Maven projekt
* Spring Boot alkalmazás
* REST API, Swagger, OpenAPI dokumentáció
* SQL backend (pl. MySQL, MariaDB)
* Flyway sémamigráció, SQL táblalétrehozás, adatbetöltés
* Hibakezelés
* Spring Data JPA repository
* Integrációs tesztek
* Konténerizált alkalmazás

## Feladat nagysága

* Legalább két 1-n kapcsolatban lévő tábla
* Legalább két SQL migráció
* Legalább két entitás
* Legalább két controller
* Minden bemenő paraméter validálása
* Legalább egy property beolvasása
* Minden HTTP metódusra legalább egy végpont (`GET`, `POST`, `PUT`, `DELETE`)
* Legalább 60%-os tesztlefedettség, amely tartalmaz egység és integrációs teszteket is
* Egy `Dockerfile`
