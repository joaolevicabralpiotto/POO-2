// João Levi Cabral Piotto - a2706997

package model;

public class Hq extends Produtos{
      private String ilustrador;
      private int volume;

    public Hq() {
        this.ilustrador = "";
        this.volume = 0;
    }

    //sobrescrita
    public String obterDetalhes() {
        String detalhesComuns = super.obterDetalhes();
        return detalhesComuns +
                "\nILUSTRADOR: " + this.ilustrador +
                "\nVOLUME: " + this.volume;
    }

    public String getIlustrador() {
        return ilustrador;
    }

    public void setIlustrador(String ilustrador) {
        this.ilustrador = ilustrador;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

}
