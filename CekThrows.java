/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktek11062026;

/**
 *
 * @author dhiii
 */
import java.util.Scanner;
public class CekThrows {
    // method exception
    public static void CekAngka (int a)throws Exception{
        // body throw
        if(a<0){
            throw new Exception("Nilai tidak boleh negatif");
        }else if (a>100){
            throw new Exception("Nilai tidak boleh melebihi 100");
        }
    }
    
    
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan sebuah angka = ");
        int angka = in.nextInt();
        try{
              CekAngka(angka);
              System.out.println("Nilai berhasil disimpan!");    
        } catch (Exception ex){
            System.out.println("Eror"+ex.getMessage());
        }
    }
}