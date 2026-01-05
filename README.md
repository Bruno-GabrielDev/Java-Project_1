# Projeto de Programação Orientada a Objetos em Java

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

## 📋 Sobre o Projeto

Este repositório contém uma coleção abrangente de exercícios e implementações práticas em Java, desenvolvidos para demonstrar e consolidar os principais conceitos da Programação Orientada a Objetos (POO). O projeto foi estruturado de forma didática, permitindo o aprendizado progressivo dos fundamentos de POO através de exemplos práticos e aplicáveis.

## 🎯 Objetivos de Aprendizado

- Compreender e aplicar os quatro pilares da POO: Encapsulamento, Herança, Polimorfismo e Abstração
- Desenvolver habilidades em design de classes e relacionamentos entre objetos
- Praticar boas práticas de programação e convenções de código Java
- Implementar soluções para problemas reais utilizando paradigma orientado a objetos

## 📁 Estrutura do Projeto

O projeto está organizado em módulos independentes, cada um focado em aspectos específicos da POO:

### 1. **ExCard** - Sistema de Baralho
Implementação completa de um baralho de cartas tradicional.

**Conceitos abordados:**
- Modelagem de objetos do mundo real
- Utilização de Enums para representar valores e naipes
- Manipulação de coleções (ArrayList, Collections)
- Métodos de embaralhamento e distribuição

**Classes principais:** `Card`, `Deck`, `Suit`, `Rank`

---

### 2. **ExNamingConv** - Convenções de Nomenclatura
Demonstração das convenções de nomenclatura seguindo o Java Code Conventions.

**Conceitos abordados:**
- Padrões de nomenclatura para classes, métodos e variáveis
- Boas práticas de codificação Java
- Legibilidade e manutenibilidade de código

---

### 3. **ExSchedule** - Sistema de Agendamento
Aplicação para gerenciamento de reuniões e compromissos.

**Conceitos abordados:**
- Associações entre classes (Meeting, Participant, Room)
- Manipulação de datas e horários com LocalDateTime
- Validações de regras de negócio
- Tratamento de conflitos de agendamento

**Funcionalidades:**
- Criação e cancelamento de reuniões
- Verificação de disponibilidade
- Listagem de compromissos por período

---

### 4. **ExTeam** - Gerenciamento de Times Esportivos
Sistema para administração de times e jogadores.

**Conceitos abordados:**
- Relacionamento um-para-muitos (Team → Players)
- Composição e agregação de objetos
- Operações CRUD em coleções
- Métodos de busca e filtro

**Funcionalidades:**
- Cadastro de times e jogadores
- Associação de jogadores a times
- Estatísticas e relatórios

---

### 5. **ExUserAcc** - Rede Social Simplificada
Simulação de um sistema de posts e interações de usuários.

**Conceitos abordados:**
- Encapsulamento de dados sensíveis
- Associações bidirecionais (User ↔ Post)
- Gerenciamento de estado de objetos
- Data e hora de publicações

**Funcionalidades:**
- Criação de perfis de usuário
- Publicação e remoção de posts
- Timeline de publicações

---

### 6. **ProvasPoo1** - Sistema Acadêmico
Aplicação para gestão de alunos, disciplinas e matrículas.

**Conceitos abordados:**
- Modelagem de domínio acadêmico
- Relacionamentos muitos-para-muitos (Student ↔ Course)
- Gerenciamento de salas e capacidade
- Validações de matrícula

**Entidades:**
- Student (Aluno)
- Course (Disciplina)
- Enrollment (Matrícula)
- Classroom (Sala de Aula)

---

### 7. **ReservaHotel** - Sistema de Reservas
Plataforma para gerenciamento de reservas hoteleiras.

**Conceitos abordados:**
- Geração automática de identificadores únicos
- Relacionamentos complexos (Guest ↔ Room ↔ Reservation)
- Cálculo de períodos e valores
- Estados de reserva (pendente, confirmada, cancelada)

**Funcionalidades:**
- Cadastro de hóspedes e quartos
- Criação e gerenciamento de reservas
- Verificação de disponibilidade por período
- Cálculo de valores e estadias

## 🚀 Como Executar

### Pré-requisitos

- Java Development Kit (JDK) 17 ou superior
- IDE Java (recomendado: IntelliJ IDEA, Eclipse ou VS Code com Extension Pack for Java)
- Maven ou Gradle (opcional, para gerenciamento de dependências)

### Compilação e Execução

Cada módulo contém uma classe `Main` com exemplos de uso. Para executar:

#### Opção 1: Via Linha de Comando

```bash
# Compilar
javac -d bin src/main/java/NomeDoModulo/**/*.java

# Executar
java -cp bin NomeDoModulo.Main
```

#### Opção 2: Via IDE

1. Importe o projeto na sua IDE de preferência
2. Navegue até a classe `Main` do módulo desejado
3. Execute o método `main`

### Exemplo de Execução

```bash
# Executar o módulo de Baralho
javac -d bin src/main/java/ExCard/*.java
java -cp bin ExCard.Main

# Executar o módulo de Reservas
javac -d bin src/main/java/ReservaHotel/*.java
java -cp bin ReservaHotel.Main
```

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 17+
- **Paradigma:** Programação Orientada a Objetos
- **API:** Java Collections Framework, java.time

## 📚 Conceitos de POO Aplicados

### Encapsulamento
Controle de acesso a atributos e métodos através de modificadores de acesso (`private`, `protected`, `public`).

### Herança
Reutilização de código através de hierarquias de classes (onde aplicável).

### Polimorfismo
Capacidade de objetos de diferentes classes responderem à mesma mensagem de formas distintas.

### Abstração
Modelagem de entidades do mundo real focando em características essenciais.

### Composição e Agregação
Relacionamentos entre objetos representando "tem-um" e "parte-de".

## 🤝 Contribuindo

Contribuições são bem-vindas! Sinta-se à vontade para:

1. Fazer um fork do projeto
2. Criar uma branch para sua feature (`git checkout -b feature/NovaFuncionalidade`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/NovaFuncionalidade`)
5. Abrir um Pull Request

## 📝 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## ✉️ Contato

Para dúvidas, sugestões ou feedback, abra uma issue no repositório.

Autor
Bruno Gabriel Alves Silva
---

**Desenvolvido para fins educacionais** | Prática de Programação Orientada a Objetos