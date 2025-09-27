MERGE INTO product (id, name, description, price, stock_quantity, is_active) VALUES
(1,'Pizza Margherita', 'Pizza clássica com molho de tomate, mussarela e manjericão fresco', 35.90, 20, true),
(2,'Hambúrguer Artesanal', 'Hambúrguer 180g com queijo cheddar, bacon e molho especial', 28.50, 15, true),
(3,'Hot Dog Premium', 'Pão com salsicha premium, purê de batata, vinagrete e molhos', 18.90, 25, true),
(4,'Água Mineral 500ml', 'Água mineral natural sem gás', 5.00, 100, true),
(5,'Refrigerante Lata 350ml', 'Refrigerante gelado de cola', 7.50, 80, true),
(6,'Batata Frita Média', 'Porção de batata frita crocante com cheddar e bacon', 15.90, 30, true),
(7,'Sorvete de Chocolate', 'Sorvete cremoso de chocolate com calda', 12.90, 40, true);

MERGE INTO users (id, name, email, password, created_at) KEY(id) VALUES 
(1, 'João Silva', 'joao@email.com', 'Senha@123',CURRENT_TIMESTAMP),
(2, 'Maria Silva', 'maria@email.com', 'Senha@123', CURRENT_TIMESTAMP);

MERGE INTO address(id, user_id, complete_address) KEY(id) VALUES
(1, 1, 'R. Sen. Mendonça, 302 - Centro, Pelotas - RS, 96015-200'),
(2, 2, 'Av. Pres. Juscelino Kubitscheck de Oliveira 4808 - Areal, Pelotas - RS, 96080-780');