package controller;

import model.SzovegMuveletek;
import model.SzovegTarolo;
import view.GuiView;
import view.KonzolView;

public class Controller {
    private SzovegTarolo tarolo= new SzovegTarolo();
    private SzovegMuveletek muveletek= new SzovegMuveletek(tarolo);
    private FajlBeolvaso beolvaso = new FajlBeolvaso();
    private KonzolView konzol = new KonzolView();
    private GuiView gui= new GuiView();

    public Controller(){
        beolvaso.beolvas("szoveg.txt", tarolo);
        konzol.kiir("Szavak száma: " +muveletek.szavakSzama());
        init();
        gui.setVisible(true);
    }

    public void init(){
        gui.getBtnEredeti().addActionListener(e ->{
            gui.getTextArea().setText(tarolo.getSzoveg());
        });
        gui.getBtnHosszu().addActionListener(e-> {
            gui.getTextArea().setText(muveletek.leghosszabbSzo());
        });

        gui.getBtnGeneral().addActionListener(e -> {
            int db = gui.getSpinnerValue();

            StringBuilder sb = new StringBuilder();

            String eredeti = tarolo.getSzoveg();
            sb.append(eredeti).append("\n");

            for (int i = 1; i < db ; i++) {
                for (String szo: eredeti.split(" ")){
                    sb.append(muveletek.kever(szo)).append(" ");
                }
                sb.append("\n");
            }
            gui.getTextArea().setText(sb.toString());

        });


    }


}
