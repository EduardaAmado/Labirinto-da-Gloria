# 🎮 Labirinto da Glória

Um jogo de aventura e estratégia desenvolvido em Java, onde jogadores competem para ser o primeiro a chegar à sala central do labirinto, enfrentando puzzles, eventos e desafios ao longo do caminho.

## 📋 Descrição do Projeto

**Labirinto da Glória** é um jogo de tabuleiro baseado em turnos implementado em Java puro, sem uso de bibliotecas externas. O jogo apresenta:

- **Labirintos complexos** com múltiplas salas e corredores
- **Sistema de puzzles** que desafiam os jogadores
- **Eventos dinâmicos** que afetam o progresso
- **Alavancas** que modificam o estado do labirinto
- **Bots inteligentes** com estratégias diferentes
- **Sistema de relatórios** detalhado
- **Editor de mapas** integrado

## 🎯 Objetivos

O objetivo principal do jogo é ser o **primeiro jogador a chegar à sala central** do labirinto. Para isso, os jogadores devem:

1. Navegar pelo labirinto através de corredores
2. Resolver puzzles para ganhar pontos e desbloquear caminhos
3. Ativar alavancas para modificar o labirinto
4. Lidar com eventos que podem ajudar ou atrapalhar
5. Gerenciar recursos como chaves e itens
6. Competir contra outros jogadores ou bots

## 📜 Regras Académicas

Este projeto foi desenvolvido seguindo regras académicas rigorosas:

- ✅ **Sem Java Collections Framework**: Todas as estruturas de dados foram implementadas manualmente
- ✅ **Estruturas customizadas**: `ArrayListCustom`, `LinkedListCustom`, `HashMapCustom`, `QueueCustom`, `StackCustom`, `GraphCustom`
- ✅ **Sem bibliotecas externas**: Apenas Java padrão (`java.io`, `java.util` básico)
- ✅ **Código puro Java**: Sem frameworks ou dependências externas
- ✅ **Arquitetura modular**: Separação clara de responsabilidades

## 📁 Estrutura de Pastas

```
projeto_marco/
│
├── src/                          # Código-fonte principal
│   └── pt/
│       └── labirinto/
│           ├── app/              # Interface e controle
│           │   ├── Main.java
│           │   ├── CLIManager.java
│           │   └── GameController.java
│           │
│           ├── engine/           # Motor do jogo
│           │   ├── GameEngine.java
│           │   ├── TurnProcessor.java
│           │   ├── RandomBotStrategy.java
│           │   └── HeuristicBotStrategy.java
│           │
│           ├── io/               # Entrada/Saída
│           │   ├── FileManager.java
│           │   ├── MapIO.java
│           │   ├── PuzzleIO.java
│           │   ├── PuzzleBankIO.java
│           │   ├── MapEditorCLI.java
│           │   ├── ReportWriter.java
│           │   └── GameStatistics.java
│           │
│           ├── model/            # Modelos de dados
│           │   ├── Labyrinth.java
│           │   ├── Room.java
│           │   ├── Corridor.java
│           │   ├── Player.java
│           │   ├── BotPlayer.java
│           │   ├── Puzzle.java
│           │   ├── Lever.java
│           │   ├── Event.java
│           │   ├── Item.java
│           │   └── Report.java
│           │
│           ├── structures/       # Estruturas de dados customizadas
│           │   ├── ArrayListCustom.java
│           │   ├── LinkedListCustom.java
│           │   ├── HashMapCustom.java
│           │   ├── QueueCustom.java
│           │   ├── StackCustom.java
│           │   └── GraphCustom.java
│           │
│           ├── util/             # Utilitários
│           │   ├── Logger.java
│           │   └── RandomGenerator.java
│           │
│           └── engine/           # Estados e regras
│               ├── GameState.java
│               └── GameRules.java
│
├── resources/                    # Recursos do jogo
│   ├── maps/                     # Mapas do jogo
│   │   └── example_map_1.json
│   └── puzzles/                  # Banco de puzzles
│       └── puzzles_bank.json
│
├── tests/                        # Testes automáticos
│   └── TestRunner.java
│
├── reports/                      # Relatórios gerados
│   └── .gitkeep
│
└── README.md                     # Este arquivo
```

