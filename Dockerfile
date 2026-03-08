# Koristimo lagani Maven imidž sa JDK 17
FROM maven:3.8.5-openjdk-17-slim

# Postavljamo radni direktorijum u kontejneru
WORKDIR /app

# Kopiramo pom.xml da bismo prvo skinuli zavisnosti (bolji caching)
COPY pom.xml .

# Skidamo zavisnosti bez pokretanja testova
RUN mvn dependency:go-offline

# Kopiramo ceo izvorni kod
COPY src ./src

# Komanda za pokretanje testova preko TestNG XML fajla
ENTRYPOINT ["mvn", "test", "-DsuiteXmlFile=testng.xml"]