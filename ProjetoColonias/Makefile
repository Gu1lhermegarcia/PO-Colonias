.PHONY: executar compilar testar

executar: compilar
	java -cp build/classes frontend.Main

compilar:
	mkdir -p build/classes
	javac --release 17 -encoding UTF-8 -d build/classes src/backend/*.java src/frontend/*.java

testar: compilar
	javac --release 17 -encoding UTF-8 -cp build/classes -d build/classes testes/TesteSistema.java
	java -cp build/classes testes.TesteSistema
