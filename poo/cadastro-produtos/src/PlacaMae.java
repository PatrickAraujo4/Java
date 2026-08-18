public class PlacaMae extends Produto { 

    private String socket; 

    private int memoriaMaxima; 

  

    public PlacaMae() { 

        super(); 

        this.socket = ""; 

        this.memoriaMaxima = 0; 

    } 

  

    public PlacaMae(String nome, double preco, int estoque, String socket, int memoriaMaxima) { 

        super(nome, preco, estoque); 

        this.socket = socket; 

        this.memoriaMaxima = memoriaMaxima; 

    } 

  

    public String getSocket() { 

        return socket; 

    } 

  

    public void setSocket(String socket) { 

        this.socket = socket; 

    } 

  

    public int getMemoriaMaxima() { 

        return memoriaMaxima; 

    } 

  

    public void setMemoriaMaxima(int memoriaMaxima) { 

        this.memoriaMaxima = memoriaMaxima; 

    } 

  

    @Override 

    public void exibirInfo() { 

        super.exibirInfo(); 

        System.out.println("Socket: " + socket); 

        System.out.println("Memória Máxima: " + memoriaMaxima + " GB"); 

    } 

} 
