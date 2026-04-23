package model;

import java.util.*;

public class SzovegMuveletek {
    private SzovegTarolo tarolo;

    public SzovegMuveletek(SzovegTarolo tarolo){
        this.tarolo= tarolo;
    }
    public int szavakSzama(){
        return tarolo.getSzoveg().split(" ").length;
    }
    public String leghosszabbSzo(){
        String[] szavak = tarolo.getSzoveg().split(" ");
        String max="";
        for (String s: szavak) {
            if(s.length() > max.length()){
                max=s;
            }
        }
        return max;
    }
    public int betuDb(String szo, char betu){
        int db = 0;
        for(char c: szo.toCharArray()){
            if(c==betu){
                db++;
            }
        }
        return db;
    }
    public String kever(String szo){
        if (szo.length() <= 2) {
            return szo;
        }
        char[] kozep = szo.substring(1,szo.length() -1).toCharArray();
        List<Character> lista = new ArrayList<>();

        for(char c: kozep) lista.add(c);
        Collections.shuffle(lista);
        StringBuilder sb = new StringBuilder();
        sb.append(szo.charAt(0));

        for(char c: lista) sb.append(c);
        sb.append(szo.charAt(szo.length() -1));
        return sb.toString();
    }
    public Set<Character> kulonbozoBetuk(){
        Set<Character> set= new TreeSet<>();
        for(char c: tarolo.getSzoveg().toCharArray()){
            if(c!= ' ') set.add(c);
        }
        return set;
    }
    public Map<Character, Integer> betuStatisztika(){
        Map<Character, Integer>map= new TreeMap<>();
        for(char c: tarolo.getSzoveg().toCharArray()){
            if(c==' ') continue;;
            map.put(c, map.getOrDefault(c,0)+1);
        }
        return map;
    }
}
