package com.md.baseplatform;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(classes = BasePlatformApplication.class)
@ActiveProfiles("sqlite")
class BasePlatformApplicationTests {

    @Test
    void contextLoads() {
    }
}
