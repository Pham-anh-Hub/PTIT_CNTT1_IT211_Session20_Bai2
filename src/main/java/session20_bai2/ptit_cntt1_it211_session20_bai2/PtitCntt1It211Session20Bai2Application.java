package session20_bai2.ptit_cntt1_it211_session20_bai2;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication

public class PtitCntt1It211Session20Bai2Application {


    public static void main(String[] args) {
        SpringApplication.run(PtitCntt1It211Session20Bai2Application.class, args);
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        System.out.println(passwordEncoder.encode("123456"));
    }


}
