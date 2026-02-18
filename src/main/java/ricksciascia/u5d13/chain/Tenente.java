package ricksciascia.u5d13.chain;

public class Tenente extends Militare{
    public Tenente() {
        this.setSalario(1000);
    }

    @Override
    public void checkSalario(int salarioDaControllare) {
        if (salarioDaControllare <= getSalario()) {
            System.out.println("Sono un Tenente Percepisco " + getSalario() + " quindi percepisco almeno: " + salarioDaControllare);
        }
        if(getSuperiore() != null) {
            getSuperiore().checkSalario(salarioDaControllare);
        } else {
            System.out.println("Finiti i controlli, non ho superiori!");
        }
    }
}
