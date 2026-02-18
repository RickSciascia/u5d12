package ricksciascia.u5d13;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ricksciascia.u5d13.adapters.InfoAdapter;
import ricksciascia.u5d13.entities.DataSource;
import ricksciascia.u5d13.entities.Info;
import ricksciascia.u5d13.entities.UserData;

import java.time.LocalDate;

@SpringBootApplication
public class U5d13Application {

	public static void main(String[] args) {
		SpringApplication.run(U5d13Application.class, args);
        Info utente1 = new Info("Aldo","Baglio", LocalDate.of(1958,9,28));
	    DataSource infoAdattate = new InfoAdapter(utente1);
        UserData utenteAdattato = new UserData();
        System.out.println(utenteAdattato);
        utenteAdattato.getData(infoAdattate);
        System.out.println(utenteAdattato);

    }

}
