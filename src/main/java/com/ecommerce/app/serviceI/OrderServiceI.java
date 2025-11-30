package com.ecommerce.app.serviceI;

import com.ecommerce.app.dto.OrderFilterRequest;
import com.ecommerce.app.dto.OrderPlaceDTO;

public interface OrderServiceI {
	void placeOrder(OrderPlaceDTO requestDTO);
	void cancelOrder(Long orderId);
	Object getAllOrdersHistory(OrderFilterRequest req) throws Exception;
	Object getAllOrdersHistoryToSeller(OrderFilterRequest req);
}