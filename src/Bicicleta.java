public class Bicicleta {

    //Atributos

    public String marca;
    public String modelo;
    public String cor;
    public String qntMarcha;
    public String peso;

    //Construtores

    public Bicicleta(String marca,String modelo,String cor,String qntMarcha,String peso) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.qntMarcha = qntMarcha;
        this.peso = peso;
    }

    public Bicicleta(String modelo, String qntMarcha) {
        this.modelo = modelo;
        this.qntMarcha = qntMarcha;
    }

    //Metodos

    public String pedalar() {
        return "Andando";
    }

    public String freiar() {
        return "Freiando";
    }

    public String trocarMarchaCima() {
        return "+1 marcha";
    }

    public String trocarMarchaBaixo() {
        return "-1 marcha";
    }

    @Override
    public String toString() {
        return "Bicicleta{" +
                "marca='" + marca + '\'' +
                ",\n modelo='" + modelo + '\'' +
                ",\n cor='" + cor + '\'' +
                ",\n qntMarcha='" + qntMarcha + '\'' +
                ",\n peso='" + peso + '\'' +
                '}';
    }
}

