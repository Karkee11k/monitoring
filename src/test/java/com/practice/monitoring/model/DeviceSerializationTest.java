package com.practice.monitoring.model;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;

import static org.assertj.core.api.Assertions.assertThat;
import java.io.IOException;

@JsonTest
public class DeviceSerializationTest {
    
    @Autowired
    JacksonTester<Device> json;
    
    @Test
    void shouldSerialize() throws IOException {
        var device = new Device(1L, "192.168.3.41", 22L);
        var result = json.write(device);

        assertThat(result).extractingJsonPathNumberValue("$.id").isEqualTo(1);
        assertThat(result).extractingJsonPathStringValue("$.ipAddress").isEqualTo("192.168.3.41");
        assertThat(result).extractingJsonPathNumberValue("$.credentialId").isEqualTo(22);
    }
    
    @Test
    void shouldDeserialize() throws IOException {
        var content = """
                {
                    "id": 1,
                    "ipAddress": "192.168.3.41",
                    "credentialId": 22
                }
                """;
        
        var device = json.parseObject(content);
        assertThat(device.id()).isEqualTo(1);
        assertThat(device.ipAddress()).isEqualTo("192.168.3.41");
        assertThat(device.credentialId()).isEqualTo(22);
    }
}
