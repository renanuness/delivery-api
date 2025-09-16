package br.edu.infnet.deliveryapi.service;

import java.util.UUID;

import br.edu.infnet.deliveryapi.service.dto.CartDTO;
import br.edu.infnet.deliveryapi.service.dto.FinishOrderDTO;

public interface OrderService {
	CartDTO AddProductToCart(UUID productId);
	//AdicionarProdutoNoCarrinho -> OrderController
	CartDTO GetUserCart();
	//ListarProdutoCarrinho -> OrderController
	CartDTO RemoveProductFromCart(UUID cartProductId);
	//RemoverProdutoCarrinho -> OrderController
	void FinishOrder(FinishOrderDTO order);
	//FinalizarPedido -> OrderController
}
