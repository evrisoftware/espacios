package com.evrisoftware.espacios;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class SecurityTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void whenAccessProtected_thenUnauthorized() {
        ResponseEntity<String> response = restTemplate.getForEntity("/api/mesa", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
    }

    @Test
    public void whenAccessAuth_thenPermitted() {
        // Auth endpoints should be accessible
        ResponseEntity<String> response = restTemplate.getForEntity("/api/auth/login", String.class);
        // It should be 405 (Method Not Allowed) or 400 (Bad Request) but NOT 401/403
        assertThat(response.getStatusCode()).isNotEqualTo(HttpStatus.UNAUTHORIZED);
        assertThat(response.getStatusCode()).isNotEqualTo(HttpStatus.FORBIDDEN);
    }
}
