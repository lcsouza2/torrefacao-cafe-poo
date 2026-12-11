# HANDOVER — Trabalho Final de POO: Micro-Torrefação de Café Especial

Este documento transfere todo o contexto de planejamento, requisitos acadêmicos, decisões de arquitetura, progresso atual e método de trabalho para o agente que atuará neste workspace (`/home/lcsouza2/Repos/torrefacao-cafe` ou clone em outro dispositivo via `https://github.com/lcsouza2/torrefacao-cafe-poo`).

---

## 1. Papel do Agente e Preferências do Usuário (LEIA ANTES DE AGIR)

> **REGRA CRÍTICA — SOMENTE COPILOTO / MENTOR:**
> - **NÃO implemente código nem edite arquivos do projeto por conta própria.** O usuário conduz toda a implementação ("parte pesada").
> - Atue exclusivamente como **mentor/copiloto**: explique conceitos de Java sob demanda, oriente um passo por vez, revise o código escrito pelo usuário, ajude a depurar erros de compilação/execução e mostre exemplos pontuais quando útil.
> - **Só crie ou edite arquivos se o usuário pedir explicitamente.**
> - **Perfil técnico**: É a **primeira experiência do usuário com Java** (embora já tenha experiência sólida com programação em outras linguagens). Evite jargões desnecessários de Java sem explicação breve e alerte sobre pegadinhas clássicas (`package`, visibilidade *package-private* vs `public`, nome do arquivo = nome da classe, `.equals()` para `String`, `''` vs `""`, precedência de `.` sobre `+`, `Scanner.nextLine()`, ponto vs vírgula em `double`).
> - **Prazo**: Trabalho **individual**, entrega **hoje (2026-12-11)**. Priorize clareza, entrega funcional completa e aderência total aos critérios de avaliação.
> - **Proibição de gráficos**: **NUNCA** use gráficos Mermaid, fluxogramas visuais ou diagramas de blocos/nós em respostas ou documentos. Use exclusivamente tabelas Markdown, listas sequenciais e passo a passo enumerado.

---

## 2. Estado Atual do Workspace e Progresso Realizado

### 2.1. Ambiente e Repositório

| Item | Estado Atual |
| :--- | :--- |
| **Repositório Git** | Inicializado em `main`, remoto `origin` = `https://github.com/lcsouza2/torrefacao-cafe-poo`. |
| **Java no `pom.xml`** | **Já ajustado** para `<maven.compiler.release>25</maven.compiler.release>`. |
| **Ferramentas no Linux original** | `java` e `javac` **OpenJDK 25.0.5** (sem `mvn` no PATH; compilar via NetBeans ou `javac`/`java`). |
| **Repositório de referência da disciplina** | `/home/lcsouza2/Repos/romenlli-poo` (no computador original; contém `instrucoes.txt`, `mapa-mental.pdf` e o projeto exemplo `PetShop`). |

### Comandos de Compilação e Execução no Terminal (Sem `mvn`)
```bash
# Compilar
mkdir -p target/classes
javac -d target/classes $(find src/main/java -name "*.java")

# Executar (sempre a partir da raiz do projeto)
java -cp target/classes com.torrefacao.TorrefacaoCafe
```

### 2.2. Inventário Atual de Arquivos e Status

