 package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
 /*
  *HelloApp UC5
  *
  *@author Jaswanth
  *@version 5.0
  */

 public class Main {
     public static void main(String[] args) {
         String name = "World";

         StringBuilder nameBuilder = new StringBuilder();
         boolean first = true;
         for (String arg : args) {
             if(!first){
                 nameBuilder.append(", ");
             }
             nameBuilder.append(arg);
             first = false;
             name = nameBuilder.toString();
         }

         System.out.println("Hello, " + name + "!");
     }
 }