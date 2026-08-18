public class PlacaDeVideo extends Produto { 

    private int memoriaVideo; 

    private String chipset; 

  

    public PlacaDeVideo() { 

        super(); 

        this.memoriaVideo = 0; 

        this.chipset = ""; 

    } 

  

    public PlacaDeVideo(String nome, double preco, int estoque, int memoriaVideo, String chipset) { 

        super(nome, preco, estoque); 

        this.memoriaVideo = memoriaVideo; 

        this.chipset = chipset; 

    } 

  

    public int getMemoriaVideo() { 

        return memoriaVideo; 

    } 

  

    public void setMemoriaVideo(int memoriaVideo) { 

        this.memoriaVideo = memoriaVideo; 

    } 

  

    public String getChipset() { 

        return chipset; 

    } 

  

    public void setChipset(String chipset) { 

        this.chipset = chipset; 

    } 

  

    @Override 

    public void exibirInfo() { 

        super.exibirInfo(); 

        System.out.println("Memória de Vídeo: " + memoriaVideo + " GB"); 

        System.out.println("Chipset: " + chipset); 

    } 

} 