| Arquivo | Status | Observações / Pendências |
| :--- | :---: | :--- |
| `pom.xml` | Concluído | Configurado com Java `25` e UTF-8. |
| `conf/settings.txt` | Concluído | Contém `[Default DAO Factory]` na linha 1 e `TXT` na linha 2. |
| `txt_data/produtor.txt` | Concluído | Contém 2 produtores iniciais no formato de 6 linhas por registro (`[Número de registros]`, `2`, `[Registros]`, ...). |
| `src/main/java/com/torrefacao/model/Entidade.java` | Concluído | Interface com `getId()`, `setId(int id)` e `toString()`. |
| `src/main/java/com/torrefacao/model/Produtor.java` | Concluído | `implements Entidade`, 6 atributos `private`, 4 construtores (completo, vazio, só `id`, sem `id`), getters/setters, `getFaixaAltitude()`, `toString()` com Text Block e `toStringList()` para serialização em `.txt`. |
| `src/main/java/com/torrefacao/exception/PersistenciaException.java` | Concluído | `extends RuntimeException` com sobrecarga de construtores `(String message)` e `(String message, Throwable cause)`. |
| `src/main/java/com/torrefacao/exception/ConfiguracaoInvalidaException.java` | Concluído | `extends PersistenciaException` com construtores `(String message)` e `(String message, Throwable cause)`. |
| `src/main/java/com/torrefacao/util/TipoPersistencia.java` | Concluído | `public enum TipoPersistencia { SQLITE, TXT, POSTGRESQL }`. |
| `src/main/java/com/torrefacao/util/UtilArquivoTxt.java` | Concluído | Possui `lerTodasLinhas`, `lerBlocoLabel` (comparando `[" + label + "]` e ignorando linhas vazias) e `escreverTodasLinhas(String path, List<String> conteudo)` em UTF-8. |
| `src/main/java/com/torrefacao/util/ConfigAplicacao.java` | Concluído (incremental) | Classe utilitária `static` com carregamento *lazy* em `getTipoPersistencia()` (validando bloco vazio e `IllegalArgumentException` com `ConfiguracaoInvalidaException`) e `getCaminhoDadosProdutor()`. Novos caminhos de `.txt` serão adicionados conforme cada entidade for implementada. |
| `src/main/java/com/torrefacao/model/dao/ProdutorDao.java` | Concluído | Interface DAO individual (sem Generics) com `getLista()`, `buscar(Entidade)`, `inserir(Produtor)`, `alterar(Produtor)` e `excluir(Entidade)`. |
| `src/main/java/com/torrefacao/model/dao/DaoFactory.java` | Concluído (incremental) | Classe abstrata com `getDefaultDaoFactory()`, `getDaoFactory(TipoPersistencia)` (decisão do aluno: enum tipado no lugar de códigos numéricos) e método abstrato `getProdutorDao()`. |
| `src/main/java/com/torrefacao/model/dao/txtfile/TxtFileDaoFactory.java` | Concluído (incremental) | Subclasse concreta de `DaoFactory` implementando `getProdutorDao()`. |
| `src/main/java/com/torrefacao/model/dao/txtfile/TxtFileProdutorDao.java` | Concluído | Implementação completa de `ProdutorDao` (`getLista`, `buscar`, `inserir` com `maior + 1`, `alterar` retornando `false` se ID inexistente, `excluir` usando `subList(i, i + 6).clear()`) e helpers `montarProdutor`, `getConteudoRegistros` e `salvarRegistros`. Compilando sem erros. |
| `src/main/java/com/torrefacao/TorrefacaoCafe.java` | Teste temporário | `main` atualmente imprimindo `ConfigAplicacao.getTipoPersistencia()`. Pronto para receber o menu principal no Passo 3. |
| `src/main/java/com/torrefacao/view/ConsoleHelper.java` | **Próximo a criar** | Centraliza `Scanner(System.in)` com leitura segura via `nextLine()` (`lerTexto`, `lerInt`, `lerDouble`, `lerBoolean`). |
| `src/main/java/com/torrefacao/view/MenuProdutorView.java` | **Próximo a criar** | Menu console CRUD de `Produtor` usando apenas `DaoFactory.getDefaultDaoFactory().getProdutorDao()` (baixo acoplamento, sem importar `txtfile`). |

---

## 3. Requisitos Obrigatórios do Trabalho e Critérios de Pontuação

Extraídos de `instrucoes.txt` e `mapa-mental.pdf` da disciplina:

| Critério | Pontos | Exigência Obrigatória |
| :--- | :---: | :--- |
| **Classes de entidade** | 20 | Modelo ER com no mínimo 4 entidades e 3 relacionamentos (definido: **5 entidades e 4 relacionamentos**). Todas implementam a interface `Entidade` com encapsulamento rigoroso (`private`), 4 construtores (vazio, só `id`, sem `id`, completo) e getters/setters. |
| **Interfaces e classes DAO** | 40 | Estrutura **idêntica ao mapa mental**: interfaces DAO individuais (**sem Generics**), classe abstrata `DaoFactory` com `getDaoFactory(int)` e `getDefaultDaoFactory()` lendo arquivo externo em `conf/`, subclasse `TxtFileDaoFactory` e implementações `TxtFile*Dao` gravando em `txt_data/*.txt`. |
| **Interface com o usuário e testes** | 25 | Interface em **console** (decisão fechada) testando **listagem, busca, inserção, alteração e exclusão** de todas as entidades, com dados persistidos nos arquivos `.txt` e **baixo acoplamento** (camada de interface não pode importar `TxtFile*`). |
| **Apresentação do projeto** | 5 | Projeto claro, explicado pelo aluno e rodando no NetBeans IDE. |
| **Entrega final** | — | Arquivo `.zip` nomeado com o nome do aluno, contendo o projeto NetBeans funcional (lembrar de **excluir** `target/`, `.git/` e este `HANDOVER.md` do `.zip`). |

