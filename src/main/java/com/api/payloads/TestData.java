
package com.api.payloads;

import java.util.HashMap;
import java.util.Map;

public class TestData {

    public static Map<String, Object> createUserPayload() {

        Map<String, Object> payload = new HashMap<>();

        payload.put("firstName", "Sajid");
        payload.put("lastName", "Abbas");
        payload.put("age", 28);

        return payload;
    }
}
