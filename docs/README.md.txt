# Sistema de Controle de Despesas

## Versão 0.0.1 (Entrega B4T01.1)

### 📌 Descrição
Primeira versão do sistema, com o menu principal criado e as funcionalidades representadas por mensagens (`println`) ao acessar cada opção.

### 📋 Funcionalidades simuladas
- Entrar Despesa  
- Anotar Pagamento  
- Listar Despesas em Aberto  
- Listar Despesas Pagas  
- Gerenciar Tipos de Despesa  
- Gerenciar Usuários  
- Sair  

### 🧱 Estrutura de Arquivos

ControleDespesas
│
├── data
│ ├── despesas.txt
│ ├── tipos_despesa.txt
│ └── usuarios.txt
│
├── src
│ ├── Main.java
│ ├── Despesa.java
│ ├── DespesaEventual.java
│ ├── DespesaSuperflua.java
│ ├── DespesaTransporte.java
│ ├── Pagavel.java
│ ├── TipoDespesa.java
│ ├── Usuario.java
│ └── Utils.java
│
│ 
└── docs
      └── README.md