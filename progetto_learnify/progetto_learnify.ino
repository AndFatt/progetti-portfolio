/*
 PROGETTO: LEARNFY (nome del robot: Archeo)
 AUTORE: Andrea Fattori
 ULTIMA MODIFICA: 05/07/2024

 FUNZIONALITÀ
  - Comandi a parole chiave ricevuti via Bluetooth
  - Risposte audio casuali riprodotte da modulo SD
  - Modalità "Sapevi che...": curiosità audio su vari argomenti
  - Modalità "Seguimi": il robot segue un oggetto misurandone la
    distanza con il sensore a ultrasuoni HC-SR04
  - Modalità "Gioca con l'oggetto"

 SVILUPPI FUTURI
  - Aggiungere i comandi "Come funziona la modalità...?" e
    "Quali sono le modalità disponibili?"
  - Azioni casuali in assenza di comandi (saluto, invito a giocare,
    curiosità), per non apparire statico
  - Rendere la gestione dei file audio più ordinata
  - Test completo di tutti i comandi, compresa la modalità "Seguimi"
*/

#include <SoftwareSerial.h>
#include <DFRobotDFPlayerMini.h>
#include <Servo.h>  



//Modulo Bluethoot
const int pinTXBluethoot = 4;
const int pinRXBluethoot = 3;

//Modulo DfPlayerMini
const int pinDfPlayerBusy = 5; //da cambiare in base al posizionamento
const int pinRXDfPlayer = 2;
const int pinTXDfPlayer = 7;


//Servo Motore
const int pinSegnaleServoBraccioDestro = 6;  // da cambiare in base al posizionamento (va in un pin con la tilde)

//Sensore Ultrasuoni

long distanza;
char inputUtentePerStop;
const int pinTrig = 12;  // da cambiare in base al posizionamento
const int pinEcho = 13;  // idem

//Motore DC (direct current)
const int valoreDutyCicleMotori = 204;

const int ENA = 9;//pin PWM
const int ENB = 10;//pin PWM

// da mettere su pin digitali
const int Motore_IN1 = 14;//A0
const int Motore_IN2 = 15;//A1
const int Motore_IN3 = 16;//A2
const int Motore_IN4 = 17;//A3
const int passiPerGiroCompleto = 200;

//Variabili varie
int ValoreInt; // var. per contenimento numero corso
int numeroAudio;
int numeroRandom;

//Input generali (x i comandi)
char inputUtente;
bool inputUtenteRicevuto = false;
bool comandoDefaultGiaEseguito = false;


DFRobotDFPlayerMini ModuloDfPlayerMiniLearnify; // creazione del "oggetto" per df player mini
SoftwareSerial PinRicezioneETrasferimentoDatiDelModuloDfPlayer(pinRXDfPlayer, pinTXDfPlayer);  // SETTAGGIO DEI PIN DIGITALI PER AVERE FUNZIONE DI RX E TX per df player
SoftwareSerial ModuloBluetoothLearnify(pinRXBluethoot, pinTXBluethoot);  // SETTAGGIO DEI PIN DIGITALI PER AVERE FUNZIONE DI RX E TX SU MODULO BLUETHOOT
Servo ServoMotoreLearnifyBraccioDestro; //creazione del "oggetto" per servo motore


char letturaInputBluethoot();
char letturaInputSeriale();
long rilevaDistanza(); 
int estraiRandom(int minimoEstraibile , int numeroAttivitaDisponibili);

