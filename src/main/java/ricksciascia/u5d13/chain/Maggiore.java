package ricksciascia.u5d13.chain;

public class Maggiore extends Militare {
    public Maggiore() {
        this.setSalario(3000);
    }

    @Override
    public void checkSalario(int salarioDaControllare) {
        if (salarioDaControllare <= getSalario()) {
            System.out.println("Sono un Maggiore e percepisco " + getSalario() + " quindi percepisco almeno: " + salarioDaControllare);
        }
        if(getSuperiore() != null) {
            getSuperiore().checkSalario(salarioDaControllare);
        } else {
            System.out.println("Finiti i controlli, non ho superiori!");
        }
    }
}
