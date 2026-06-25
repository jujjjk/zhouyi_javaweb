$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = 'C:\Program Files\Java\jdk-21\bin;' + $env:Path
Set-Location d:\java_workshop\st85230132vb\backend
mvn spring-boot:run
