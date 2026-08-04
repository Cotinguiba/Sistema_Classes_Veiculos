public class Moto {

    //atributos

    public String marca;
    public String modelo;
    public String cor;
    public String ano;
    public String cilindrada;

    //Construtores

    public Moto(String marca, String modelo, String cor, String ano, String cilindrada) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
        this.cilindrada = cilindrada;
    }

    public Moto(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
    }

    //metodos

    public String ligar() {
        return "Moto ligado";
    }

    public String desligar() {
        return "Moto desligado";
    }

    public String acelerar() {
        return "Acelerando";
    }

    public String freiar() {
        return "Freiando";
    }


    //conversão
    @Override
    public String toString() {
        return "Moto{" +
                "marca='" + marca + '\'' +
                ",\n modelo='" + modelo + '\'' +
                ",\n cor='" + cor + '\'' +
                ",\n ano='" + ano + '\'' +
                ",\n versao='" + cilindrada + '\'' +
                '}';
    }
}
