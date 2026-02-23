package com.tejait.order_service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class OrderService {

    OrderRepository repository;

    WebClient webClient;

    public Orders saveOrder(OrderRequestDto request) {
     Orders orders=new Orders();
     orders.setProductId(request.getProductId());
     orders.setAmount(request.getAmount());
     orders.setQty(request.getQty());

      Product product =webClient.get()
              .uri("http://localhost:8080/products/getById/" +request.getProductId())
              .retrieve()
              .bodyToMono(Product.class)
              .block();
      orders.setProductName(product.getName());
      orders.setOrderStatus("CREATED");
      repository.save(orders);

     Boolean quantity =webClient.get()
             .uri("http://localhost:8080/inventory/getQty/" +request.getProductId()+"/"+request.getQty())
             .retrieve()
             .bodyToMono(Boolean.class)
             .block();

     if(!quantity){

         orders.setOrderStatus("FAILED");
        return repository.save(orders);
     }

     webClient.post()
             .uri("http://localhost:8080/payment/makePayment")
             .bodyValue(new PaymentRequestDto(orders.getId() , orders.getAmount()))
             .retrieve()
             .toBodilessEntity();
     webClient.post()
             .uri("http://localhost:8080/notification/send")
             .bodyValue(orders.getId()+" "+orders.getProductName()+" "+"YOUR ORDER IS PLACES successfully")
             .retrieve()
             .toBodilessEntity();

     orders.setOrderStatus("CONFIRMED");
     return repository.save(orders);
    }
}
