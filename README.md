# Feelgood-tattoo-API

Detta är backend-API:et till ett litet projekt. Det finns även en frontend byggd i React som fungerar som en prototyp för hemsidan.

## Teknikstack

Projektet är byggt med:

- Java 21  
- Spring Boot  
- MongoDB  
- Maven  
- Spring Security  
- Cloudinary (för att spara bilder)  
- JWT (för autentisering med tokens)  
- `.env`-fil (för känsliga miljövariabler)  

---

## Kom igång

### 1. Klona detta repo

```bash
git clone https://github.com/Monika-feg/Feelgood-tatto-API
```

### 2. Klona även frontend-repot

```bash
git clone https://github.com/Monika-feg/Feelgood-tatto-React
```

### 3. Skapa en databas i MongoDB Atlas
om du inte redan har ett konto- skapa ett och sätt upp en databas.

### 4. Uppdatera `application.properties` 
Ändra e-postadressen som används i projectet. Se följande text om hur man kopplar sin mail till projektet längre ner.


### 5. Skapa en `.env`-fil
lägg till följande variabler: 
```env
EMAIL_PASSWORD=din_eposts_lösenord
JWT_SECRET=din_64_tecken_långa_secretkey
```
### 6. Starta projectet



### ✉️ E-postkonfiguration (Gmail)

För att kunna skicka e-post via Gmail i projektet behöver du göra några inställningar i ditt Google-konto:

1. **Aktivera tvåstegsverifiering**  
   Logga in på [https://myaccount.google.com/security](https://myaccount.google.com/security) och slå på tvåstegsverifiering om det inte redan är gjort.

2. **Skapa ett app-lösenord**  
   När tvåstegsverifiering är aktiverad:
   - Gå till "App-lösenord"
   - Välj typ: **Mail**
   - Välj enhet: **Anpassat namn** (t.ex. "Spring Boot")
   - Kopiera det 16-teckniga lösenordet som Google genererar

3. **Använd app-lösenordet i din konfiguration**

Om du använder `application.properties`:

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=dinmail@gmail.com
spring.mail.password=APP-LÖSENORDET-HÄR
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
