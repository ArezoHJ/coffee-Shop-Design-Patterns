package singleton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

class AppConfigTest {
    @Test
    void getInstanceReturnsTheSameObject() {
        AppConfig first = AppConfig.getInstance();
        AppConfig second = AppConfig.getInstance();

        assertSame(first, second);
    }
}
