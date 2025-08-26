package com.ferragnez.party;

import java.util.Scanner;

public class CheckGuest {

    public static void main(String[] args) {
        
        String[] guestList = {"Dua Lipa", "Paris Hilton", "Manuel Agnelli", "J-Ax", "Francesco Totti", "Ilary Blasi", "Bebe Vio", "Luis", "Pardis Zarei", "Martina Maccherone", "Rachel Zeilic"};
        

        Scanner scan = new Scanner(System.in);
        System.out.println( "Chi va la? Si identifichi" );
        String person = scan.nextLine();

        scan.close();
        boolean isInList = false;

/* 
        for ( int i = 0 ; i < guestList.length ; i++ ){
            if(person.trim().toUpperCase().equals(guestList[i].toUpperCase())){

                System.out.println( "Benvenuto " + guestList[i] + " alla festa dei Ferragnez" );
                isInList = true;
                break;
            }
        }
*/
        int index = 0 ;
         while(index < guestList.length && !isInList ){

            if(person.trim().toUpperCase().equals(guestList[index].toUpperCase())){
                System.out.println( "Benvenuto " + guestList[index] + " alla festa dei Ferragnez" );
                isInList = true;

            }else{
                index++;
            }
       }

       if (!isInList)  System.out.println( "Mi spiace ma non sei in lista" );

        

      

    }
}
