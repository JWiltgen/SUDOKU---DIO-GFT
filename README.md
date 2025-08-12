
# Sudoku - Bootcamp DIO GFT

![GitHub repo size](https://img.shields.io/github/repo-size/JWiltgen/SUDOKU---DIO-GFT)
![GitHub language count](https://img.shields.io/github/languages/count/JWiltgen/SUDOKU---DIO-GFT)
![GitHub top language](https://img.shields.io/github/languages/top/JWiltgen/SUDOKU---DIO-GFT)
![GitHub last commit](https://img.shields.io/github/last-commit/JWiltgen/SUDOKU---DIO-GFT)

Projeto desenvolvido como desafio do Bootcamp DIO - GFT, com o objetivo de praticar conceitos de Java, orientação a objetos e arquitetura MVC.

## ✨ Proposta

Este projeto consiste em um jogo de Sudoku com interface gráfica, onde o usuário pode jogar, resolver automaticamente, verificar a solução e iniciar novos desafios. O código foi estruturado em pacotes seguindo o padrão MVC (Model-View-Controller), facilitando a manutenção e expansão.

## 📁 Estrutura do Projeto

- `src/model`: Lógica do jogo e validação do tabuleiro
- `src/view`: Interface gráfica (Swing)
- `src/controller`: Controle de eventos e integração entre modelo e visão
- `src/App.java`: Ponto de entrada da aplicação

## 🚀 Funcionalidades

- Interface amigável para jogar Sudoku
- Validação automática da solução
- Resolução automática do tabuleiro
- Geração de novo jogo exemplo
- Código comentado e modularizado

## 🛠️ Tecnologias Utilizadas

- Java 8+
- Swing (interface gráfica)
- Padrão MVC

## 💡 Como Executar

1. Compile o projeto:
	```
	javac -d bin src/model/*.java src/view/*.java src/controller/*.java src/App.java
	```
2. Execute a aplicação:
	```
	java -cp bin App
	```

## 📚 Sobre o Bootcamp

Projeto criado durante o Bootcamp DIO - GFT, com foco em desenvolvimento Java e boas práticas de programação.

---

Sinta-se à vontade para contribuir, sugerir melhorias ou relatar problemas!
