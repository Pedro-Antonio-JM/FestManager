# FestManager — Sistema de Gestão de Festivais e Eventos

Sistema desktop, em **Java** com interface gráfica em **JavaFX**, para organizar festivais e eventos de um ou vários dias: espaços, atrações, grade de programação, venda de ingressos, controle de acesso (check-in) e cancelamento com reembolso.

Projeto da disciplina de Programação Orientada a Objetos.

**Autor:** Pedro Antônio Jácome Mourão — Matrícula 596100

---

## Funcionalidades

* **Eventos e espaços:** cadastro de eventos (um ou vários dias), com palcos, tendas e áreas gastronômicas, cada um com capacidade e área de acesso (geral, VIP ou camarote).
* **Lotes de ingressos:** vários lotes por evento, com preço progressivo: quando um lote esgota, a venda passa ao seguinte.
* **Atrações e programação:** shows, palestras e oficinas, agendados em um espaço e horário. A grade é exibida ordenada por horário e por espaço.
* **Venda de ingressos:** Pista, VIP, Camarote, Meia-Entrada e Cortesia, com carrinho e total da compra.
* **Check-in:** a portaria libera a entrada pelo código do ingresso, conferindo permissão, validade, área e lotação do espaço, com aviso ao atingir 90% da lotação.
* **Cancelamento:** reembolso de 80% do valor pago, dentro do prazo.
* **Persistência:** todos os dados são salvos em arquivo e recarregados ao abrir o sistema.

## Regras de negócio

| Regra | Descrição |
|---|---|
| **Conflito de horário** | Um espaço não pode ter duas atrações com horários sobrepostos; a mesma atração não pode estar em dois espaços ao mesmo tempo; o agendamento precisa estar dentro do período do evento. |
| **Lotação na venda** | Cada venda confere a capacidade do lote e a do evento. As cortesias também contam na lotação. |
| **Meia-entrada** | Limitada a 40% de cada lote e exige um documento (RG, CPF ou CNH) com formato válido. |
| **Áreas por tipo** | Pista, Meia-Entrada e Cortesia entram na área geral; VIP entra na geral e na VIP; Camarote entra em todas. |
| **Uso único** | Um ingresso só pode ser usado uma vez; ingressos cancelados não entram. |
| **Permissões** | Só o staff da portaria e o administrador fazem check-in; só o administrador emite cortesias. |
| **Cancelamento** | Só o dono do ingresso cancela, até 7 dias antes do início do evento, com reembolso de 80% do valor pago. Ingressos já utilizados não podem ser cancelados. |

Valores dos ingressos, em relação ao preço do lote: Pista 100%, VIP 150%, Camarote 200%, Meia-Entrada 50% e Cortesia 0%.

## Conceitos de POO aplicados

* **Encapsulamento:** atributos privados; contadores do lote e status do ingresso só mudam por métodos que protegem as regras.
* **Herança e classes abstratas:** `Pessoa`, `Espaco`, `Atracao` e `Ingresso`, cada uma com suas subclasses.
* **Polimorfismo:** o carrinho soma `calcularValor()` e o check-in consulta `permiteAcesso()` sem saber o tipo de cada ingresso.
* **Interfaces:** `Documento` (implementada por `RG`, `CPF` e `CNH`) e `PoliticaReembolso` (padrão Strategy), além de `Comparable` e `Serializable`.
* **Exceções personalizadas:** oito exceções que protegem as regras de negócio.
* **Coleções, enumerações e arquivos:** listas de objetos, enums para áreas, funções e status, e persistência por serialização.

## Organização do código

```text
src/festmanager
 ├── enums/         # AreaAcesso, FuncaoStaff, StatusIngresso
 ├── excecoes/      # exceções personalizadas das regras de negócio
 ├── interfaces/    # PoliticaReembolso
 ├── modelo/
 │    ├── pessoas/       # Pessoa (abstrata), Comprador, Staff, Administrador
 │    ├── espacos/       # Espaco (abstrata), Palco, Tenda, AreaGastronomica
 │    ├── atracoes/      # Atracao (abstrata), Show, Palestra, Oficina
 │    ├── ingressos/     # Lote, Ingresso (abstrata) e subclasses
 │    ├── documentos/    # Documento (interface), RG, CPF, CNH
 │    ├── programacao/   # Agendamento, Programacao
 │    ├── evento/        # Evento
 │    └── operacoes/     # Carrinho, CheckIn
 ├── servicos/      # VendaService, CheckInService, CancelamentoService, ReembolsoPadrao
 ├── persistencia/  # DadosSistema, RepositorioArquivo
 └── ui/            # interface gráfica JavaFX
```

O **modelo** guarda os dados e as regras simples de cada classe; os **serviços** aplicam as regras que envolvem várias classes; a **interface gráfica** só coleta dados, chama os serviços e exibe as mensagens.

## Como executar

**Requisitos:** JDK 25 e o JavaFX SDK 25 (módulo `javafx.controls`). Nenhuma outra biblioteca externa.

1. Clone o repositório e abra o projeto no IntelliJ IDEA:

   ```bash
   git clone https://github.com/Pedro-Antonio-JM/FestManager.git
   ```

2. Baixe o JavaFX SDK 25 e adicione a pasta `lib` dele em **File → Project Structure → Libraries → +**.
3. Em **Edit Configurations**, na configuração da classe `festmanager.ui.Launcher`, abra **Modify options → Add VM options** e informe:

   ```text
   --module-path /caminho/para/javafx-sdk-25/lib --add-modules javafx.controls
   ```

4. Execute a classe **`festmanager.ui.Launcher`**.

Os dados são gravados em `dados/festmanager.dat` pelo botão **Salvar dados** e ao fechar a janela. Na primeira execução, o sistema abre vazio.

## Roteiro rápido de teste

1. **Eventos:** crie um evento (por exemplo, de 20/12/2026 a 22/12/2026), dois lotes, um palco e uma tenda VIP.
2. **Pessoas:** crie um comprador, um staff da portaria e um administrador.
3. **Atrações:** crie um show e agende no palco, em um dia do evento.
4. **Vendas:** adicione uma Pista, um VIP e uma Meia-Entrada ao carrinho do comprador.
5. **Check-in:** libere a entrada de um ingresso com o staff da portaria.
6. **Cancelamento:** cancele um ingresso ainda não utilizado e confira o reembolso de 80%.
7. **Persistência:** salve, feche e abra de novo; os dados continuam lá.

Para ver as exceções, tente agendar dois horários sobrepostos no mesmo palco, usar um ingresso duas vezes ou emitir uma cortesia com o staff da portaria.