---

## 4. Decisões Fechadas de Domínio e Arquitetura

- **Tema**: Micro-Torrefações de Café Especial
- **Pacote base**: `com.torrefacao`
- **Interface**: Console interativo
- **Versão Java**: 25
- **Configuração externa + classe estática tipada (decisão fechada)**:
  - Arquivo externo `conf/settings.txt` com `[Default DAO Factory]` / `TXT`.
  - Enum limpo `TipoPersistencia` (`SQLITE`, `TXT`, `POSTGRESQL`, sem códigos numéricos embutidos no enum).
  - Classe utilitária `ConfigAplicacao` em `com.torrefacao.util` com getters `static` e carregamento *lazy* em `getTipoPersistencia()`, convertendo via `TipoPersistencia.valueOf(...)` e centralizando os caminhos dos arquivos em `txt_data/` (adicionados passo a passo conforme cada entidade entra).
  - `DaoFactory` utiliza `getDaoFactory(TipoPersistencia tipoPersistencia)` (decisão explícita do aluno em favor de *type-safety* e expansibilidade com `enum` em vez de constantes numéricas `1/2/3`) e `getDefaultDaoFactory()` delegando para `getDaoFactory(ConfigAplicacao.getTipoPersistencia())`.
- **Tratamento de exceções (decisão fechada)**:
  - Pacote `com.torrefacao.exception` com `PersistenciaException extends RuntimeException` e subclasse `ConfiguracaoInvalidaException extends PersistenciaException` (*unchecked*, ambas com construtores `(String message)` e `(String message, Throwable cause)`), sem alterar as assinaturas das interfaces DAO do mapa mental.

### 4.1. Entidades (5), Atributos e Regras de Negócio

| Entidade | Papel | Atributos (`private`) | Regras de Negócio (Métodos Calculados) |
| :--- | :--- | :--- | :--- |
| `Produtor` *(feita)* | Fazenda/produtor fornecedor de café verde | `id` (`int`), `nome` (`String`), `regiao` (`String`), `telefone` (`String`), `altitudeMetros` (`int`), `possuiCertificacao` (`boolean`) | `getFaixaAltitude()`: `>= 1200` "Alta Montanha", `>= 900` "Média Altitude", `< 900` "Baixa Altitude" |
| `Variedade` | Cultivar botânica do café | `id` (`int`), `nome` (`String`), `especieBotanica` (`String`), `notasTipicas` (`String`) | `toString()` formatado |
| `LoteGrao` | Lote de grãos crus em estoque | `id` (`int`), `codigoLote` (`String`), `produtor` (`Produtor`), `variedade` (`Variedade`), `processo` (`String`), `safra` (`String`), `umidadeVerdePercentual` (`double`), `pesoEstoqueKg` (`double`), `precoPorKg` (`double`) | `getValorTotalEstoque()` (`pesoEstoqueKg * precoPorKg`); `isUmidadeIdeal()` (`10.0 <= umidade <= 12.0`) |
| `Torra` | Batelada de torra executada | `id` (`int`), `codigoTorra` (`String`), `loteGrao` (`LoteGrao`), `dataTorra` (`LocalDate`), `perfilTorra` (`String`), `pesoVerdeKg` (`double`), `pesoTorradoKg` (`double`), `tempoTotalSegundos` (`int`), `tempoPrimeiroCrackSegundos` (`int`), `temperaturaFinalC` (`double`) | `getPerdaMassaPercentual()` (`((pesoVerde - pesoTorrado) / pesoVerde) * 100`); `getPercentualDesenvolvimento()` (DTR: `((tempoTotal - tempo1oCrack) / (double) tempoTotal) * 100`); `getDiasAposTorra()`; `getStatusDegasificacao()` (`< 3` dias "Em degasificação", `3..30` "Janela ideal", `> 30` "Aroma reduzido") |
| `AvaliacaoSensorial` | Feedback de prova (*cupping*) **apenas por notas numéricas, sem comentários de texto** | `id` (`int`), `torra` (`Torra`), `dataAvaliacao` (`LocalDate`), `notaAroma` (`double`, 0–10), `notaAcidez` (`double`, 0–10), `notaDocura` (`double`, 0–10), `notaCorpo` (`double`, 0–10), `notaFinalizacao` (`double`, 0–10), `notaEquilibrio` (`double`, 0–10), `quantidadeDefeitos` (`int`) | `getPontuacaoFinal()` (`Math.max(0.0, Math.min(100.0, 40.0 + soma das 6 notas - quantidadeDefeitos * 2.0))`); `getClassificacaoSca()` (`>= 90` Excepcional, `>= 85` Excelente, `>= 80` Especial, `< 80` Comercial); `isAprovadaParaVenda()` (`getPontuacaoFinal() >= 80.0 && quantidadeDefeitos == 0`) |

