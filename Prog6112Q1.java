/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prog6112.q1;

/**
 *
 * @author marti
 */
public class Prog6112Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
                String[][]runs = new String[3][3];
        //Kingsmead stadium runs
        runs[0][0]= "5000"; //batsmen: Jacques Kallis
        runs[0][1]= "3800"; //batsmen: Hashim Amla
        runs[0][2]= "4200"; //batsmen: AB De Villiers
        
        //St Georges stadium runs
        runs[1][0]= "3500"; //batsmen: Jacques Kallis
        runs[1][1]= "3700"; //batsmen: Hashim Amla
        runs[1][2]= "3900"; //batsmen: AB De Villiers
        
        //Wanderers stadium runs
        runs[2][0]= "6200"; //batsmen: Jacques Kallis
        runs[2][1]= "5000"; //batsmen: Hashim Amla
        runs[2][2]= "5200"; //batsmen: AB De Villiers
        
        //Highest run for Kingsmead stadium
        for (int i = 0; i < runs.length; i++) {
        for (int j = 0; j < runs[i].length; j++) {
        if (i == 0 && j == 0) {
            System.out.println("Kingmead highest run = " + runs[0][0]);
        }
    }
}
        
        //Highest run for St Georges stadium
        for (int i = 0; i < runs.length; i++) {
        for (int j = 0; j < runs[i].length; j++) {
        if (i == 1 && j == 2) {
            System.out.println("St Georges highest run = " + runs[1][2]);
        }
    }
}
        
        //Highest run for Wanderers stadium
        for (int i = 0; i < runs.length; i++) {
        for (int j = 0; j < runs[i].length; j++) {
        if (i == 2 && j == 0) {
            System.out.println("Wanderers highest run = " + runs[2][0]);
        }
    }
}
        
        // Batsman names for reference
String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB De Villiers"};

// Calculate total runs for each batsman
for (int player = 0; player < runs[0].length; player++) {
    int totalRuns = 0;
    
    // Sum runs for this player across all stadiums
    for (int stadium = 0; stadium < runs.length; stadium++) {
        totalRuns += Integer.parseInt(runs[stadium][player]);
    }
    
    System.out.println(batsmen[player] + " total runs: " + totalRuns);
}
        
//Stadium with the most runs scored
String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};
int maxRuns = 0;
int stadiumIndex = 0;

for (int i = 0; i < runs.length; i++) {
    int stadiumTotal = 0;
    
    for (String playerRuns : runs[i]) {
        stadiumTotal += Integer.parseInt(playerRuns);
    }
    
    System.out.println(stadiums[i] + " Stadium total runs: " + stadiumTotal);
    
    if (stadiumTotal > maxRuns) {
        maxRuns = stadiumTotal;
        stadiumIndex = i;
    }
}

System.out.println("\nStadium with most runs: " + stadiums[stadiumIndex] + " with " + maxRuns + " runs");
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
