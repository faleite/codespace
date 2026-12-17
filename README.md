# 💻 Exercícios de Programação: Java & Python

Repositório dedicado aos meus estudos, prática de lógica de programação e resolução de exercícios em **Java** e **Python**, utilizando o **GitHub Codespaces** como ambiente de desenvolvimento na nuvem.

---

## 🚀 Como usar este repositório (GitHub Codespaces)

Este projeto já está configurado com um ambiente leve (`.devcontainer/devcontainer.json`) contendo o **Java 21**, **Python 3.12** e as extensões necessárias para o VS Code.

### 1. Abrir o ambiente
1. Na página principal deste repositório, clica no botão verde **`<> Code`**.
2. Seleciona o separador **`Codespaces`**.
3. Clica em **`Create codespace on main`** (ou abre o teu Codespace já existente para não criar máquinas duplicadas).

### 2. Executar os exercícios
* **Pelo botão Play (Mais rápido):** Abre qualquer ficheiro `.java` ou `.py` e clica no ícone de **Play (Run Code)** no canto superior direito do editor.
* **Pelo Terminal:**
  * **Java:** `java caminho/para/Exercicio.java`
  * **Python:** `python3 caminho/para/exercicio.py`

### 3. Guardar o progresso no GitHub
Sempre que terminares uma sessão de estudos, envia os novos ficheiros para o repositório através do terminal:
```bash
git add .
git commit -m "Adiciona resolucao do exercicio X"
git push
```

---

## 📁 Estrutura de Pastas

```text
├── .devcontainer/   # Configuração automática do Codespace (Java 21 + Python 3.12)
├── java/            # Exercícios resolvidos em Java
├── python/          # Exercícios resolvidos em Python
└── .gitignore       # Ignora ficheiros compilados (.class, __pycache__, etc.)
```

---

## 💡 Boas Práticas Adotadas
* **Economia de recursos:** Reutilização de um único Codespace para todo o repositório.
* **Repositório limpo:** Binários compilados são ignorados automaticamente pelo `.gitignore`.
* **Java simplificado:** Os ficheiros `.java` de exercícios isolados não utilizam declaração de `package` para facilitar a execução direta.


## Dicas Extras de Economia e Organização

* Usa apenas 1 Codespace para o repositório inteiro: Não cries um Codespace novo para cada exercício. Organiza o repositório por pastas (ex: /java/exercicio01, /python/exercicio01) e reutiliza sempre o mesmo Codespace.
* Atenção ao tempo de inatividade: Nas definições do GitHub (Settings > Codespaces), reduz o Default idle timeout para 15 ou 30 minutos. Assim, se fechares o separador do browser e te esqueceres, a máquina desliga-se sozinha e poupa as tuas horas gratuitas (60 horas/mês).
* Apaga o Codespace se fizeres uma pausa longa: Como o teu código está salvo no repositório via git push, podes apagar o Codespace se fores ficar semanas sem estudar (para não consumir armazenamento parado) e recriá-lo num minuto quando voltares.
* *Dica para Java: Para exercícios soltos, evita usar package na primeira linha dos ficheiros .java, pois isso facilita a execução direta pelo botão Play do Code Runner sem dar erros de caminho.*

## Estrutura de Pastas Sugerida

```
codespace/
├── .devcontainer/
│   └── devcontainer.json       <-- A configuração leve que fizemos
├── java/
│   ├── 01-logica-basica/
│   │   └── Exercicio01.java
│   └── 02-orientacao-objetos/
│       └── ContaBancaria.java
├── python/
│   ├── 01-logica-basica/
│   │   └── exercicio01.py
│   └── 02-estruturas-dados/
│       └── listas.py
├── .gitignore                  <-- Evita enviar lixo compilado
└── README.md                   <-- Apontamentos ou índice do teu progresso
```

## 📊 Tabela de Progresso (exemplo)

*Legenda de estado: ✅ Concluído | 🚧 Em progresso | ⬜ Pendente*

| # | Tema / Exercício | Dificuldade | Java | Python | Notas / Conceitos |
| :---: | :--- | :---: | :---: | :---: | :--- |
| 01 | Olá Mundo & Variáveis | Fácil | ✅ | ✅ | Entrada e saída de dados (`Scanner` / `input`) |
| 02 | Estruturas Condicionais | Fácil | 🚧 | ✅ | `if`, `else`, `switch` / `match` |
| 03 | Laços de Repetição | Fácil | ⬜ | ⬜ | `for`, `while` |
| 04 | Arrays e Listas | Médio | ⬜ | ⬜ | Manipulação de coleções |
| 05 | Funções e Métodos | Médio | ⬜ | ⬜ | Parâmetros e retorno |
| 06 | Programação Orientada a Objetos | Difícil | ⬜ | ⬜ | Classes, objetos e encapsulamento |
