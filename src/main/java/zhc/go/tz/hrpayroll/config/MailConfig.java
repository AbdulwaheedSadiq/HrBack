/**
 * 
 */
package zhc.go.tz.hrpayroll.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

/**
 * @author Abdulrahman Hemed othman
 *
 */
@Configuration
public class MailConfig {
  @Value("${spring.mail.protocol}")
  private String protocol;

  @Value("${spring.mail.properties.mail.smtp.auth}")
  private String auth;

  @Value("${spring.mail.properties.mail.smtp.starttls.enable}")
  private String starttls;

  @Value("${spring.mail.debug}")
  private String debug;

  @Value("${spring.mail.host}")
  private String host;

  @Value("${spring.mail.port}")
  private int port;

  @Value("${spring.mail.username}")
  private String username;

  @Value("${spring.mail.password}")
  private String password;

  @Value("${spring.mail.from}")
  private String from;


  @Bean
  public JavaMailSender getJavaMailSender() {
    JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
    mailSender.setHost(host);
    mailSender.setPort(port);

    mailSender.setUsername(username);
    mailSender.setPassword(password);

    Properties props = mailSender.getJavaMailProperties();
    props.put("mail.transport.protocol", protocol);
    props.put("mail.smtp.auth", auth);
    props.put("mail.smtp.starttls.enable", starttls);
    props.put("mail.debug", debug);

    return mailSender;
  }

  public class Parameters {
    private String from;

    private JavaMailSender sender;

    public Parameters(String from, JavaMailSender sender) {
      this.from = from;
      this.sender = sender;
    }

    public String getFrom() {
      return from;
    }

    public JavaMailSender getSender() {
      return sender;
    }
  }

  @Bean
  public Parameters getParameters(JavaMailSender javaMailSender) {
    return new Parameters(from, javaMailSender);
  }

}
