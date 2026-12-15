# Compiles, packages and runs the greeting. Usage: .\build.ps1 [name]
param([string]$Name = "World")

Remove-Item -Recurse -Force out, hello.jar -ErrorAction SilentlyContinue
javac -d out src/at/htlleonding/hello/*.java
jar --create --file hello.jar --main-class at.htlleonding.hello.HelloWorld -C out .
java -jar hello.jar $Name
