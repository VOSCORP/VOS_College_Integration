package com.vos.college_integration;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.stereotype.Component;
import org.springframework.web.client.*;
import io.github.resilience4j.retry.RetryRegistry;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import java.util.Optional;

@Component
public class GovAdapter implements StudentDirectory {

    private final RestClient client;
    private final RetryRegistry retries;
    private final CircuitBreakerRegistry breakers;

    public GovAdapter(RestClient client, RetryRegistry retries, CircuitBreakerRegistry breakers) {
        this.client = client;
        this.retries = retries;
        this.breakers = breakers;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private record ExternalDto(String fullName, String group) {
    }

    public Optional<Student> findById(long id) {
        try {
            return breakers.circuitBreaker("gov").executeSupplier(
                    () -> retries.retry("gov").executeSupplier(() -> fetch(id)));
        } catch (RuntimeException e) {
            throw new ApiFailure(503, "STUDENT_SERVICE_UNAVAILABLE", "VOS Gov unavailable");
        }
    }

    private Optional<Student> fetch(long id) {
        try {
            var d = client.get().uri("/students/{id}", id).retrieve().body(ExternalDto.class);
            if (d == null || d.fullName() == null || d.group() == null) {
                throw new IllegalStateException("Invalid external DTO");
            }
            var n = d.fullName().split(" ", 2);
            return Optional.of(new Student(id, n[0], n.length > 1 ? n[1] : "", d.group()));
        } catch (HttpClientErrorException.NotFound e) {
            return Optional.empty();
        }
    }
}