### 4.2. Relacionamentos (4)

| # | Relacionamento | Cardinalidade | Atributo POO | Valor Salvo no `.txt` |
| :---: | :--- | :---: | :--- | :--- |
| 1 | `Produtor` fornece `LoteGrao` | `1 : N` | `LoteGrao.produtor` | `produtor.getId()` |
| 2 | `Variedade` classifica `LoteGrao` | `1 : N` | `LoteGrao.variedade` | `variedade.getId()` |
| 3 | `LoteGrao` origina `Torra` | `1 : N` | `Torra.loteGrao` | `loteGrao.getId()` |
| 4 | `Torra` recebe `AvaliacaoSensorial` | `1 : N` | `AvaliacaoSensorial.torra` | `torra.getId()` |

### 4.3. Pacotes Planejados (`src/main/java/com/torrefacao/`)

| Pacote | Classes / Interfaces |
| :--- | :--- |
| `com.torrefacao` | `TorrefacaoCafe` (`main`) |
| `com.torrefacao.exception` | `PersistenciaException` *(criada)*, `ConfiguracaoInvalidaException` *(criada)* |
| `com.torrefacao.util` | `TipoPersistencia` *(criada)*, `UtilArquivoTxt` *(concluída)*, `ConfigAplicacao` *(concluída, incremental)* |
| `com.torrefacao.model` | `Entidade` *(criada)*, `Produtor` *(criada)*, `Variedade`, `LoteGrao`, `Torra`, `AvaliacaoSensorial` |
| `com.torrefacao.model.dao` | `DaoFactory` *(criada, incremental)*, `ProdutorDao` *(criada)*, `VariedadeDao`, `LoteGraoDao`, `TorraDao`, `AvaliacaoSensorialDao` |
| `com.torrefacao.model.dao.txtfile` | `TxtFileDaoFactory` *(criada, incremental)*, `TxtFileProdutorDao` *(criada)*, `TxtFileVariedadeDao`, `TxtFileLoteGraoDao`, `TxtFileTorraDao`, `TxtFileAvaliacaoSensorialDao` |
| `com.torrefacao.view` | `ConsoleHelper` *(próxima)*, `MenuProdutorView` *(próxima)*, `MenuVariedadeView`, `MenuLoteGraoView`, `MenuTorraView`, `MenuAvaliacaoSensorialView`, `RelatorioTorrefacaoView` (bônus opcional) |

### 4.4. Contratos Obrigatórios de POO e DAO

1. **Interface `Entidade`** *(já implementada)*:
   ```java
   public interface Entidade {
       public int getId();
       public void setId(int id);
       public String toString();
   }
   ```
2. **Assinatura padrão de cada interface DAO** (exemplo `ProdutorDao`, sem Generics; `buscar` e `excluir` recebem `Entidade` conforme o mapa mental):
   ```java
   public interface ProdutorDao {
       ArrayList<Produtor> getLista();
       Produtor buscar(Entidade produtor);
       boolean inserir(Produtor produtor);
       boolean alterar(Produtor produtor);
       boolean excluir(Entidade produtor);
   }
   ```
