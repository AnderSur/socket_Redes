package client;

import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Cliente {
	
	private static final String HOST = "127.0.0.1";
	private static final int PORTA = 9999;
	private static final String IMAGEM = System.getProperty("user.dir") + "/src/client/redes.png";
	
	public static void main(String[] args) throws Exception{
		
		byte[] dados = Files.readAllBytes(Paths.get(IMAGEM));
		
        System.out.println("[cliente] imagem carregada: " + dados.length + " bytes");
        
		try (Socket socket = new Socket(HOST, PORTA)) {
			System.out.println("CLIENTE conectado ao servidor");
			
			OutputStream out = socket.getOutputStream();
			out.write(dados);
			out.flush();
			
			System.out.println("Cliente imagem envianda");
		}
		
		System.out.println("conexao encerrada");
	}
}
