public class Caminhao {

    //Atributos
    public String marca;
    public String ano;
    public String cor;
    public String modelo;
    public String pesoCarga;

    // Construtores

    public Caminhao(String marca, String ano, String cor, String modelo, String pesoCarga) {
        this.marca = marca;
        this.ano = ano;
        this.cor = cor;
        this.modelo = modelo;
        this.pesoCarga = pesoCarga;
    }

    public Caminhao(String marca, String pesoCarga){
        this.marca = marca;
        this.pesoCarga = pesoCarga;
    }

    //Metodos

    public String ligar (){
        return "Caminhão ligado";
    }

    public String desligar (){
        return "Caminhão desligado";
    }

    public String subirCacamba (){
        return "Caçamba alta";
    }

    public String descerCacamba (){
        return "Caçamba baixa";
    }
    //Conversão

    @Override
    public String toString() {
        return "Caminhao{" +
                "marca='" + marca + '\'' +
                ",\n ano='" + ano + '\'' +
                ",\n cor='" + cor + '\'' +
                ",\n modelo='" + modelo + '\'' +
                ",\n pesoCarga='" + pesoCarga + '\'' +
                '}';
    }
}