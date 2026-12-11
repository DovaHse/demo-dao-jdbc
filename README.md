Projeto prático de estudo desenvolvido em Java com foco na implementação do padrão DAO (Data Access Object) utilizando JDBC e MySQL. O objetivo é consolidar os fundamentos de acesso a dados relacional, separação de responsabilidades, fábrica de conexões/DAOs e execução de operações CRUD antes da transição para frameworks ORM como JPA/Hibernate e Spring Data JPA.
O que foi praticado:
Modelagem das entidades Department e Seller (incluindo relacionamento entre elas)   
Definição de contratos com DepartmentDao e SellerDao e suas implementações em JDBC (DepartmentDaoJDBC e SellerDaoJDBC)   
Instanciação centralizada via DaoFactory   
Operações de inserir, atualizar, excluir por ID e consultar registros (findById, findAll e busca por departamento)   
Tratamento de exceções de banco (DbException) e fechamento de recursos (Connection, Statement, ResultSet).
