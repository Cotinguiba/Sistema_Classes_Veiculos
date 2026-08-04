public class Carro {

    //atributos

    public String marca;
    public String modelo;
    public String cor;
    public String ano;
    public String versao;

    //Construtores

    public Carro(String marca, String modelo, String cor, String ano, String versao) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
        this.versao = versao;
    }

    public Carro(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
    }

    //metodos

    public String ligar() {
        return "Carro ligado";
    }

    public String desligar() {
        return "Carro desligado";
    }

    public String acelerar() {
        return "Acelerando";
    }

    public String freiar() {
        return "Freiando";
    }

    //Conversão
    @Override
    public String toString() {
        return "Carro{" +
                "marca='" + marca + '\'' +
                ",\n modelo='" + modelo + '\'' +
                ",\n cor='" + cor + '\'' +
                ",\n ano='" + ano + '\'' +
                ",\n versao='" + versao + '\'' +
                '}';
    }
}
