# Hair Salon MVC

Spring Boot MVC aplikacija za zakazivanje termina kod frizera.

## Opis projekta

Aplikacija omogućava korisniku pregled, dodavanje, izmenu i brisanje termina u frizerskom salonu. Projekat je urađen korišćenjem Spring Boot MVC arhitekture, Thymeleaf template engine-a i application scope čuvanja podataka.

## Tehnologije

* Java 17
* Spring Boot
* Spring MVC
* Thymeleaf
* Maven
* HTML
* CSS

## Funkcionalnosti

* Početna stranica
* Pregled svih termina
* Dodavanje novog termina
* Izmena postojećeg termina
* Brisanje termina
* Validacija forme
* Stilizovan korisnički interfejs

## Model klase

* Appointment
* Client
* Hairdresser
* ServiceModel
* Salon

## Arhitektura projekta

Projekat je organizovan po MVC arhitekturi:

* Model sloj – model klase aplikacije
* Controller sloj – obrada HTTP zahteva
* View sloj – Thymeleaf HTML stranice

Poslovna logika nalazi se u service sloju.

## Pokretanje projekta

U terminalu pokrenuti:

```bash
./mvnw spring-boot:run
```

Nakon pokretanja aplikacija je dostupna na:

```text
http://localhost:8080
```

## Autor

Projekat urađen za predmet IT355 – Web sistemi 2.
