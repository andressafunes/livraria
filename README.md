# 🛍️ Projeto Livraria — Spring Boot

Este é um projeto **em desenvolvimento**, criado com fins **didáticos e fictícios**, que representa o backend de uma **Livraria** desenvolvida com **Java Spring Boot**.  
O sistema tem como objetivo o **gerenciamento de produtos e categorias**, permitindo o cadastro, listagem, atualização e exclusão de registros.  
Além disso, há um **relacionamento Many-to-Many** entre as entidades **Produto** e **Categoria**, representando produtos que podem pertencer a múltiplas categorias e categorias que contêm vários produtos.

---

## 🧩 Estrutura das Entidades

### **Produto**
Representa os produtos disponíveis na livraria (livros, revistas, coleções, etc).

| Atributo | Tipo | Descrição |
|-----------|------|-----------|
| `id` | Long | Identificador único do produto |
| `nome` | String | Nome do produto |
| `descricao` | String | Descrição detalhada do produto |
| `preco` | BigDecimal | Preço de venda |
| `categoria` | List<Categoria> | Lista de categorias associadas ao produto |

---

### **Categoria**
Representa os diferentes gêneros ou seções da livraria.

| Atributo | Tipo | Descrição |
|-----------|------|-----------|
| `id` | Long | Identificador único da categoria |
| `nome` | String | Nome da categoria (ex: Fantasia, Romance, Mitologia Grega) |
| `descricao` | String | Breve descrição da categoria |
| `produtos` | List<Produto> | Lista de produtos associados à categoria |

---

### **Relacionamento**

O relacionamento entre **Produto** e **Categoria** é do tipo **@ManyToMany**, representado no banco de dados por uma **tabela intermediária** que contém as **chaves estrangeiras** (`produto_id` e `categoria_id`).

Diagrama simplificado:

```
Produto ⟷ Produto_Categoria ⟷ Categoria
```

---

## 🚀 Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot 3+**
- **Spring Web**
- **Spring Data JPA**
- **Hibernate**
- **Jakarta Validation**
- **Swagger / Springdoc OpenAPI** (para documentação da API)
- **Maven**

---

## ⚙️ Como Executar o Projeto

1. **Clone o repositório:**
   ```bash
   git clone https://github.com/seuusuario/livraria.git
   ```

2. **Acesse o diretório do projeto:**
   ```bash
   cd livraria
   ```

3. **Execute o projeto:**
   ```bash
   mvn spring-boot:run
   ```
   Ou, se estiver usando uma IDE (IntelliJ, Eclipse, VSCode), execute a classe principal `LivrariaApplication.java`.

4. **Acesse a aplicação:**
   - API: [http://localhost:8080](http://localhost:8080)
   - Documentação Swagger: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## 📄 Endpoints Principais

### **Produtos**
| Método | Endpoint | Descrição |
|--------|-----------|-----------|
| `GET` | `/produtos` | Lista todos os produtos |
| `GET` | `/produtos/{id}` | Busca um produto pelo ID |
| `GET` | `/produtos/titulo/{titulo}` | Busca um produto pelo titulo |
| `POST` | `/produtos` | Cadastra um novo produto |
| `PUT` | `/produtos` | Atualiza um produto existente |
| `DELETE` | `/produtos/{id}` | Exclui um produto pelo ID |

### **Categorias**
| Método | Endpoint | Descrição |
|--------|-----------|-----------|
| `GET` | `/categorias` | Lista todas as categorias |
| `GET` | `/categorias/{id}` | Busca uma categoria pelo ID |
| `GET` | `/categorias/nome/{nome}` | Busca uma categoria pelo nome |
| `POST` | `/categorias` | Cadastra uma nova categoria |
| `PUT` | `/categorias` | Atualiza uma categoria existente |
| `DELETE` | `/categorias/{id}` | Exclui uma categoria pelo ID |

---

## 💡 Observações

- Este é um **projeto fictício**, desenvolvido para fins de **aprendizado** em **Java com Spring Boot**.  
- O código segue as boas práticas de **camadas (Controller, Service e Repository)**.  
- O **relacionamento Many-to-Many** foi implementado para consolidar o entendimento sobre mapeamentos JPA.  
- As entidades e dados podem ser adaptados conforme as necessidades do desenvolvedor.

---

## 🧑‍💻 Autor

**Andressa Funes**  
Projeto desenvolvido para fins de estudo em **Java e Spring Boot**.