## 🔨 Como Compilar

Para compilar o projeto, execute o seguinte comando no diretório raiz:

```bash
javac -d out $(find src -name "*.java")
```

**Alternativa para Windows (PowerShell):**
```powershell
Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { javac -d out $_.FullName }
```

**Alternativa para Windows (CMD):**
```cmd
for /r src %f in (*.java) do javac -d out "%f"
```

Os arquivos compilados serão gerados no diretório `out/`.

## ▶️ Como Executar

Após compilar, execute o jogo com:

```bash
java -cp out pt.labirinto.app.Main
```

## 🎮 Como Usar o Modo Manual

No modo manual, você controla um ou mais jogadores humanos:

1. **Inicie o jogo** e escolha a opção `1. Jogar (Manual)`
2. **Carregue um mapa** (ou pressione ENTER para usar o padrão)
3. **Configure os jogadores**:
   - Número de jogadores humanos (1-4)
   - Nome de cada jogador
   - Número de bots (0-3)
   - Estratégia de cada bot (Aleatória ou Heurística)

4. **Durante o jogo**:
   - Veja o estado atual da sua sala
   - Escolha uma ação do menu:
     - `1` - Mover para outra sala
     - `2` - Resolver puzzle (se disponível)
     - `3` - Ativar alavanca (se disponível)
     - `4` - Ver inventário
     - `5` - Ver histórico
     - `0` - Passar turno

5. **Ao mover**:
   - Escolha o número da sala de destino
   - Eventos do corredor serão executados automaticamente
   - Itens na sala serão coletados automaticamente

6. **Para resolver puzzles**:
   - Digite sua resposta quando solicitado
   - Respostas corretas dão pontos
   - Você pode pedir uma dica antes de responder

7. **Vitória**: O primeiro jogador a chegar à sala central vence!

### Exemplo de Jogada Manual

```
╔══════════════════════════════════════════════════════════╗
║                    MENU PRINCIPAL                       ║
╚══════════════════════════════════════════════════════════╝

1. Jogar (Manual)
2. Jogar (Automático)
3. Editor de Mapas
4. Analisar Relatório
0. Sair

Escolha uma opção: 1

Caminho do mapa (ex: resources/maps/example_map_1.json): 
Mapa carregado: Labirinto Exemplo

Número de jogadores humanos (1-4): 1
Nome do jogador 1: João

Número de bots (0-3): 1
Nome do bot 1: Bot1
Estratégia (1=Aleatória, 2=Heurística): 2

=== LABIRINTO DA GLÓRIA - MODO MANUAL ===

╔══════════════════════════════════════════════════════════╗
║                    ESTADO DO JOGO                       ║
╚══════════════════════════════════════════════════════════╝

Jogador: João | Pontuação: 0 | Saúde: 100/100
Sala atual: Entrada (ID: 1)
Descrição: A entrada do labirinto...

Salas adjacentes:
  1. Sala Norte (ID: 2)
  2. Sala Leste (ID: 3)

=== MENU DE AÇÕES ===
1. Mover para outra sala
2. Resolver puzzle
3. Ativar alavanca
4. Ver inventário
5. Ver histórico
0. Passar turno

Escolha uma ação: 1

Escolha a sala de destino (0 para cancelar):
  1. Sala Norte (ID: 2)
  2. Sala Leste (ID: 3)
Escolha: 1

João moveu-se para Sala Norte.
Você explorou uma nova sala e ganhou 10 pontos!

[Pressione ENTER para continuar...]
```

## 🤖 Como Usar os Bots

O jogo suporta dois tipos de bots:

### 1. Bot Aleatório (`RandomBotStrategy`)
- Escolhe movimentos aleatoriamente
- Responde puzzles aleatoriamente
- Ativa alavancas aleatoriamente
- Ideal para testes e diversão

### 2. Bot Heurístico (`HeuristicBotStrategy`)
- Usa BFS (Breadth-First Search) para encontrar o caminho mais curto ao centro
- Sempre coleta itens
- Usa chaves quando necessário
- Sempre ativa alavancas
- Mais desafiador e estratégico

### Modo Automático

No modo automático, apenas bots jogam:

