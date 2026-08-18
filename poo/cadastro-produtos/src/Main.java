import java.util.Scanner; 

  

public class Main { 

    public static void main(String[] args) { 

        Scanner sc = new Scanner(System.in); 

        System.out.println("Cadastro de Placa-Mãe: "); 

        System.out.print("Nome: "); 

        String nomePM = sc.nextLine(); 

  

        System.out.print("Preço: "); 

        double precoPM = sc.nextDouble(); 

  

        System.out.print("Estoque: "); 

        int estoquePM = sc.nextInt(); 

        sc.nextLine();  

  

        System.out.print("Socket: "); 

        String socket = sc.nextLine(); 

  

        System.out.print("Memória Máxima (GB): "); 

        int memoriaMaxima = sc.nextInt(); 

  

        PlacaMae placaMae = new PlacaMae(nomePM, precoPM, estoquePM, socket, memoriaMaxima); 

  

        sc.nextLine();  

  

        // Entrada para Placa de Vídeo 

        System.out.println("\nCadastro de Placa de Vídeo: "); 

        System.out.print("Nome: "); 

        String nomePV = sc.nextLine(); 

  

        System.out.print("Preço: "); 

        double precoPV = sc.nextDouble(); 

  

        System.out.print("Estoque: "); 

        int estoquePV = sc.nextInt(); 

  

        System.out.print("Memória de Vídeo (GB): "); 

        int memoriaVideo = sc.nextInt(); 

        sc.nextLine(); // limpar buffer 

  

        System.out.print("Chipset: "); 

        String chipset = sc.nextLine(); 

  

        PlacaDeVideo placaVideo = new PlacaDeVideo(nomePV, precoPV, estoquePV, memoriaVideo, chipset); 

         System.out.println("\nInformações Cadastradas: "); 

        System.out.println("\nPlaca-Mãe:"); 

        placaMae.exibirInfo(); 

  

        System.out.println("\nPlaca de Vídeo:"); 

        placaVideo.exibirInfo(); 

  

        sc.close(); 

    } 

} 