void setup() {
Serial.println("void setup() - INGRESSO EFFETTUATO");

  Serial.println("entra in setup()");
  // dichiarazione velocitra bts di comunicazione degli oggetti precendentemente creati (bts = 9600)
  Serial.begin(9600);  
  PinRicezioneETrasferimentoDatiDelModuloDfPlayer.begin(9600);
  ModuloDfPlayerMiniLearnify.begin(PinRicezioneETrasferimentoDatiDelModuloDfPlayer);
  ModuloBluetoothLearnify.begin(9600);                   

  ModuloDfPlayerMiniLearnify.volume(30); // settaggio volume delle riproduzioni del df player (val. 30 e' il max)
  ServoMotoreLearnifyBraccioDestro.attach(pinSegnaleServoBraccioDestro); //dichiarazione del pin dedicato x trasmetter il segnale al servo
  ServoMotoreLearnifyBraccioDestro.write(0); // posizionamento iniziale del servo all'avvio del roboto a 0°
  
  // settaggio pin del modulo ultrasuoni ( SR04 ) in input/output 
  pinMode(pinTrig, OUTPUT);
  pinMode(pinEcho, INPUT);

  pinMode(ENA, OUTPUT);
  pinMode(ENB, OUTPUT);
  pinMode(Motore_IN1, OUTPUT);
  pinMode(Motore_IN2, OUTPUT);
  pinMode(Motore_IN3, OUTPUT);
  pinMode(Motore_IN4, OUTPUT);

  Serial.println("arriva a fine setup()");
}

