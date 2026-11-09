

Funcion pedirJugador(numJugador, nombreJugador Por Referencia)
	Escribir "Introduzca nombre del jugador",numJugador;
	Leer nombreJugador;
FinFuncion

Funcion obtenerGanador(jugador1, jugador)
	Definir conta1, conta2, numAleatorio Como Entero;
	Definir finalizado Como Logico;
	Definir resultado Como Cadena;
	
	conta1<-0;
	conta2<-0;
	finalizado<-Falso;
	
	Mientras !finalizado Hacer
		numAleatorio<- Aleatorio(0,1);
		Si numAleatorio == 0 Entonces
			conta1<- conta1 +1;
		SiNo
			conta2<-conta2 +1;
		FinSi
		
		//6-0 6-1 6-2 6-3 6-4 0-6 1-6.. 4-6    -    7-5 7-6
		Si ((conta1 == 6 o conta2 ==6) Y abs(conta1 - conta2) >=2) o (conta1==7 o conta2==7) Entonces
			finalizado<-Verdadero;
		FinSi
		
		Escribir conta1 , " - ", conta2;
	FinMientras
	
	SI conta1 > conta2 Entonces
		Escribir "El gandor del set es ", jugador1, " por ",conta1,"-",conta2;
	SiNo
		Escribir "El gandor del set es ", jugador2, " por ",conta2,"-",conta1;
	FinSi
	
FinFuncion

Algoritmo similadorSet
	
	Definir jugador1,jugador2 Como Cadena;
	
	//Pedir los nombres de los jugadores
	pedirJugador(1, jugador1);
	pedirJugador(2, jugador2);
	
	obtenerGanador(jugador1, jugador);
	
FinAlgoritmo
