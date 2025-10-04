import java.net.*;
import java.io.*;
import controller.VeiculoController;
import entity.VeiculoCreateDto;

public class Server {

    
    
    public static void main(String[] args){

        var veiculoController = new VeiculoController();

        try{


            //cria um socket na porta 5000
            ServerSocket server = new ServerSocket(5000);
            System.out.println("Starting server...");


            System.out.println("Waiting for a client ...");
            // espera até um cliente se conectar
            Socket client = server.accept();
            System.out.println("Client connected");


            //input do cliente
            var clientInput = new DataInputStream(
                new BufferedInputStream(client.getInputStream()));
            
            var serverOutput = new DataOutputStream(client.getOutputStream());

            String request = "";
            

            // loopa até o cliente mandar um "Over"
            while (!request.equals("KILL"))
            {
                try
                {
                    
                    request = clientInput.readUTF();
                    
                    System.out.println("Client's request: "+ request);

                    switch (request) {
                        case "POST":
                            
                            var newVeiculo = new VeiculoCreateDto();
                           
                            synchronized(newVeiculo){
                            
                                newVeiculo.setPlaca(clientInput.readUTF());         
                                newVeiculo.setModelo(clientInput.readUTF());
                                newVeiculo.setCor(clientInput.readUTF());     
                                newVeiculo.setAno(Integer.parseInt(clientInput.readUTF())); 
                                newVeiculo.setMarca(clientInput.readUTF());
                                newVeiculo.setKilometragem(Integer.parseInt(clientInput.readUTF()));
                                newVeiculo.setPreco((Float.parseFloat(clientInput.readUTF())));

                                veiculoController.createVeiculo(newVeiculo);
                                serverOutput.writeUTF("Client saved successfully");
                            }

                        break;
                        case "GET":
                            veiculoController.getVeiculos();
                        break;
                        case "PUT":
                            //
                        break;
                        case "DELETE":
                            //
                        break;
                        default:
                            break;
                    }

                }
                catch(IOException i)
                {
                    System.out.println(i);
                }
            }
            System.out.println("Closing connection");

                // Close connection
                server.close();
                clientInput.close();
            }
            catch(IOException i)
            {
                System.out.println(i);
            }
        
        
    }

}