3. **Classe abstrata `DaoFactory`** *(criada, incremental)*:
   - `public static DaoFactory getDaoFactory(TipoPersistencia tipoPersistencia)` com `switch` retornando `new TxtFileDaoFactory()` no caso `TXT`.
   - `public static DaoFactory getDefaultDaoFactory()` delegando para `getDaoFactory(ConfigAplicacao.getTipoPersistencia())`.
   - 5 métodos abstratos (adicionados incrementalmente): `getProdutorDao()` *(feito)*, `getVariedadeDao()`, `getLoteGraoDao()`, `getTorraDao()`, `getAvaliacaoSensorialDao()`.
4. **Melhorias das "Críticas" do Mapa Mental**:
   - Constantes e caminhos centralizados em `ConfigAplicacao`;
   - Leitura/escrita UTF-8 centralizada em `UtilArquivoTxt` lançando `PersistenciaException`, **sem usar `JOptionPane`** na camada DAO;
   - Em `inserir(...)`, calcular novo ID como `maiorId + 1` (evita colisão após exclusão);
   - Em `alterar(...)`, retornar imediatamente `true` ao salvar o ID encontrado e retornar `false` se o ID não existir;
   - Em `buscar(Entidade)`, retornar `null` se o ID não for encontrado;
   - Em `TxtFileLoteGraoDao`, `TxtFileTorraDao` e `TxtFileAvaliacaoSensorialDao`, reconstruir referências via `DaoFactory.getDefaultDaoFactory().get<X>Dao().buscar(new <X>(id))`.

### 4.5. Formato dos Arquivos em `conf/` e `txt_data/`

Formato padrão de `conf/settings.txt`:
```text
[Default DAO Factory]
TXT
```

Formato padrão de cada `txt_data/*.txt`:
```text
[Número de registros]
<N>
[Registros]
<campo 1>
<campo 2>
...
```

| Arquivo | Linhas/Registro | Ordem Exata dos Campos (1 por linha) |
| :--- | :---: | :--- |
| `txt_data/produtor.txt` *(criado)* | 6 | `id`, `nome`, `regiao`, `telefone`, `altitudeMetros`, `possuiCertificacao` |
| `txt_data/variedade.txt` | 4 | `id`, `nome`, `especieBotanica`, `notasTipicas` |
| `txt_data/lote_grao.txt` | 9 | `id`, `codigoLote`, `idProdutor`, `idVariedade`, `processo`, `safra`, `umidadeVerdePercentual`, `pesoEstoqueKg`, `precoPorKg` |
| `txt_data/torra.txt` | 10 | `id`, `codigoTorra`, `idLoteGrao`, `dataTorra` (`yyyy-MM-dd`), `perfilTorra`, `pesoVerdeKg`, `pesoTorradoKg`, `tempoTotalSegundos`, `tempoPrimeiroCrackSegundos`, `temperaturaFinalC` |
| `txt_data/avaliacao_sensorial.txt` | 10 | `id`, `idTorra`, `dataAvaliacao` (`yyyy-MM-dd`), `notaAroma`, `notaAcidez`, `notaDocura`, `notaCorpo`, `notaFinalizacao`, `notaEquilibrio`, `quantidadeDefeitos` |

---

## 5. Roteiro de Execução Guiada (Método Vertical)

1. **`[x]` Passo 0 — Setup e utilitários**: **Concluído!**
   - `[x]` Ajustar `pom.xml` para Java `25`.
   - `[x]` Criar `conf/settings.txt` e `txt_data/produtor.txt`.
   - `[x]` Criar `PersistenciaException`, `ConfiguracaoInvalidaException` e `TipoPersistencia`.
   - `[x]` Finalizar `UtilArquivoTxt` (`lerTodasLinhas`, `lerBlocoLabel`, `escreverTodasLinhas`).
   - `[x]` Criar `ConfigAplicacao` (`static` + *lazy* em `getTipoPersistencia()` + `getCaminhoDadosProdutor()`).
