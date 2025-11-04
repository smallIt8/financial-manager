package org.example.annotation;

import org.example.FinancialManagerApplication;
import org.junit.jupiter.api.Tag;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target({TYPE})
@Retention(RUNTIME)
@Transactional
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
@ActiveProfiles("integration")
@SpringBootTest(classes = {
		FinancialManagerApplication.class,
		org.example.config.TestSecurityConfig.class,
		org.example.config.TestSecurityPersonContextConfig.class
})
@Tag("IT")
public @interface IT {
}
