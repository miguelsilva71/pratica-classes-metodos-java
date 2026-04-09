package br.com.fiap.main;

import br.com.fiap.bean.ArCondicionado;
import br.com.fiap.bean.Televisor;

public class Main {
    public static void main(String[] args) {
        // mock test - com a classe Televisor
        Televisor tv = new Televisor();
        tv.canal = 5;
        tv.volume = 7;
        tv.trocarCanal(13);
        tv.diminuirVolume();
        tv.diminuirVolume();
        tv.diminuirVolume();
        System.out.printf("Canal: %d\nVolume: %d\n", tv.canal, tv.volume);
        // mock test - com a classe ArCondicionado
        ArCondicionado ar = new ArCondicionado();
        ar.modo = "ventilar";
        ar.temperatura = 26;
        ar.trocarModo("resfriar");
        ar.diminuirTemperatura();
        ar.diminuirTemperatura();
        ar.diminuirTemperatura();
        String mensagem = String.format("Modo: %s\nTemperatura: %dºC", ar.modo, ar.temperatura);
        System.out.println(mensagem);
    }
}
