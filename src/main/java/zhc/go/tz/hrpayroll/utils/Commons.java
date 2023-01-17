package zhc.go.tz.hrpayroll.utils;

import org.dom4j.rule.Mode;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceResponseDto;
import zhc.go.tz.hrpayroll.dto.banks.BankResponseDto;
import zhc.go.tz.hrpayroll.dto.employee.EmployeeResponseDto;
import zhc.go.tz.hrpayroll.model.Allowance;
import zhc.go.tz.hrpayroll.model.Bank;
import zhc.go.tz.hrpayroll.model.Employee;

import java.util.Map;

@Component
public class Commons {

    @Autowired
    private Mapper mapper;


    public BankResponseDto GenerateBankResponse(Bank b){
        ModelMapper modelMapper = mapper.getModelMapper();
        return  modelMapper.map(b,BankResponseDto.class);

    }

    public AllowanceResponseDto GenerateAllowanceResponse(Allowance a){
        ModelMapper modelMapper = mapper.getModelMapper();
        return modelMapper.map(a,AllowanceResponseDto.class);

    }


    public EmployeeResponseDto GenerateEmployeeResponse(Employee e){
        ModelMapper modelMapper = mapper.getModelMapper();
        return modelMapper.map(e,EmployeeResponseDto.class);
    }
}
