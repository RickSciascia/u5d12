package ricksciascia.u5d13.adapters;

import lombok.AllArgsConstructor;
import ricksciascia.u5d13.entities.DataSource;
import ricksciascia.u5d13.entities.Info;

import java.time.LocalDate;
import java.time.Period;

@AllArgsConstructor
public class InfoAdapter implements DataSource {
    private Info info;

    @Override
    public String getNomeCompleto() {
        return info.getNome() + " " + info.getCognome();
    }

    @Override
    public int getEta() {
         LocalDate dataDiNascita = info.getDataDiNascita();
         LocalDate oggi = LocalDate.now();
         return Period.between(dataDiNascita, oggi).getYears();
    }
}
