import java.net.*;
import java.io.*;

public class Client {

    
    public static void main(String[] args) {
        
        try {

            Socket server = new Socket("127.0.0.1",5000);

            System.out.println("Conectado ao servidor");
            // Takes input from terminal
            BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

            // Sends output to the socket
            var out = new DataOutputStream(server.getOutputStream());
            var serverInput = new DataInputStream(
                new BufferedInputStream(server.getInputStream()));
            // String to read message from input
            String request = "";

            // Keep reading until "Over" is input
            while (!request.equals("0")) {
                try {

                    System.out.println("Qual operação você deseja realizar?");
                    System.out.println("0 -- Fechar programa");
                    System.out.println("1 -- Inserir veículo");
                    System.out.println("2 -- Listar todos os veículos");
                    System.out.println("3 -- Atualizar um veículo");
                    System.out.println("4 -- Remover um veículo");
                    
                    
                    
                    request = in.readLine().trim();
                    switch (request) {
                        case "0":
                            out.writeUTF("KILL");
                        break;
                        case "1":
                            out.writeUTF("POST");  
                            String input = "";
                            
                            System.out.println("Escreva a placa do veículo: ");
                            input = in.readLine().trim();
                            out.writeUTF(input);
                            System.out.println("Escreva o modelo do veículo: ");
                            input = in.readLine().trim();
                            out.writeUTF(input);
                            System.out.println("Escreva a cor do veículo: ");
                            input = in.readLine().trim();
                            out.writeUTF(input);
                            System.out.println("Escreva o ano do veículo: ");
                            input = in.readLine().trim();
                            out.writeUTF(input);
                            System.out.println("Escreva a marca do veículo: ");
                            input = in.readLine().trim();
                            out.writeUTF(input);
                            System.out.println("Escreva a kilometragem do veículo: ");
                            input = in.readLine().trim();
                            out.writeUTF(input);
                            System.out.println("Escreva o preço do veículo (Formato: xx.xx): ");
                            input = in.readLine().trim();
                            out.writeUTF(input);
                            System.out.printf("\n\n\n\n");
                            System.out.println(serverInput.readUTF());
                        break;
                        case "2":
                            out.writeUTF("GET");   
                        break;
                        case "3":
                            out.writeUTF("PUT");   
                        break;
                        case "4":
                            out.writeUTF("DELETE");   
                        break;
                        default:
                            break;
                    }
                }
                catch (IOException i) {
                    System.out.println(i);
                }
            }

            // Close the connection
            try {
                in.close();
                out.close();
                server.close();
            }
            catch (IOException i) {
                System.out.println(i);
            }

                
            } catch (IOException e) {
                e.printStackTrace();
            }

        

    }
}
