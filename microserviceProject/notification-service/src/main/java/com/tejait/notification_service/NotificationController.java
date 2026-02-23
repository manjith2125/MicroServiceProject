package com.tejait.notification_service;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@AllArgsConstructor
@RestController
@RequestMapping("notification")
public class NotificationController {

    NotificationRepository repository;

    @PostMapping("send")
  public Notification sendNotification(@RequestBody String message){
        Notification notification=new Notification();
        notification.setMessage(message);
        notification.setSendAt(LocalDateTime.now());
        return repository.save(notification);


  }

}
