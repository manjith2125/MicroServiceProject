package com.tejait.api_gateway;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallBackController {

    @GetMapping("/fallback/product")
    public ResponseEntity<String> productFallback(){

        return new ResponseEntity<>("Product service has Issue please Contact Developer Manjith : 8885399009", HttpStatus.SERVICE_UNAVAILABLE);
    }
    @GetMapping("/fallback/inventory")
    public ResponseEntity<String> inventoryFallback(){

        return new ResponseEntity<>("Inventory service has Issue please Contact Developer Manjith : 8885399009", HttpStatus.SERVICE_UNAVAILABLE);
    }
    @GetMapping("/fallback/payment")
    public ResponseEntity<String> paymentFallback(){

        return new ResponseEntity<>("Payment service has Issue please Contact Developer Manjith : 8885399009", HttpStatus.SERVICE_UNAVAILABLE);
    }
    @GetMapping("/fallback/notification")
    public ResponseEntity<String> notificationFallback(){

        return new ResponseEntity<>("Notification service has Issue please Contact Developer Manjith : 8885399009", HttpStatus.SERVICE_UNAVAILABLE);
    }
    @GetMapping("/fallback/order")
    public ResponseEntity<String> orderFallback(){

        return new ResponseEntity<>("Product service has Issue please Contact Developer Manjith : 8885399009", HttpStatus.SERVICE_UNAVAILABLE);
    }
}
