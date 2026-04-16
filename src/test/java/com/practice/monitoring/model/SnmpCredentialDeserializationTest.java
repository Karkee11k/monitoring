package com.practice.monitoring.model;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
public class SnmpCredentialDeserializationTest {
    
    @Autowired
    JacksonTester<SnmpCredential> json;
    
    @Test
    void shouldSerialize() throws IOException {
        var credential = new SnmpCredential(1L, "public", 161);
        var result = json.write(credential);
        
        assertThat(result).extractingJsonPathNumberValue("$.id").isEqualTo(1);
        assertThat(result).extractingJsonPathStringValue("$.community").isEqualTo("public");
        assertThat(result).extractingJsonPathNumberValue("$.port").isEqualTo(161);
    }
    
    @Test
    void shouldDeserialize() throws IOException {
        var content = """
                {
                    "id": 1,
                    "community": "public",
                    "port": 161
                }
                """;
        
        var credential = json.parseObject(content);
        
        assertThat(credential.id()).isEqualTo(1L);
        assertThat(credential.community()).isEqualTo("public");
        assertThat(credential.port()).isEqualTo(161);
    }
}
