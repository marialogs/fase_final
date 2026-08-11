# Loja Javaveira - Sistema de Pagamentos (PDV)

Sistema de linha de comando desenvolvido em Java para gerenciar funcionários e pagamentos de uma loja, aplicando os conceitos de Programação Orientada a Objetos: herança, classes abstratas, polimorfismo e encapsulamento.

## Funcionalidades

### Login
Cada funcionário possui um ID e uma senha cadastrados. O acesso ao sistema é feito escolhendo o perfil (Gerente ou Operador de Caixa) e informando essas credenciais.

### Gerente
- Cadastrar funcionário (Gerente ou Operador de Caixa)
- Alterar dados de um funcionário já cadastrado
- Listar todos os funcionários
- Gerar relatório de vendas (pagamentos aprovados e valor total)

### Operador de Caixa
- Abrir caixa
- Fechar caixa
- Realizar pagamento (somente com o caixa aberto)
- Listar pagamentos

### Pagamentos
O sistema aceita quatro formas de pagamento, cada uma com suas próprias regras de aprovação:
- **PIX**: exige chave PIX
- **Boleto**: exige código de barras
- **Cartão de Débito**: exige saldo disponível e senha, com verificação de saldo suficiente
- **Cartão de Crédito**: exige limite disponível, com opção de parcelamento e verificação de limite suficiente

## Como executar

1. Tenha o JDK instalado (Java 11 ou superior)
2. Pelo terminal, dentro da pasta do projeto, compile todos os arquivos:
   ```
   javac *.java
   ```
3. Execute o programa:
   ```
   java Main
   ```

## Login inicial

O sistema já inicia com um Gerente cadastrado para permitir o primeiro acesso e o cadastro dos demais funcionários:

- **ID:** 1
- **Senha:** admin123

## Estrutura de classes

```
Funcionario (abstrata)
 ├── Gerente
 └── OperadorCaixa

Pagamento (abstrata)
 ├── Pix
 ├── Boleto
 └── Cartao (abstrata)
      ├── CartaoDebito
      └── CartaoCredito

Loja - gerencia as listas de funcionários e pagamentos
```
