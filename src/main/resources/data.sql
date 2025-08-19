-- Insertar personas
INSERT INTO persons (name, gender, age, identification, address, phone) VALUES
('Jose Lema', 'M', 35, '1234567890', 'Otavalo sn y principal', '098254785'),
('Marianela Montalvo', 'F', 32, '0987654321', 'Amazonas y NN.UU', '097548965'),
('Juan Osorio', 'M', 40, '1122334455', '13 junio y Equinoccial', '098874587');

-- Insertar clientes
INSERT INTO clients (id, password, status) VALUES
(1, '1234', true),
(2, '5678', true),
(3, '1245', true);