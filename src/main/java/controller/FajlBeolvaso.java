package controller;

import model.SzovegTarolo;

import java.nio.file.Files;
import java.nio.file.Paths;

public class FajlBeolvaso {
    public void beolvas(String fajl, SzovegTarolo tarolo){
        try{
            String szoveg = Files.readString(Paths.get(fajl));
            tarolo.setSzoveg(szoveg);
        }catch(Exception e){
            System.out.println("Hiba a fájl beolvasásakor!");
        }
    }
}
