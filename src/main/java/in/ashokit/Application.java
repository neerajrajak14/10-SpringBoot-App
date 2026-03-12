package in.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.ashokit.entity.Account;
import in.ashokit.entity.AccountPK;
import in.ashokit.repository.AccountRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
	     AccountRepository accountRepo = context.getBean(AccountRepository.class);
	
	     AccountPK pk = new AccountPK();
	     pk.setAccId(2);
	     pk.setAccType("Savings");
	     pk.setAccNum(545554l);
	     
	 Account acc = new Account();
	 acc.setHolderName("Alice");
	 acc.setBranch("Satna");
	 acc.setAccountPk(pk);
	     
	 accountRepo.save(acc);
	     
	     
	     
	
	}

}
