# 🚀 API de Upskilling/Reskilling 2030

![Java](https://img.shields.io/badge/Java-17%2B-blue?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green?style=flat-square)
![Persistência](https://img.shields.io/badge/Banco%20de%20Dados-H2-lightgrey?style=flat-square)
![Migração](https://img.shields.io/badge/Migração-Flyway-orange?style=flat-square)
![Swagger](https://img.shields.io/badge/Swagger-UI-blueviolet?style=flat-square)

---

## 🎯 Sobre o Projeto

Esta é uma **API RESTful** para uma **Plataforma de Upskilling/Reskilling**, desenvolvida para a **Global Solution da FIAP** com o tema "O Futuro do Trabalho".

O objetivo é fornecer uma solução de back-end que permita a profissionais (Usuários) se prepararem para as carreiras de 2030+, inscrevendo-se em Trilhas de Aprendizagem focadas em competências do futuro.

O projeto demonstra a aplicação de:
- Arquitetura em camadas (`Controller`, `Service`, `Repository`);
- Persistência de dados com banco relacional (H2);
- Gerenciamento de versão de banco de dados e *seeds* (Flyway);
- Validação de dados (DTOs) e tratamento de exceções centralizado (`@RestControllerAdvice`).

### 🌍 Conexão com ODS

O projeto está alinhado aos **Objetivos de Desenvolvimento Sustentável (ODS)** da ONU:
* **ODS 4 (Educação de Qualidade):** Promovendo a educação contínua.
* **ODS 8 (Trabalho Decente e Crescimento Econômico):** Requalificando a força de trabalho.
* **ODS 9 (Indústria, Inovação e Infraestrutura):** Fomentando habilidades tecnológicas.

---

## ✨ Funcionalidades Principais

- **2 CRUDs Completos (Obrigatório):**
  - Gerenciamento de `Usuarios` (profissionais/alunos).
  - Gerenciamento de `TrilhasDeAprendizagem` (cursos).
- **Endpoint Bônus (Matrícula):**
  - `POST`: Matricular um usuário em uma trilha.
  - `GET`: Listar as trilhas de um usuário.
  - `PUT`: Transferir o usuário para uma nova trilha.
  - `DELETE`: Cancelar a matrícula.
- **Migrações e Seeds (Flyway):**
  - `V1`: Criação de todo o schema do banco (`usuarios`, `trilhas`, `competencias`, `matriculas`).
  - `V2`: Carga inicial de dados (seeds) com trilhas e competências pré-cadastradas.
- **Validações (Bean Validation):**
  - DTOs (`@Valid`) garantem a integridade dos dados de entrada (ex: `@NotBlank`, `@Email`, `@Pattern` para Nível).
- **Tratamento de Erros:** Respostas centralizadas para:
  - `400 Bad Request` → Erros de validação (ex: email inválido).
  - `404 Not Found` → Recurso não encontrado (ex: `UsuarioNaoEncontradoException`).
  - `409 Conflict` → Violação de regra de negócio (ex: `MatriculaJaExistenteException`).
- **Documentação Interativa:** Endpoints 100% documentados e testáveis via **Swagger UI**.

---

## 🚀 Tecnologias Utilizadas

| Categoria | Tecnologia |
|------------|-------------|
| **Linguagem** | Java 17 |
| **Framework** | Spring Boot 3.x |
| **Persistência** | H2 Database (Em memória) |
| **Migração de Banco** | Flyway |
| **Validação** | Spring Validation (Hibernate Validator) |
| **Documentação** | SpringDoc OpenAPI (Swagger UI) 2.x |
| **Build** | Apache Maven |
| **Utilitários** | Lombok (Opcional) |

---

## ⚙️ Como Rodar o Projeto

### 1️⃣ Pré-requisitos
- Java Development Kit (JDK) 17 ou superior
- Apache Maven 3.8+
- Git (para clonar o repositório)

### 2️⃣ Clonar o Repositório
```bash
git clone https://github.com/Akiozin/api-Upskilling.git
cd api-Upskilling
```

### 3️⃣ Executar com Maven
Use o wrapper do Maven (mvnw) para compilar, rodar as migrações do Flyway e iniciar a aplicação:

```bash
# Em Linux/macOS
./mvnw spring-boot:run

# Em Windows
.\mvnw.cmd spring-boot:run
```

A API estará disponível em: 👉 http://localhost:8080

---

## 📖 Swagger UI (Documentação Interativa)

Acesse a documentação gerada automaticamente pelo Swagger para visualizar e testar todos os endpoints em tempo real:

🔗 **URL:** http://localhost:8080/swagger-ui.html

Nesta página, é possível:

- Visualizar todos os endpoints agrupados (por Controller);
- Consultar os DTOs de entrada (com suas validações);
- Executar requisições diretamente pelo navegador.

---

## 💿 Console do Banco H2

Para verificar os dados no banco (tabelas e seeds criados pelo Flyway), acesse o console do H2:

🔗 **URL:** http://localhost:8080/h2-console

⚠️ **Credenciais de Acesso:**

| Campo | Valor |
|-------|-------|
| Driver Class | org.h2.Driver |
| JDBC URL | jdbc:h2:mem:skilldb |
| User Name | sa |
| Password | password |

---

## 💡 Exemplos de Chamadas (Fluxo de Teste)

*(IDs como 1, 2 são exemplos. Use os IDs retornados pela sua API.)*

### 1️⃣ Criar um novo Usuário
```bash
curl -X POST "http://localhost:8080/usuarios" -H "Content-Type: application/json" -d '{
  "nome": "Guilherme Akio",
  "email": "akio@fiap.com.br",
  "areaAtuacao": "TI",
  "nivelCarreira": "Junior"
}'
```

### 2️⃣ Listar Trilhas (Ver os seeds)
```bash
curl -X GET "http://localhost:8080/trilhas"
```

### 3️⃣ Matricular Usuário (Bônus)
```bash
curl -X POST "http://localhost:8080/matriculas/usuarios/1/trilhas/2"
```

### 4️⃣ Listar Matrículas do Usuário
```bash
curl -X GET "http://localhost:8080/matriculas/usuarios/1"
```

### 5️⃣ Transferir Usuário
```bash
curl -X PUT "http://localhost:8080/matriculas/10/transferir/3"
```

### 6️⃣ Cancelar Matrícula
```bash
curl -X DELETE "http://localhost:8080/matriculas/10"
```

---

## 👥 Integrantes

- Guilherme Akio – RM: 98582  
- Açussena Macedo Mautone – RM: 552568 
- Fabrício Saavedra – RM: 97631 

---

💻 **Desenvolvido com Java + Spring Boot — Global Solution FIAP 2025.**
