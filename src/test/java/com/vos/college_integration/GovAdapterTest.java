package com.vos.college_integration;

import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.http.MediaType;
import io.github.resilience4j.retry.RetryRegistry;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.*;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;
import static org.assertj.core.api.Assertions.*;

class GovAdapterTest {

    @Test
    void ignoresNewFields() {
        var b = RestClient.builder().baseUrl("http://gov.test");
        var server = MockRestServiceServer.bindTo(b).build();
        server.expect(requestTo("http://gov.test/students/1"))
                .andRespond(withSuccess(
                        "{\"fullName\":\"Асан Алиев\",\"group\":\"RPO\",\"newField\":true}",
                        MediaType.APPLICATION_JSON));
        var a = new GovAdapter(b.build(), RetryRegistry.ofDefaults(), CircuitBreakerRegistry.ofDefaults());
        assertThat(a.findById(1).orElseThrow().firstName()).isEqualTo("Асан");
        server.verify();
    }
}
