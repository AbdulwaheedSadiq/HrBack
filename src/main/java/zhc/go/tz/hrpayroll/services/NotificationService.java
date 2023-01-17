package zhc.go.tz.hrpayroll.services;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.dto.notifications.EmailDto;
import zhc.go.tz.hrpayroll.dto.notifications.SmsDto;


@Service
public class NotificationService {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void SendSMSToQueue(String sms, String mobile) {

        SmsDto smstoQueue = new SmsDto();
        smstoQueue.setMobile(mobile);
        smstoQueue.setSms(sms);
        rabbitTemplate.convertAndSend("zhc_notifications_exchange", "zhc_sms_key", smstoQueue);
    }

    public void SendEmailToQueue(String msg, String subject, String email) {
        EmailDto emailToQueue = new EmailDto();
        emailToQueue.setBody(msg);
        emailToQueue.setEmail(email);
        emailToQueue.setSubject(subject);
        rabbitTemplate.convertAndSend("zhc_notifications_exchange", "zhc_email_key", emailToQueue);
    }



}
