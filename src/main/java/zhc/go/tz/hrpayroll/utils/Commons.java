package zhc.go.tz.hrpayroll.utils;

import org.dom4j.rule.Mode;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceResponseDto;
import zhc.go.tz.hrpayroll.dto.banks.BankResponseDto;
import zhc.go.tz.hrpayroll.model.Allowance;
import zhc.go.tz.hrpayroll.model.Bank;

import java.util.Map;

@Component
public class Commons {

    @Autowired
    private Mapper mapper;

    private static ModelMapper modelMapper;

    public Commons(){

        ModelMapper mmapper = mapper.getModelMapper();
        modelMapper = mmapper;
    }


    public BankResponseDto GenerateBankResponse(Bank b){
        return  modelMapper.map(b,BankResponseDto.class);

    }

    public AllowanceResponseDto GenerateAllowanceResponse(Allowance a){
        return modelMapper.map(a,AllowanceResponseDto.class);

    }
}