1. Escolha `2. Jogar (Automático)` no menu
2. Configure 2-4 bots com suas estratégias
3. Acompanhe a partida automaticamente
4. O jogo pausa entre turnos para visualização

### Exemplo de Jogo Automático

```
=== LABIRINTO DA GLÓRIA - MODO AUTOMÁTICO ===

Os bots jogarão automaticamente. Acompanhe a partida!

[Pressione ENTER para continuar...]

╔══════════════════════════════════════════════════════════╗
║                    ESTADO DO JOGO                       ║
╚══════════════════════════════════════════════════════════╝

=== TURNO DO BOT: Bot1 ===
Processando decisão do bot...

Bot1 moveu-se para Sala Norte.
Bot1 completou seu turno.

[Pressione ENTER para continuar...]
```

## 🗺️ Como Editar Mapas

O jogo inclui um editor de mapas integrado:

1. Escolha `3. Editor de Mapas` no menu principal
2. Siga as instruções para:
   - Criar novo mapa
   - Editar mapa existente
   - Adicionar salas
   - Conectar salas com corredores
   - Adicionar puzzles e alavancas
   - Definir entrada e saída

### Estrutura de um Mapa JSON

```json
{
  "name": "Nome do Mapa",
  "description": "Descrição do mapa",
  "rooms": [
    {
      "id": 1,
      "name": "Entrada",
      "description": "...",
      "type": "ENTRY"
    }
  ],
  "corridors": [
    {
      "id": 1,
      "fromRoomId": 1,
      "toRoomId": 2,
      "direction": "norte"
    }
  ],
  "entranceRoomId": 1,
  "exitRoomId": 5
}
```

## 📊 Como Gerar/Ler Relatórios

### Gerar Relatório

Ao final de uma partida, você pode gerar um relatório completo:

1. Quando o jogo terminar, será perguntado: "Deseja gerar um relatório do jogo? (s/n)"
2. Digite `s` para gerar
3. Informe o caminho do arquivo (ex: `reports/game_report.json`)
4. O relatório será salvo em formato JSON

### Analisar Relatório

Para analisar um relatório existente:

1. Escolha `4. Analisar Relatório` no menu principal
2. Informe o caminho do arquivo de relatório
3. Veja as estatísticas formatadas:
   - Informações do jogo (vencedor, turnos, tempo)
   - Estatísticas gerais (eventos por tipo)
   - Estatísticas por jogador (pontuação, puzzles, turnos)

### Exemplo de Análise de Relatório

```
╔══════════════════════════════════════════════════════════╗
║              ANÁLISE DE RELATÓRIO                        ║
╚══════════════════════════════════════════════════════════╝

=== INFORMAÇÕES DO JOGO ===
Vencedor: João
Turnos totais: 25
Tempo total: 120 segundos

=== ESTATÍSTICAS GERAIS ===
Turnos totais: 25
Total de eventos: 8

Eventos por tipo:
  - EXTRA_TURN: 3
  - SKIP_TURNS: 2
  - RETREAT: 1
  - SWAP_POSITIONS: 2

=== JOGADORES ===

1. João
   Pontuação: 150
   Enigmas: 3 tentativas (2 corretas, 1 errada), 66.67% de acerto
   Turnos bloqueados: 1
   Turnos extras: 2
   Caminho percorrido: 8 salas
   Eventos ativados: 5

2. Bot1
   Pontuação: 80
   Enigmas: 2 tentativas (1 correta, 1 errada), 50.0% de acerto
   Turnos bloqueados: 2
   Turnos extras: 1
   Caminho percorrido: 6 salas
   Eventos ativados: 3
```

## 📸 Screenshots ASCII de Exemplos de Jogada

### Tela de Boas-Vindas

```
╔══════════════════════════════════════════════════════════╗
║                                                          ║
║              🎮 LABIRINTO DA GLÓRIA 🎮                  ║
║                                                          ║
║         Um jogo de aventura e estratégia                ║
║                                                          ║
╚══════════════════════════════════════════════════════════╝
```

### Estado do Jogo Durante Partida

