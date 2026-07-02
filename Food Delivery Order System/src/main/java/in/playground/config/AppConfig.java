package in.playground.config;

import in.playground.model.Order;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("in.playground")

public class AppConfig {
        public Order makeOrder(){
            return new Order(01,"Lalit","Pizza",2,120,"beta 1","cash");
        }
}
