package controller;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class TriatloController extends Thread {

	private int idAtleta;
	private Semaphore semaforoArmas;
	private static int colocacao = 0;
	private static int pontosBase = 250;
	private static Object lock = new Object();
	private int pontosFinal = 0;

	public TriatloController(int idAtleta, Semaphore semaforoArmas) {
		this.idAtleta = idAtleta;
		this.semaforoArmas = semaforoArmas;
	}

	@Override
	public void run() {
		corrida();
		int pontosTiro = tiro();
		ciclismo();

		int posicao;
		synchronized (lock) {
			colocacao++;
			posicao = colocacao;
			pontosFinal = pontosBase - (posicao - 1) * 10;
			if (pontosFinal < 10)
				pontosFinal = 10;
			pontosFinal += pontosTiro;
		}

		System.out.println(
				"Atleta #" + idAtleta + " terminou! Colocação: " + posicao + " | Pontuação final: " + pontosFinal);
	}

	// Corrida - 3 km
	private void corrida() {
		// int distancia = 0;

		System.out.println("Atleta #" + idAtleta + " iniciou a corrida!");
		int distanciaCorrida = 0;
		boolean avisouMetade = false;
		while (distanciaCorrida < 3000) {
			int passo = (int) (Math.random() * 6 + 20); // 20 a 25 metros
			distanciaCorrida += passo;

			if (distanciaCorrida >= 1500 && !avisouMetade) {
				System.out.println("Atleta #" + idAtleta + " chegou na metade da corrida!");
				avisouMetade = true;
			}

			try {
				Thread.sleep(30);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		System.out.println("Atleta #" + idAtleta + " terminou a corrida!");

	}

	private int tiro() {
		int pontos = 0;
		try {
			semaforoArmas.acquire();
			System.out.println("Atleta #" + idAtleta + " começou a atirar...");
			Random r = new Random();
			for (int i = 1; i <= 3; i++) {
				int tempo = (int) (Math.random() * 2501 + 500); // 500 a 3000ms
				sleep(tempo);
				int acerto = r.nextInt(11); // 0 a 10
				pontos += acerto;
				System.out.println("Atleta #" + idAtleta + " tiro " + i + ": " + acerto + " pontos.");
			}
			System.out.println("Atleta #" + idAtleta + " terminou os tiros!");
		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			semaforoArmas.release();
		}
		return pontos;
	}

	// Ciclismo - 5 km
	private void ciclismo() {
		System.out.println("Atleta #" + idAtleta + " iniciou o ciclismo!");
		int distanciaBike = 0;
		boolean avisouMetadeBike = false;

		while (distanciaBike < 5000) {
			int pedalada = (int) (Math.random() * 11 + 30); // 30 a 40 metros
			distanciaBike += pedalada;

			if (distanciaBike >= 2500 && !avisouMetadeBike) {
				System.out.println("Atleta #" + idAtleta + " chegou na metade do ciclismo!");
				avisouMetadeBike = true;
			}

			try {
				Thread.sleep(40);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		System.out.println("Atleta #" + idAtleta + " terminou o ciclismo!");
	}
}
