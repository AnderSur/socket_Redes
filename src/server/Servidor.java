package server;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;

public class Servidor {
	
	private static final int PORTA = 9999;
	private static final int BUFFER = 4096;
	
	public static void main(String[] args) throws Exception{
		String pasta = System.getProperty("user.dir") + "/pictures";
		Files.createDirectories(Paths.get(pasta));
		
		try (ServerSocket serverSocket = new ServerSocket(PORTA)) {
			System.out.println("Servidor aguardando conexao, porta => "+ PORTA);
			
			try (Socket conn = serverSocket.accept()) {
				System.out.println("Servidor conectado por " + conn.getInetAddress());
				
				//Leitura dos bytes recebidos
				InputStream in = conn.getInputStream();
				ByteArrayOutputStream buffer = new ByteArrayOutputStream();
				byte[] chuck = new byte[BUFFER];
				int bytesLidos;
				
				while ((bytesLidos = in.read(chuck)) != -1) {
					buffer.write(chuck, 0, bytesLidos);
				}
				
				byte[] dados = buffer.toByteArray();
				
				MessageDigest md = MessageDigest.getInstance("MD5");
				byte[] hashBytes = md.digest(dados);
				
				StringBuilder hashStr = new StringBuilder();
				for (byte b : hashBytes) {
                    hashStr.append(String.format("%02x", b));
                }

                String caminhoArquivo = pasta + "/" + hashStr + ".jpg";
                Files.write(Paths.get(caminhoArquivo), dados);

                System.out.println("[servidor] imagem salva em: " + caminhoArquivo);
                System.out.println("[servidor] bytes recebidos: " + dados.length);
			}
		}
	}
	
}
