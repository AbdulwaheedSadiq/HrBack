package zhc.go.tz.hrpayroll.dto.bank_details;

import lombok.Data;
import zhc.go.tz.hrpayroll.model.Bank;
import zhc.go.tz.hrpayroll.model.Employee;
@Data
public class BankDetailsResponseDto {
    private Long id;
    private Employee employee;
    private Bank bank;
    private String accountNumber;
}
