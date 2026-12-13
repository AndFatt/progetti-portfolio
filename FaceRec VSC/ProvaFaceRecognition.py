import cv2
from simple_facerec import SimpleFacerec

sfr = SimpleFacerec() #crea un oggetto della classe SimpleFacerec
camera = cv2.VideoCapture(0) #seleziona la camera, in questo caso quella principale

sfr.load_encoding_images("images/") #estrae tutte le img della cartella img

print("Avvio finestra!")
while True:

      facciaPiuVicina = None #var che avra le cordinate della faccia piu vicina
      distanzaMin = float("inf") # viene dato il valore float "infinto"
      
      ret , frame = camera.read() #crea un frame (img) dalla camera

      # Trova la dimensione del frame per calcolare il centro
      altezzaFinestraFrame, lunghezzaFinestraFrame, _ = frame.shape
      centroXFrame, centroYFrame = lunghezzaFinestraFrame / 2, altezzaFinestraFrame / 2

      face_locations, face_names = sfr.detect_known_faces(frame)#utilizza la funzione detect_known_faces() dell'oggetto sfr che 


      # Il ciclo `for face_loc, name in zip(face_locations, face_names):` funziona così:
      # - Viene eseguito il metodo `zip(face_locations, face_names)` che unisce due array:
      #   1. `face_locations`, che contiene le coordinate (x1, y1, x2, y2) di ogni volto rilevato.
      #   2. `face_names`, che contiene i nomi associati ai volti riconosciuti (se presenti).
      # - Il metodo `zip()` restituisce un iteratore che produce, per ogni elemento, una tupla 
      #   composta da due parti:
      #   1. La prima parte della tupla (es. `face_loc`) contiene le coordinate di un volto.
      #   2. La seconda parte della tupla (es. `name`) contiene il nome associato a quelle coordinate.
      # - Durante ogni iterazione, il ciclo destruttura automaticamente la tupla generata da `zip()`:
      #   1. Assegna le coordinate del volto alla variabile `face_loc` (che è una tupla indipendente).
      #   2. Assegna il nome della persona alla variabile `name`.
      # 
      # In questo modo, il ciclo `for` permette di accedere, per ogni volto rilevato, sia alle 
      # sue coordinate (tramite `face_loc`), sia al nome corrispondente (tramite `name`).
      # 
      # Ad esempio:
      # Se `face_locations = [(100, 150, 200, 250), (300, 350, 400, 450)]`
      # e `face_names = ["Alice", "Bob"]`,
      # allora `zip(face_locations, face_names)` produrrà le seguenti tuple:
      #   - Iterazione 1: `face_loc = (100, 150, 200, 250)` e `name = "Alice"`.
      #   - Iterazione 2: `face_loc = (300, 350, 400, 450)` e `name = "Bob"`.
      #
      # All'interno del ciclo, le coordinate del volto (`face_loc`) possono essere ulteriormente
      # destrutturate in variabili singole (es. `x1`, `y1`, `x2`, `y2`), mentre il nome (`name`) 
      # può essere usato per identificare chi è la persona.

      for face_loc, name in zip(face_locations, face_names): 
        
        
        y1, x2, y2, x1 = face_loc[0], face_loc[1], face_loc[2], face_loc[3] # Appunto (vedere a contrassegno "***")

        centroFacciaAsseX = (x1 +  x2) / 2
        centroFacciaAsseY = (y1 +  y2) / 2

        # Calcola la distanza dal centro dell'immagine
        distanza = ((centroFacciaAsseX - centroXFrame) * 2 + (centroFacciaAsseY- centroYFrame) * 2) * 0.5

        if distanza < distanzaMin:
          distanzaMin = distanza
          facciaPiuVicina = face_loc[0], face_loc[1], face_loc[2], face_loc[3]
        
        # Nonostante questa variabile non sia una variabile booleana in Python Creando una condizione con una qualsiasi 
        # variabile/array anche se non booleana se essa al suo interno ha valori come (None , 0 , [] ...)
        # la condizione viene contata come False metre se ha un valore effettivo viene conatat come True
        if facciaPiuVicina: #se la variabile facciaPiuVicina ha ancora valore "None" ---> False , altrimenti ---> True

          y1, x2, y2, x1 = facciaPiuVicina[0], facciaPiuVicina[1], facciaPiuVicina[2], facciaPiuVicina[3]
          cv2.putText(frame, name,(x1, y1 - 10), cv2.FONT_HERSHEY_DUPLEX, 1, (0, 0, 200), 2) #scrive il nome della persona sopra il volto rilevato
          cv2.rectangle(frame, (x1, y1), (x2, y2), (0, 0, 200), 4) #disegna un rettangolo attorno al volto utilizzando le coordinate (x1, y1) e (x2, y2)

      cv2.imshow("Frame", frame)

      
      key = cv2.waitKey(1)
      if key == 27:
           break

camera.release()
cv2.destroyAllWindows()


# ***
# Per riconoscere una faccia, banalmente, quello che succede è che lui fa uno screenshot, 
# applica un quadrato attorno al volto e calcola la distanza tramite un modello di intelligenza artificiale, 
# da una linea all'altra del viso (da sinistra a destra), 
# e questo lo fa sia per l'asse orizzontale, cioè l'asse X, sia per l'asse verticale, cioè l'asse Y. 
# Avendo le misure di grandezza della faccia, quindi da ad esempio X1 a X2, Y1 a Y2, 
# si può ricavare il centro della faccia facendo la media, come se fosse un punto su un piano cartesiano. 
# Di fatto, la telecamera, se ci si pensa, è un piano cartesiano dove i punti di esso sono il centro della faccia 
# di ogni individuo che viene individuato.