```
╔══════════════════════════════════════════════════════════╗
║                    ESTADO DO JOGO                       ║
╚══════════════════════════════════════════════════════════╝

Jogador: João | Pontuação: 50 | Saúde: 100/100 | Turnos extras: 1

--- Turno de João ---
Localização atual: Sala do Enigma (ID: 5)
Você está em uma sala misteriosa com símbolos antigos nas paredes.

Corredores disponíveis para: Sala Norte (ID: 3), Sala Leste (ID: 6)

Puzzle disponível: Enigma dos Símbolos

Pontuação: 50
Saúde: 100/100
Turnos extras: 1
Inventário: Chave Dourada, Poção de Cura

=== MENU DE AÇÕES ===
1. Mover para outra sala
2. Resolver puzzle
3. Ativar alavanca
4. Ver inventário
5. Ver histórico
0. Passar turno

Escolha uma ação: 2

╔══════════════════════════════════════════════════════════╗
║                      PUZZLE                              ║
╚══════════════════════════════════════════════════════════╝

Nome: Enigma dos Símbolos
Descrição: Decifre o padrão dos símbolos antigos.

Pergunta: Qual é o próximo símbolo na sequência: ⚡ → 🔥 → 💧 → ?

Dica disponível: Os elementos seguem um ciclo natural.

Digite sua resposta: 🌍

Resposta correta! Você ganhou 30 pontos!
```

### Tela de Vitória

```
╔══════════════════════════════════════════════════════════╗
║                                                          ║
║                    🏆 VITÓRIA! 🏆                       ║
║                                                          ║
╚══════════════════════════════════════════════════════════╝

Parabéns, João!
Você foi o primeiro a chegar à sala central!

Pontuação final: 150
Tempo de jogo: 120 segundos

╔══════════════════════════════════════════════════════════╗
║                  CLASSIFICAÇÃO FINAL                     ║
╚══════════════════════════════════════════════════════════╝

1. 🥇 João - 150 pontos
2. 🥈 Bot1 - 80 pontos
3. 🥉 Bot2 - 60 pontos

Deseja gerar um relatório do jogo? (s/n): s
Caminho do ficheiro de relatório: reports/game_report.json
Relatório gerado com sucesso: reports/game_report.json
```

### Logs de Eventos

```
╔══════════════════════════════════════════════════════════╗
║                    LOGS DE EVENTOS                      ║
╚══════════════════════════════════════════════════════════╝

[Turno 5] João moveu-se para Sala Norte.
[Turno 5] Evento ativado: Turno Extra - João recebeu 1 turno(s) extra(s).
[Turno 6] Bot1 moveu-se para Sala Leste.
[Turno 6] Bot1 tentou resolver puzzle: Resposta incorreta.
[Turno 7] João moveu-se para Sala Central.
[Turno 7] João chegou à sala central! VITÓRIA!
```

## 🧪 Executar Testes

Para executar os testes automáticos:

```bash
# Compilar os testes
javac -d out -sourcepath src tests/TestRunner.java

# Executar os testes
java -cp out tests.TestRunner
```

Os testes verificam:
- ✅ Estruturas de dados customizadas
- ✅ Carregamento e validação de mapas
- ✅ Funcionamento dos modelos
- ✅ Resolução de puzzles
- ✅ Ativação de alavancas
- ✅ Execução de eventos
- ✅ Verificação de vitória
- ✅ Simulação completa de jogo

## 📝 Créditos e Notas Finais

### Desenvolvido por
**Labirinto da Glória Team**

### Tecnologias Utilizadas
- **Java** (sem bibliotecas externas)
- **JSON** para persistência de dados
- **Estruturas de dados customizadas**

### Características Técnicas
- ✅ Arquitetura modular e extensível
- ✅ Código limpo e bem documentado
- ✅ Testes automáticos abrangentes
- ✅ Sistema de relatórios completo
- ✅ Editor de mapas integrado
- ✅ Interface CLI intuitiva

### Notas de Desenvolvimento
- Todas as estruturas de dados foram implementadas do zero
- O sistema de grafos permite labirintos complexos
- Os bots usam algoritmos de busca para estratégia
- O sistema de eventos é extensível e modular
- Relatórios em JSON permitem análise posterior

### Licença
Este projeto foi desenvolvido para fins académicos.

### Versão
**1.0** - Versão inicial completa

---

**Divirta-se explorando o Labirinto da Glória! 🎮✨**
"# Labirinto-da-Gloria" 
