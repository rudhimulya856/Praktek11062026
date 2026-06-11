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
public class CekAngka {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner (System.in);
        int a,b;
        int hasil;
        try{
        System.out.print("Masukkan Bilangan Pertama : ");
        a = input.nextInt();
        System.out.print("Masukkan Bilangan Kedua : ");
        b = input.nextInt();
        hasil = a/b;
        System.out.print(a+"/" + b + " = ");
    } catch(InputMismatchException e){
        System.out.println("Masukkan Nilai Berupa Angka");
    } catch(ArithmeticException e){
        System.out.println("Nilai Ke 2 penyebut tidak boleh 0");
    } catch(Exception e) {
        System.out.println("Error yang Tidak Terduga"+e.getMessage());
    } finally {
        System.out.println("Pengecekan Nilai Selesai");
  } 
 }
}

