# Sistema de Gerenciamento de Estoque (Java)

Este projeto é uma aplicação simples desenvolvida em **Java puro** com o objetivo de praticar conceitos fundamentais de **desenvolvimento backend**.

O sistema simula um **gerenciamento de estoque**, permitindo cadastrar produtos, registrar movimentações e consultar informações do estoque.

## Funcionalidades

O sistema permite:

- Cadastro de produtos
- Registro de entrada de estoque
- Registro de saída de estoque
- Consulta de quantidade em estoque
- Listagem de produtos
- Listagem de produtos com estoque baixo
- Histórico de movimentações por produto
- Cálculo do valor total em estoque

## Arquitetura do Projeto

O projeto foi estruturado utilizando uma **arquitetura em camadas**, separando responsabilidades:

### Controller
Responsável por intermediar as chamadas da aplicação e encaminhar para a camada de serviço.

### Service
Contém as regras de negócio e validações da aplicação.

### Repository
Simula a camada de persistência utilizando estruturas em memória (`Map` e `List`).

### Models
Representam as entidades do sistema, como:

- `Produto`
- `Movimentacao`
- `TipoMovimentacao`

## Conceitos Praticados

Este projeto foi desenvolvido com foco no aprendizado de:

- Programação Orientada a Objetos (POO)
- Uso de `record`
- Uso de `enum`
- Collections (`List`, `Map`)
- Streams API
- Arquitetura em camadas
- Encapsulamento
- Tratamento de exceções
- Modelagem de domínio

## Tecnologias

- Java

O projeto foi desenvolvido **sem frameworks**, com o objetivo de fortalecer os fundamentos da linguagem antes de avançar para tecnologias como **Spring Boot**.

## Objetivo

Este repositório faz parte do meu processo de aprendizado para atuar como **desenvolvedor backend Java**, praticando a construção de sistemas e organização de código utilizando boas práticas.

Novos projetos e desafios serão adicionados conforme avanço nos estudos.