package zhc.go.tz.hrpayroll.utils;

import org.dom4j.rule.Mode;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceResponseDto;
import zhc.go.tz.hrpayroll.dto.bank_details.BankDetailsResponseDto;
import zhc.go.tz.hrpayroll.dto.banks.BankResponseDto;
import zhc.go.tz.hrpayroll.dto.deduction.DeductionResponseDto;
import zhc.go.tz.hrpayroll.dto.education_details.EducationDetailsRequestDto;
import zhc.go.tz.hrpayroll.dto.education_details.EducationDetailsResponseDto;
import zhc.go.tz.hrpayroll.dto.employee.EmployeeResponseDto;
import zhc.go.tz.hrpayroll.dto.employee_allowance.EmployeeAllowanceResponceDto;
import zhc.go.tz.hrpayroll.dto.employee_deduction.EmployeeDeductionResponseDto;
import zhc.go.tz.hrpayroll.dto.employment_details.EmploymentDetailsResponseDto;
import zhc.go.tz.hrpayroll.dto.position.PositionResponseDto;
import zhc.go.tz.hrpayroll.dto.salary_details.SalaryDetailsResponseDto;
import zhc.go.tz.hrpayroll.dto.salary_scale.SalaryScaleResponseDto;
import zhc.go.tz.hrpayroll.model.*;

import java.util.Map;

@Component
public class Commons {

    @Autowired
    private Mapper mapper;


    public BankResponseDto GenerateBankResponse(Bank b){
        ModelMapper modelMapper = mapper.getModelMapper();
        return  modelMapper.map(b,BankResponseDto.class);

    }

    public BankDetailsResponseDto GenerateBankDetailsResponse(BankDetails b){
        ModelMapper modelMapper = mapper.getModelMapper();
        return  modelMapper.map(b,BankDetailsResponseDto.class);

    }

    public AllowanceResponseDto GenerateAllowanceResponse(Allowance a){
        ModelMapper modelMapper = mapper.getModelMapper();
        return modelMapper.map(a,AllowanceResponseDto.class);

    }


    public EmployeeResponseDto GenerateEmployeeResponse(Employee e){
        ModelMapper modelMapper = mapper.getModelMapper();
        return modelMapper.map(e,EmployeeResponseDto.class);
    }

    public PositionResponseDto GeneratePositionResponse(Position p){
        ModelMapper modelMapper = mapper.getModelMapper();
        return modelMapper.map(p,PositionResponseDto.class);
    }

    public DeductionResponseDto GenerateDeductionResponse(Deduction d){
        ModelMapper modelMapper = mapper.getModelMapper();
        return modelMapper.map(d,DeductionResponseDto.class);
    }

    public EducationDetailsResponseDto GenerateEducationDetailsResponse(EducationDetails e){
        ModelMapper modelMapper = mapper.getModelMapper();
        return modelMapper.map(e,EducationDetailsResponseDto.class);
    }

    public SalaryScaleResponseDto GenerateSalaryScaleResponse(SalaryScale s){
        ModelMapper modelMapper = mapper.getModelMapper();
        return modelMapper.map(s,SalaryScaleResponseDto.class);
    }

    public EmployeeAllowanceResponceDto GenerateEmployeeAllowanceResponse(EmployeeAllowance e){
        ModelMapper modelMapper = mapper.getModelMapper();
        return modelMapper.map(e,EmployeeAllowanceResponceDto.class);
    }

    public EmployeeDeductionResponseDto GenerateEmployeeDeductionResponse(EmployeeDeduction e){
        ModelMapper modelMapper = mapper.getModelMapper();
        return modelMapper.map(e,EmployeeDeductionResponseDto.class);
    }

    public SalaryDetailsResponseDto GenerateSalaryDetailsResponse(SalaryDetails s){
        ModelMapper modelMapper = mapper.getModelMapper();
        return modelMapper.map(s,SalaryDetailsResponseDto.class);
    }

    public EmploymentDetailsResponseDto GenerateEmployeeDetailsResponse(EmploymentDetails e){
        ModelMapper modelMapper = mapper.getModelMapper();
        return modelMapper.map(e,EmploymentDetailsResponseDto.class);
    }
}
