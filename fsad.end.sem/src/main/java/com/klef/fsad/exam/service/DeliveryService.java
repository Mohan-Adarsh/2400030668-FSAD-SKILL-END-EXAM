package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;
import java.util.List;

public interface DeliveryService {
    Delivery saveDelivery(Delivery delivery);
    void deleteDelivery(Long deliveryId);
    List<Delivery> getAllDeliveries();
    Delivery getDelivery(Long deliveryId);
}