void loop() {
  
  

  /*IL .AVAILABLE CONTROLLA SE SI HA RICEVUTO UN INPUT
  **/
  if (Serial.available()) {       // CONTROLLA SE NEL MONITOR SERIALE DEL PC  E' STATO INVIATO UN INPUT
    inputUtente = letturaInputSeriale(); // RICHIAMA FUNZIONE
    Serial.print("\n-input seriale");
    Serial.print("\n-input : ");
    Serial.print(inputUtente);
    inputUtenteRicevuto = true;
  }

  if (ModuloBluetoothLearnify.available()) {       //IDEM DEL IF .AVAILABLE , MA QUI DEL SERIALE DEL MODULO BLETHOOT
    ModuloBluetoothLearnify.print("\n-entra in available");
    inputUtente = letturaInputBluethoot();
    Serial.print("\n-input bluethoot");
    Serial.print("\n-input : ");
    Serial.print(inputUtente);
    inputUtenteRicevuto = true;
  }

  

  if(inputUtente == 't') // input vocale: stop - ferma tutto
  {
    // nel caso di bug o nel caso in cui si vuole fermare audio df player, questo resetta tutto.
    ModuloDfPlayerMiniLearnify.stop(); // ferma audio df player
    ServoMotoreLearnifyBraccioDestro.write(0);
    analogWrite(ENA, 0);
    analogWrite(ENB, 0);
    inputUtente = '\0'; // azzeramento della variabile char
  }
  
  if(inputUtente == 'p') // input: audio in pausa - mette in pausa l'audio del df player
  {
    ModuloDfPlayerMiniLearnify.pause();
  }
  
  if(inputUtente == 'c') // input: ripendi audio - riprende l'audio da dove e' stato messo in pausa
  {
    ModuloDfPlayerMiniLearnify.start();
  }

/*
  if ( (inputUtenteRicevuto == true) && (digitalRead(pinDfPlayerBusy) == HIGH) )
  {
    |!| MESSO IN COMMENTO PERCHE': 
    * (1) PERCHE' DA RIVEDERE PER LA LOGICA DEL BOOL (inputUtente), UTILIZZATA PER EVITARE DI ENTRAE IN SWITCH ANCHE SE COMANDO NON RICEVUTO, OTTIMIZZANO IL PROGRAMMA.
    * (2) PERCHE IL PIN BUSY DEL DF PLAYER NON E' STATO CONNESSO AL SUDDETTO PIN COME SCELTA PER IL PRIMO TEST GENERALE.
    */

    inputUtenteRicevuto = false; // COSI DA FARE IN MODO CHE SI ENTRI NEL CASE SOLO UNA VOLTA PER OGNI INPUT RICEVUTO
    comandoDefaultGiaEseguito = false;

    switch (inputUtente) 
    {

      //            |!| COMANDI TIPOLOGIA "INFORMATIVI" |!|

      case 'l': //input: a cosa possiamo giocare? / what can we play?
        ModuloDfPlayerMiniLearnify.playFolder(1, 6);  //  audio = spiegazione delle due modalità + comandi: quali sono i corsi/quiz disponibili 
        break;

      case 'o':  // input: quali sono i CORSI disponibili / What is the available courses? /-/ DA COMPLETARE! - disattivata perche non impostati quali corsi saranno fatti
        //ModuloDfPlayerMiniLearnify.playFolder(0, 0); //- audio = elenco CORSI disponibili + comando "avvia CORSO"
        break;

      case 'u':   // input: quali sono i QUIZ disponibili / What is the available courses? /-/ DA COMPLETARE! - disattivata perche non impostati quali corsi saranno fatti ( e di consgenza i quiz correlati)
        //ModuloDfPlayerMiniLearnify.playFolder(0, 0);  // - audio = elenco   QUIZ disponibili + comando "avvia QUIZ"
        break;


      //-----------------------------------------------------------------------------------------------------------------------------------------------

      //            |!| COMANDI TIPOLOGIA "INTERAZIONE GENERALE" |!|

      case 'h':// input vocale: Hello!/ciao!
        Serial.print("\n-ENTRA IN SWITCH, variabile: ");
        Serial.print(inputUtente);
        numeroAudio = 3;
        Serial.print("\n-entra ciao");
        numeroRandom = estraiRandom( 1 , numeroAudio ); // estrae numero casuale tra 1 e 2

        ModuloDfPlayerMiniLearnify.playFolder(1, numeroRandom); 
        // riproduce dalla certella "01" uno dei due audio dopsonibili al suo interno come risposta in base al numero estratto dal random
        
        Serial.print("\n-variabile dopo h: ");
        Serial.print(inputUtente);
        break;

      case 'n': // input: qual' e il tuo nome?/whats is your name?
        ModuloDfPlayerMiniLearnify.playFolder(1, 4); // riproduce file n3 nella cartella "01" 
        break;

      case 'f':  // input: dammi il cinque! / give me a five!
        Serial.print("\n-ENTRA IN SWITCH, variabile: ");
        Serial.print(inputUtente);
        delay(150);// piccola pausa per evitare una sequenza di istruzioni troppo veloce 

        ModuloDfPlayerMiniLearnify.playFolder(1, 5);
        delay(500); // piccola pausa per fare in modo che l'audio parta prima del movimento del servo 

  
        ServoMotoreLearnifyBraccioDestro.write(150);  // Ruota il servo a 150 gradi
        delay(5000);// Aspetta 3/4 secondi
        ServoMotoreLearnifyBraccioDestro.write(0);    // Riporta il servo a 0 gradi
        Serial.print("\n-entrato in five");
        delay(1000); // pausa (fa sempre bene con istruzioni di lunga durata)   
        comandoDefaultGiaEseguito = false;
        break;


      case 's':  // input: avvia una canzone / play a song
        numeroAudio = 5;// n canzoni disponibili

        numeroRandom = estraiRandom(1, numeroAudio);
        ModuloDfPlayerMiniLearnify.playFolder(2, numeroRandom);  // riproduce file casuale nella cartella "02" (cartella dedicata alle canzoni)
        break;


        case 'm': // input vocale: seguimi
        ModuloBluetoothLearnify.print("entra in seguimi");
        while (true)
        {
          inputUtentePerStop = '\0';
          if (ModuloBluetoothLearnify.available()) 
          {
            inputUtentePerStop = letturaInputBluethoot(); 
          } 
      
          if (Serial.available()) 
          {
            inputUtentePerStop = letturaInputSeriale();
            Serial.println("INPUT RICEVUTO!");
          }

          if (inputUtentePerStop == 't') // se input utente detto == "stop" (nel caso il segnale al arduino sarebbe equivale a un 't')
          {
            Serial.println("FINE COMANDO SEGUIMI");
            break;  // finisce il while
          }       

          distanza = rilevaDistanza();
          delay(500);
          if (distanza > 0 && distanza < 4)
          {
              //va indiero
              analogWrite(ENA, valoreDutyCicleMotori);
              analogWrite(ENB, valoreDutyCicleMotori);
              digitalWrite(Motore_IN1, LOW);
              digitalWrite(Motore_IN2, HIGH);
              
              digitalWrite(Motore_IN3, HIGH);
              digitalWrite(Motore_IN4, LOW);

              delay(1000);

              //FERMA IL MOVIMENTO DI ANDARE AVANTI (SENNO' SAREBBE INFINITO)
              digitalWrite(Motore_IN1, LOW);
              digitalWrite(Motore_IN2, LOW);

              digitalWrite(Motore_IN3, LOW);
              digitalWrite(Motore_IN4, LOW);
          }
          else if (distanza >= 4 && distanza <= 15)
          {
            ModuloDfPlayerMiniLearnify.playFolder(8, 5); // audio "pronto a colpire! di shot per procedere"
            while (true)
            {
              if (ModuloBluetoothLearnify.available()) 
              {
                inputUtentePerStop = letturaInputBluethoot(); 
              } 
          
              if (Serial.available()) 
              {
                inputUtentePerStop = letturaInputSeriale();
                Serial.println("INPUT RICEVUTO!");
              }
              
              if (inputUtentePerStop == 's')
              {
                //audio bam/bom (casuale)
                numeroAudio = 2;
                numeroRandom = estraiRandom( 1 , numeroAudio );
                ModuloDfPlayerMiniLearnify.playFolder(8, numeroRandom);

                ServoMotoreLearnifyBraccioDestro.write(150);  // Ruota il servo a 150 gradi
                delay(2500);// Aspetta 3/4 secondi
                ServoMotoreLearnifyBraccioDestro.write(0);    // Riporta il servo a 0 gradi
                Serial.print("\n-entrato in five");
                delay(1000); // pausa (fa sempre bene con istruzioni di lunga durata)
                break;
              }

              distanza = rilevaDistanza();
              delay(500);

              if (distanza == 0 || distanza >= 16)
              {
                ModuloDfPlayerMiniLearnify.playFolder(8, 4); // audio "penso che l'oggetto si sia spostato"
                break;
              }
            }
            
             
          }
          else if (distanza >= 16 && distanza < 150)
          {
            while (true)
            {
              ModuloDfPlayerMiniLearnify.playFolder(8, 8); // da spostare poi fuori dal while true
              //audio "sembra lontano...mi avvicineò all'oggetto"

              //va avanti
              analogWrite(ENA, valoreDutyCicleMotori);
              analogWrite(ENB, valoreDutyCicleMotori);
              digitalWrite(Motore_IN1, HIGH);
              digitalWrite(Motore_IN2, LOW);
              
              digitalWrite(Motore_IN3, LOW);
              digitalWrite(Motore_IN4, HIGH);

              delay(2000);

              //FERMA IL MOVIMENTO DI ANDARE AVANTI (SENNO' SAREBBE INFINITO)
              digitalWrite(Motore_IN1, LOW);
              digitalWrite(Motore_IN2, LOW);

              digitalWrite(Motore_IN3, LOW);
              digitalWrite(Motore_IN4, LOW);

              distanza = rilevaDistanza();
              delay(500);

              if (distanza >= 4 && distanza <= 15)
              {
                break;
              }
            }
          }
          else if (distanza == 0 || distanza >= 151) // distanza troppo lontana - si avvicina x un tentativo di rilevare
          {
            
              ModuloDfPlayerMiniLearnify.playFolder(8, 6);//audio "Ehi...Ma dov'è finito (l'oggetto)"

              //va avanti
              Serial.println("va avanti");
              analogWrite(ENA, valoreDutyCicleMotori);
              analogWrite(ENB, valoreDutyCicleMotori);
              digitalWrite(Motore_IN1, HIGH);
              digitalWrite(Motore_IN2, LOW);
              
              digitalWrite(Motore_IN3, LOW);
              digitalWrite(Motore_IN4, HIGH);

              delay(2000);

              //si ferma
              digitalWrite(Motore_IN1, LOW);
              digitalWrite(Motore_IN2, LOW);

              digitalWrite(Motore_IN3, LOW);
              digitalWrite(Motore_IN4, LOW);

              //GIRA DA UN LATO - MISURA SE PRESENTE UN OGGETTO
              analogWrite(ENA, valoreDutyCicleMotori);
              analogWrite(ENB, valoreDutyCicleMotori);
              digitalWrite(Motore_IN1, HIGH);
              digitalWrite(Motore_IN2, LOW);
              
              digitalWrite(Motore_IN3, HIGH);
              digitalWrite(Motore_IN4, LOW);
              
              delay(1500);
              //FERMA IL MOVIMENTO DI GIRARE (SENNO SAREBBE INFINITO)
              digitalWrite(Motore_IN1, LOW);
              digitalWrite(Motore_IN2, LOW);

              digitalWrite(Motore_IN3, LOW);
              digitalWrite(Motore_IN4, LOW);

              distanza = rilevaDistanza();
              delay(500);
              
              
              if(distanza == 0 || distanza >= 151) // se da quel lato non misura nulla in quel lasso di cm
              {
                //GIRA NELL'ALTRO LATO - MISURA SE PRESENTE UN OGGETTO
                analogWrite(ENA, valoreDutyCicleMotori);
                analogWrite(ENB, valoreDutyCicleMotori);
                digitalWrite(Motore_IN1, LOW);
                digitalWrite(Motore_IN2, HIGH);
                
                digitalWrite(Motore_IN3, LOW);
                digitalWrite(Motore_IN4, HIGH);

                delay(2500);

                //FERMA IL MOVIMENTO DI GIRARE (SENNO SAREBBE INFINITO)
                analogWrite(ENA, 0);
                analogWrite(ENB, 0);

                distanza = rilevaDistanza();
                delay(500);
              }

              if (distanza == 0 || distanza >= 151) // se non trova nulla...
              {
                ModuloDfPlayerMiniLearnify.playFolder(8, 3);//audio "non ho idea di dove sia finito l'oggetto"
                ModuloBluetoothLearnify.print("! ATTENTION ! , THE OBJECT HAS BEEN LOST, THE COMMAND HAS BEEN RESET");
                break;
              }

              ModuloDfPlayerMiniLearnify.playFolder(8, 7);//audio "trovato!"

          }
        }
        break;


        //|!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| |!| 


        case 'b': // input vocale: gioca con l'oggetto / playin with the object
          while (true)
          {
            inputUtentePerStop = '\0';
            if (ModuloBluetoothLearnify.available()) 
            {
              inputUtentePerStop = letturaInputBluethoot(); 
            } 
        
            if (Serial.available()) 
            {
              inputUtentePerStop = letturaInputSeriale();
              Serial.println("INPUT RICEVUTO!");
            }

            if (inputUtentePerStop == 't') // se input utente detto == "stop" (nel caso il segnale al arduin sarebbe equivale a un 't')
            {
              Serial.println("FINE COMANDO SEGUIMI");
              break;  // finisce il while
            }       

            distanza = rilevaDistanza();
            delay(500);

            if (distanza >= 1 && distanza <= 10)
            {
              ServoMotoreLearnifyBraccioDestro.write(150);  // Ruota il servo a 150 gradi
              delay(2500);// Aspetta 3/4 secondi
              ServoMotoreLearnifyBraccioDestro.write(0);    // Riporta il servo a 0 gradi
              Serial.print("\n-entrato in five");
              delay(1000); // pausa (fa sempre bene con istruzioni di lunga durata) 
            }
            else if (distanza >= 11 && distanza < 25)
            {
              while (true)
              {
                //va avanti
                analogWrite(ENA, valoreDutyCicleMotori);
                analogWrite(ENB, valoreDutyCicleMotori);
                digitalWrite(Motore_IN1, HIGH);
                digitalWrite(Motore_IN2, LOW);
                
                digitalWrite(Motore_IN3, LOW);
                digitalWrite(Motore_IN4, HIGH);

                delay(2000);

                //FERMA IL MOVIMENTO DI ANDARE AVANTI (SENNO' SAREBBE INFINITO)
                analogWrite(ENA, 0);
                analogWrite(ENB, 0);

                distanza = rilevaDistanza();
                delay(500);

                if (distanza >= 1 && distanza <= 10)
                {
                  break;
                }
              }
            }
            else if (distanza == 0 || distanza >= 25) // distanza troppo lontana - si avvicina x un tentativo di rilevare
            {
                //va avanti
                analogWrite(ENA, valoreDutyCicleMotori);
                analogWrite(ENB, valoreDutyCicleMotori);
                digitalWrite(Motore_IN1, HIGH);
                digitalWrite(Motore_IN2, LOW);
                
                digitalWrite(Motore_IN3, LOW);
                digitalWrite(Motore_IN4, HIGH);

                delay(2000);

                //si ferma
                analogWrite(ENA, 0);
                analogWrite(ENB, 0);

                //GIRA DA UN LATO - MISURA SE PRESENTE UN OGGETTO
                analogWrite(ENA, valoreDutyCicleMotori);
                analogWrite(ENB, valoreDutyCicleMotori);
                digitalWrite(Motore_IN1, HIGH);
                digitalWrite(Motore_IN2, LOW);
                
                digitalWrite(Motore_IN3, LOW);
                digitalWrite(Motore_IN4, HIGH);
                
                delay(1500);
                //FERMA IL MOVIMENTO DI GIRARE (SENNO SAREBBE INFINITO)
                analogWrite(ENA, 0);
                analogWrite(ENB, 0);

                distanza = rilevaDistanza();
                delay(500);
                
                
                if(distanza == 0 || distanza >= 25) // se da quel lato non misura nulla in quel lasso di cm
                {
                  //GIRA NELL'ALTRO LATO - MISURA SE PRESENTE UN OGGETTO
                  analogWrite(ENA, valoreDutyCicleMotori);
                  analogWrite(ENB, valoreDutyCicleMotori);
                  digitalWrite(Motore_IN1, HIGH);
                  digitalWrite(Motore_IN2, LOW);
                  
                  digitalWrite(Motore_IN3, LOW);
                  digitalWrite(Motore_IN4, LOW);

                  delay(1500);

                  //FERMA IL MOVIMENTO DI GIRARE (SENNO SAREBBE INFINITO)
                  analogWrite(ENA, 0);
                  analogWrite(ENB, 0);

                  distanza = rilevaDistanza();
                  delay(500);
                }

                if (distanza == 0 || distanza >= 25) // se non trova nulla...
                {
                  ModuloBluetoothLearnify.print("! ATTENTION ! , THE OBJECT HAS BEEN LOST, THE COMMAND HAS BEEN RESET");
                  //aggiugere un suono per ritrovarlo? da fare in modo anche che se la distanza arriva a 60 si ferma il suono
                  break;
                } 

            }
          }
        break;


      //-----------------------------------------------------------------------------------------------------------------------------------------------

      //            |!| COMANDI TIPOLOGIA "CULTURALI" |!|


      case 'i': //input: dimmi in indovinello (indovina i paesi/monumenti)
        numeroAudio = 10;
        numeroRandom = estraiRandom(1, numeroAudio);
        ModuloDfPlayerMiniLearnify.playFolder(5, numeroRandom);  // riproduce uno dei 10 indovinelli a tema geografico/monumentistico
        break;


      case 'e': // indovina la celebrita' - chi ha il inventato la/il...
        numeroAudio = 10;
        numeroRandom = estraiRandom(1, numeroAudio);
        ModuloDfPlayerMiniLearnify.playFolder(6, numeroRandom);  // riproduce uno dei 20 indovinelli a tema celebrita'
        break;


      case 'k': // sapevi che... // Input vocale: dimmi una curiosità
        numeroAudio = 15;
        numeroRandom = estraiRandom(1, numeroAudio);
        ModuloDfPlayerMiniLearnify.playFolder(7, numeroRandom);  // riproduce uno dei 20 indovinelli a tema celebrita'
        break;  


      case 'r':  // input: avvia CORSO / play COURSE
        ModuloDfPlayerMiniLearnify.playFolder(1, 7);
          
        while (true) 
        {
          //scelta del numero del corso da avviare
          if (ModuloBluetoothLearnify.available()) 
          {
            ValoreInt = letturaInputBluethoot();
            inputUtenteRicevuto = true;
            break;
          }

          if (Serial.available()) 
          {
            ValoreInt = letturaInputSeriale();
            inputUtenteRicevuto = true;
            break;
          }//DA COMPLETARE
        
        }
        break;


      case 'z':  // input: avvia QUIZ / play QUIZ
        ModuloDfPlayerMiniLearnify.playFolder(1, 8);
         

        while (true) 
        {
          //scelta del numero del quiz da avviare
          if (ModuloBluetoothLearnify.available()) {
            ValoreInt = letturaInputBluethoot();
            inputUtenteRicevuto = true;
            break;
          }

          if (Serial.available()) {
            ValoreInt = letturaInputSeriale();
            inputUtenteRicevuto = true;
            break;
          }//DA COMPLETARE
        
        }
        break;


      default:
        break;


    }  //fine switch dei comandi

  
  Serial.print("\n-variabile  prima di pulizia: ");
  Serial.print(inputUtente);

  inputUtente = '\0'; //azzera variabile
  Serial.flush(); // Pulisci il buffer seriale
  delay(2000); // piccola pausa per far riposare la scheda

} // fine void loop

