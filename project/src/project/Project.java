
package project;

import java.util.Random;
import java.util.Arrays;
import java.util.Scanner;
public class Project {

    
    public static void main(String[] args) {
    

    Scanner scanner = new Scanner(System.in);
    // Initialize an array to store the IP address
    int[] ipAddress = new int[4];

    // Use a for loop to read each octet of the IP address
    for (int i = 0; i < 4; i++) {
      System.out.print("Enter octet " + (i + 1) + ": ");
      ipAddress[i] = scanner.nextInt();
    }
    
     // Check the class of the IP address
    int mask = 0;
    if (ipAddress[0] < 128) {
      System.out.println("Class A");
      mask = 8;
    } else if (ipAddress[0] < 192) {
      System.out.println("Class B");
      mask = 16;
    } else if (ipAddress[0] < 224) {
      System.out.println("Class C");
      mask = 24;
    } else if (ipAddress[0] < 240) {
      System.out.println("Class D");
      mask = 0;
    } else {
      System.out.println("Class E");
      mask = 0;
    }

    // Calculate the network number
    int[] network = new int[4];
    for (int i = 0; i < 4; i++) {
      if (i < (mask / 8)) {
        network[i] = ipAddress[i];
      } else {
        network[i] = 0;
      }
    }

    // Print the network number
    System.out.print("Network number: ");
    for (int i = 0; i < 4; i++) {
      System.out.print(network[i]);
      if (i < 3) {
        System.out.print(".");
      }
    }
    System.out.println();
    
    
    //the network mask 
        System.out.println("Network mask");
        int networkmask [] = new int [4];
        for (int i = 0; i < 4; i++) {
           if (i < (mask / 8)) {
        networkmask[i] = 255;
      } else {
        network[i] = 0;
      }
            
       }
        
        // Print the network number
    System.out.print("Network mask: ");
    for (int i = 0; i < 4; i++) {
      System.out.print(networkmask[i]);
      if (i < 3) {
        System.out.print(".");
      }
    }
    System.out.println();
       
   

    // Print the IP address
    System.out.print("You entered: ");
    for (int i = 0; i < 4; i++) {
      System.out.print(ipAddress[i]);
      if (i < 3) {
        System.out.print(".");
      }
    }
    // Convert each octet to a binary string
    String[] binaryOctets = new String[4];
    for (int i = 0; i < 4; i++) {
      binaryOctets[i] = String.format("%8s", Integer.toBinaryString(ipAddress[i])).replace(' ', '0');
    }
    
    // Concatenate the binary octets and print the result
    String binaryIp = String.join(".", binaryOctets);
    System.out.println("Binary representation: " + binaryIp);
  }
    
}