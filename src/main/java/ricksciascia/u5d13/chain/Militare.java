package ricksciascia.u5d13.chain;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public abstract class Militare {
    private Militare superiore;
    private int salario;

    public abstract void checkSalario(int salarioDaControllare);
}
