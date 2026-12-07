# Parcelamento de contratos em Java

Exercício de interfaces em Java. O programa recebe os dados de um contrato pelo console e gera parcelas mensais de valor fixo. A classe `Payment` recebe um serviço de taxas pela interface `OnlineServicesTax`, o que permite implementar outras regras de cobrança sem mudar a geração das parcelas.

## Como funciona

1. Informe o número do contrato, a data no formato `dd/MM/yyyy`, o valor total e a quantidade de parcelas.
2. Digite `PP` para usar a implementação `PaypalTax`. Digite valores decimais com ponto, como `600.00`.
3. O programa exibe os dados do contrato e a data e o valor de cada parcela com duas casas decimais. A parcela de número `i` vence `i` meses após a data do contrato.

O programa mostra uma mensagem e encerra se a data for inválida, se o valor não for um número positivo e finito, se a quantidade de parcelas não for um inteiro positivo ou se o serviço informado for desconhecido.

A implementação `PaypalTax` aplica uma taxa única de 2% e juros simples de 1% por mês, ambos calculados sobre o valor original do contrato. São as regras do exercício, e o cálculo é feito localmente.

```text
juros = valor do contrato × 1% × quantidade de parcelas
taxa = valor do contrato × 2%
valor da parcela = (valor do contrato + juros + taxa) ÷ quantidade de parcelas
```

## Como executar

O projeto está configurado para o **JDK 25** no Eclipse e usa apenas a biblioteca padrão do Java.

```bash
git clone https://github.com/Duvvin/interface-noAI.git
cd interface-noAI
javac -encoding UTF-8 -d out -sourcepath src src/program/Main.java
java -cp out program.Main
```

No Eclipse ou no Spring Tools, use **File → Import → General → Existing Projects into Workspace**, selecione a pasta do repositório e importe o projeto `contract`. Abra `src/program/Main.java` e selecione **Run As → Java Application**.

## Exemplo

Para simular o contrato 42, informe os dados abaixo, um por linha.

```text
42
31/01/2027
600.00
3
PP
```

A taxa é de R$ 12 e os juros somam R$ 18. O total de R$ 630 é dividido em três parcelas de R$ 210.

| Parcela | Vencimento | Valor exibido |
| --- | --- | ---: |
| 1 | 28/02/2027 | R$ 210.00 |
| 2 | 31/03/2027 | R$ 210.00 |
| 3 | 30/04/2027 | R$ 210.00 |

Como cada vencimento é calculado a partir da data do contrato, a parcela de março volta a cair no dia 31 mesmo quando a de fevereiro cai no dia 28.

## Estrutura do código

| Classe ou interface | Responsabilidade |
| --- | --- |
| [`Main`](src/program/Main.java) | Lê os dados no console, seleciona o serviço de taxas e inicia a geração das parcelas. |
| [`Contract`](src/model/entities/Contract.java) | Guarda o número, a data e o valor do contrato. |
| [`OnlineServicesTax`](src/model/services/OnlineServicesTax.java) | Define as operações para calcular juros e taxa de pagamento. |
| [`PaypalTax`](src/model/services/PaypalTax.java) | Implementa as regras de cobrança do exercício. |
| [`Payment`](src/model/services/Payment.java) | Calcula o valor fixo e exibe os vencimentos mensais. |
