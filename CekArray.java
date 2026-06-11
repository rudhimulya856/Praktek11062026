/*
 * Nama : Rudhi Mulya Putra
 * NIM  : 2501083003
 */
package com.mycompany.praktek11062026;

/**
 *
 * @author dhiii
 */
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Arrays;
public class CekArray {
    
    @SuppressWarnings("empty-statement")
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int[] angka = {10,20,30,40,50};
     try{
        System.out.print("Mau ditampilkan array indeks ke berapa = ");
        int index = input.nextInt();
        System.out.println("Nilai Array adalah = "+angka[index]);
        System.out.print("Mau dibagi berapa ? ");
        int n = input.nextInt();
        int hasil = angka[index]/n;
        System.out.println("Hasil Pembagian = "+hasil);
     } catch (InputMismatchException ex){
         System.out.println("Pastikan input berupa bilangan bulat!");
     } catch (ArithmeticException e){
         System.out.println("Angka pembagian tidak boleh 0!");
     } catch (ArrayIndexOutOfBoundsException e){
         System.out.println("Index diluar range array!");
     } finally {
         System.out.println("---- Tampilan Array ----");
         System.out.println ("cara 1 = ");
         for(int i=0;i<angka.length;i++)
              System.out.print(" "+angka[i]);
         System.out.println();
         System.out.println(" cara 2 = ");
         System.out.println("Isi array = "+Arrays.toString(angka));
     } 
    }
    
    
}