char letturaInputBluethoot() 
{
    char inputRicevuto = ModuloBluetoothLearnify.read();  // Leggi l'input dal modulo Bluetooth
    if (inputRicevuto != -1) 
    {
      inputRicevuto = tolower(inputRicevuto);
    }
    return inputRicevuto;
}

char letturaInputSeriale()
{   
    char inputRicevuto = Serial.read();  // Leggi l'input dal modulo Bluetooth
    if (inputRicevuto != -1) 
    {
      inputRicevuto = tolower(inputRicevuto);
    }
    return inputRicevuto;
}

long rilevaDistanza()
{       
  digitalWrite(pinTrig, LOW);
  delayMicroseconds(2);
  
  // Invia un impulso di 10 microsecondi dal trigger pin
  digitalWrite(pinTrig, HIGH);
  delayMicroseconds(10);
  digitalWrite(pinTrig, LOW);
  
  // Leggi il tempo di ritorno dell'eco
  long tempo = pulseIn(pinEcho, HIGH);
  
  // Calcola la distanza in centimetri
  long distanzaRilevata = tempo * 0.034 / 2;
  
  // Stampa la distanza sulla porta seriale
  Serial.print("Distanza: ");
  Serial.print(distanzaRilevata);
  Serial.println(" cm");
  
  
  return distanzaRilevata;
}

int estraiRandom (int minimoEstraibile , int numeroAttivitaDisponibili)
{
  numeroAttivitaDisponibili++;
  int numeroRandomEstratto = random(minimoEstraibile, numeroAttivitaDisponibili);
  return numeroRandomEstratto;
}



