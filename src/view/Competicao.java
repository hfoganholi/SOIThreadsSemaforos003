package view;

import java.util.concurrent.Semaphore;

import controller.TriatloController;

public class Competicao {
    public static void main(String[] args) {
        int permissoes = 5; // somente 5 permissões (armas disponíveis)
    	Semaphore semaforoArmas = new Semaphore(permissoes);

        for (int i = 1; i <= 25; i++) {
            Thread t = new TriatloController(i, semaforoArmas);
            t.start();
        }
    }
}
