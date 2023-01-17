package zhc.go.tz.hrpayroll.utils;

import org.springframework.context.annotation.Configuration;
import zhc.go.tz.hrpayroll.model.ApplicationUser;

@Configuration
public class SmsBuilder {

    public String ConvertToCurrency(String amount){
        Double a = Double.parseDouble(amount);
        return String.format("%,.0f", a);

    }
    
    public String NewUserRegistrationSMS(ApplicationUser user) {
        String sms = "Ndugu " + user.getFullname()
                + ", Umesajiliwa katika mfumo wa Shirika La Nyumba. Tafadhali tumia barua pepe na nenosiri hili "
                + user.getOtp() + " kuingia katika mfumo.";
        return sms;
    }

    public String ForgotPasswordSMS(ApplicationUser user) {
        String sms = "Ndugu " + user.getFullname()
                + ", Maombi ya kubadilisha nenosiri yamekamilika. Tafadhali tumia nenosiri hili " + user.getOtp()
                + " kuingia katika mfumo.";
        return sms;
    }

    public String BondContractSMS(String fullname, String billType, String amount, String currency,
            String controlNumber) {
                String billAmount = ConvertToCurrency(amount);
        String sms = "Ndugu " + fullname + " bili yako ya ada ya " + billType
                + " imeshatengenezwa. Unatakiwa kulipia " + billAmount + " " + currency + " kupitia ankara namba "
                + controlNumber + " katika tawi lolote la Benki ya PBZ";
        return sms;
    }

    public String monthlyBillSMS(String fullname, String property,String month, String amount, String currency, String controlNumber) {
        String billAmount = ConvertToCurrency(amount);
        String sms = "Ndugu " + fullname + " bili yako ya nyumba namba " + property+ " ya mwezi wa  " + month + " imeshatengenezwa. Unatakiwa kulipia "
                + billAmount + " " + currency + " kupitia ankara namba " + controlNumber
                + " katika tawi lolote la Benki ya PBZ";
        return sms;
    }


    public String monthlyBillSMSByBalance(String fullname,String property, String month, String amount, String currency, String controlNumber, String receiptNo) {
        String billAmount = ConvertToCurrency(amount);
        String sms = "Ndugu " + fullname + " bili yako ya nyumba namba " + property+ "  ya mwezi wa  " + month + " imeshalipwa kupitia akiba iliopo ZHC. Ankara namba " + controlNumber
                + ", Kiasi kilicholipwa ni " + billAmount+ " "+ currency + ". Risiti Namba ni "+receiptNo+ ".";
        return sms;
    }




    public String BalanceOutstandingSMS(String fullname, String billType, String amount, String currency, String controlNumber) {
        String billAmount = ConvertToCurrency(amount);
        String sms = "Ndugu " + fullname + " bili yako ya  " + billType + " imeshatengenezwa. Unatakiwa kulipia "
                + billAmount + " " + currency + " kupitia ankara namba " + controlNumber
                + " katika tawi lolote la Benki ya PBZ";
        return sms;
    }

    public String OtherBillSMS(String fullname, String amount, String currency, String controlNumber) {
        String billAmount = ConvertToCurrency(amount);
        String sms = "Ndugu " + fullname + ", tozo yako imeshatengenezwa. Unatakiwa kulipia " + billAmount + " " + currency
                + " kupitia ankara namba " + controlNumber + " katika tawi lolote la Benki ya PBZ";
        return sms;
    }

    public String PrivateBillSMS(String fullname, String amount, String currency, String controlNumber) {
        String billAmount = ConvertToCurrency(amount);
        String sms = "Ndugu " + fullname + ", bili yako imeshatengenezwa. Unatakiwa kulipia " + billAmount + " " + currency
                + " kupitia ankara namba " + controlNumber + " katika tawi lolote la Benki ya PBZ";
        return sms;
    }

    public String PaymentSMS(String fullname, String amount, String currency, String controlNumber,String receiptNo){
        String billAmount = ConvertToCurrency(amount);
        String sms = "Ndugu " + fullname + ", malipo ya " + billAmount + " " + currency
                + " yamepokelewa kupitia ankara namba " + controlNumber + ". Risiti Namba "+receiptNo+". Asante.";
        return sms;
    }


    public String ExpirySMS(String fullname, String amount, String currency, String controlNumber) {
        String billAmount = ConvertToCurrency(amount);
        String sms = "Ndugu " + fullname + " tozo yako ya  kuchelewesha kufunga mkataba mpya imeshatengenezwa. Unatakiwa kulipia "
                + billAmount + " " + currency + " kupitia ankara namba " + controlNumber
                + " katika tawi lolote la Benki ya PBZ";
        return sms;
    }

    public String ContractExpirySMS(String fullname, String expiryDate){
            String sms = "Ndugu "+fullname+" ,mkataba wako umeisha tarehe "+expiryDate+ ". Tafadhali fika katika ofisi za ZHC kwa ajili ya kufunga mkataba mpya.";
            return sms;
    }
}
