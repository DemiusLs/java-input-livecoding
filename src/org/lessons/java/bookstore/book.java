package org.lessons.java.bookstore;

import java.time.LocalDateTime;
import java.util.Scanner;

public class book {

    public static void main(String[] args) {
        
        String titolo = "I promessi sposi";
        boolean isCopertinaFlessibile = true;
        String autore = "Alessandro Manzoni";
        float valutazione = 4.5f;
        int numeroDiVoti = 873;
        String sinossi = "Il testo integrale del capolavoro di Alessandro Manzoni, il romanzo più famoso della letteratura italiana. Un romanzo storico, che unisce cioè elementi veri - storici, appunto - e di invenzione ovvero romanzeschi, una storia come tante che si trasforma pian piano in un affresco epocale tra i più suggestivi di ogni tempo, anche per la capacità di rappresentare la condizione umana in tutte le sue sfumature, dalla consapevolezza del dolore e del male alla scommessa sulla fede, all'inevitabile e drammatico confronto con la storia. Edizione annotata con glossario dei nomi, dei luoghi e delle cose notevoli.";
        String isbn = "978-8844039011";
        float prezzo;
        int numeroPagine = 696;
        float peso = 460f;
        float altezza = 3.8f;
        float larghezza = 12.6f;
        float lunghezza = 19.5f;


        Scanner in = new Scanner(System.in);

        System.out.println("Inserisci il prezzo");
        prezzo  = in.nextFloat();

        System.out.println("Il libro intitolato " + titolo + " che ha copertina flessibile " + isCopertinaFlessibile);
        System.out.println("Scritto da " + autore + " ha una valutazione di media " + valutazione) ;
        System.out.println("Ha un valore di " + prezzo + " $" );


    }

}