2. **`[x]` Passo 1 — Modelo mínimo**: `Entidade` e `Produtor` (4 construtores, getters/setters, `getFaixaAltitude()`, `toString()`, `toStringList()`). **Concluído!**
3. **`[x]` Passo 2 — DAO de 1 entidade**: `ProdutorDao`, `DaoFactory` (com `getProdutorDao()`), `TxtFileDaoFactory` e `TxtFileProdutorDao`. **Concluído e compilando sem erros!**
4. **`[ ]` Passo 3 — Console funcionando (1º marco!)**: *(PRÓXIMA ETAPA)* Criar `ConsoleHelper` (usando `nextLine()` + parse seguro + `.replace(",", ".")` em `double`), `MenuProdutorView` e conectar em `TorrefacaoCafe.java`. Compilar e testar CRUD completo de `Produtor` persistindo em `txt_data/produtor.txt`.
5. **`[ ]` Passo 4 — Segunda entidade simples (`Variedade`)**: Criar `Variedade`, `VariedadeDao`, adicionar em `DaoFactory`/`TxtFileDaoFactory`, criar `TxtFileVariedadeDao`, `MenuVariedadeView` e `txt_data/variedade.txt`.
6. **`[ ]` Passo 5 — Relacionamentos (`LoteGrao`)**: Criar `LoteGrao` (referenciando `Produtor` e `Variedade`), DAO, `TxtFileLoteGraoDao` (gravando/reidratando IDs via `DaoFactory`), `MenuLoteGraoView` e `txt_data/lote_grao.txt`.
7. **`[ ]` Passo 6 — Datas e métricas de torra (`Torra`)**: Criar `Torra` (referenciando `LoteGrao`, usando `LocalDate` `yyyy-MM-dd`, perda de massa, DTR e degasificação), DAO, `TxtFileTorraDao`, `MenuTorraView` e `txt_data/torra.txt`.
8. **`[ ]` Passo 7 — Feedback numérico (`AvaliacaoSensorial`)**: Criar `AvaliacaoSensorial` (referenciando `Torra`, 6 notas 0–10 + defeitos + nota SCA e aprovação), DAO, `TxtFileAvaliacaoSensorialDao`, `MenuAvaliacaoSensorialView` e `txt_data/avaliacao_sensorial.txt`.
9. **`[ ]` Passo 8 — Acabamento e entrega**:
   - Validar integridade referencial na exclusão (impedir excluir `Produtor`/`Variedade` usados em `LoteGrao`, `LoteGrao` usado em `Torra`, `Torra` usada em `AvaliacaoSensorial`).
   - Bônus rápido (se sobrar tempo): `RelatorioTorrefacaoView`.
   - Confirmar baixo acoplamento (`view` e `TorrefacaoCafe` não importam `txtfile`).
   - Testar abertura, Clean and Build e Run no NetBeans IDE.
   - Escrever `README.md` curto de apoio à apresentação.
   - Gerar `.zip` final nomeado com o nome do aluno, excluindo `target/`, `.git/` e `HANDOVER.md`.

---

## 6. Próxima Ação Imediata para o Novo Agente

Ao retomar a sessão:
1. Confirme brevemente ao usuário que leu o `HANDOVER.md` e que vai atuar **estritamente como copiloto/mentor (sem escrever ou editar código sem pedido explícito)** — respeitando a preferência do usuário de avançar **passo a passo** (adicionando caminhos em `ConfigAplicacao` e métodos em `DaoFactory` apenas quando cada entidade entrar).
2. Retome exatamente do **Passo 3 — Console funcionando (1º marco!)**:
   - Oriente a criação de `ConsoleHelper.java` em `com.torrefacao.view` (único `Scanner(System.in)`, sempre usando `nextLine()` + parse seguro com loop até entrada válida e `.replace(",", ".")` para `double`);
   - Oriente a criação de `MenuProdutorView.java` em `com.torrefacao.view` (menu com Listar, Buscar por ID, Inserir, Alterar, Excluir, usando exclusivamente `DaoFactory.getDefaultDaoFactory().getProdutorDao()` sem importar `txtfile`);
   - Conecte no menu principal em `TorrefacaoCafe.java`, compile e teste o CRUD completo de `Produtor` persistindo em `txt_data/produtor.txt`;
   - Em seguida, avance pelos **Passos 4 a 8** (`Variedade`, `LoteGrao`, `Torra`, `AvaliacaoSensorial`, integridade referencial na exclusão, validação no NetBeans e geração do `.zip` final).
