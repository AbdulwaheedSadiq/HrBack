package zhc.go.tz.hrpayroll.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@Configuration
@EnableSwagger2
@Profile("!prod")
public class SwaggerConfig {
	@Bean
	public Docket api() {
		ApiInfoBuilder builder = new ApiInfoBuilder().title("ZHC HR Payroll System API Documentation")
				.description("Documentation automatically generated").version("1.0.0")
				.contact(new Contact("Abdulrahman H Othman", "smz.go.tz", "abdulrahman.othman@smz.go.tz"));
		return new Docket(DocumentationType.SWAGGER_2).select()
				.apis(RequestHandlerSelectors.basePackage("zhc.go.tz.hrpayroll.web"))
				.paths(PathSelectors.any()).build()
				.apiInfo(builder.build());
	}

}
