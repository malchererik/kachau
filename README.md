# Projeto Kachau (M3)

Aplicativo Android de comércio eletrônico (focado em eletrônicos) desenvolvido para a avaliação M3 da disciplina de Programação para Dispositivos Móveis.

## O que o app faz
O Kachau permite que o usuário navegue por uma loja de produtos de tecnologia, veja detalhes, adicione ao carrinho e gerencie seu perfil.

### Principais Funcionalidades
* **Login e Cadastro:** O usuário pode criar conta e entrar. Os dados são salvos na nuvem (Firebase) e também localmente no celular (SQLite).
* **Home:** Mostra os produtos vindos de uma API, com destaque para ofertas e listagem geral.
* **Carrinho:** É possível adicionar itens e finalizar a compra (simulação).
* **Perfil:** O app lembra quem está logado (Sessão) e permite sair da conta.

## Tecnologias Usadas
O projeto segue os requisitos do documento M3:

* **Linguagem:** Kotlin
* **Interface:** Jetpack Compose
* **Navegação:** Navigation Compose (Single Activity)
* **Banco de Dados Local:** Room (SQLite) para salvar usuários.
* **Banco de Dados Nuvem:** Firebase Authentication para login.
* **API:** Retrofit consumindo a FakeStoreAPI.
* **Imagens:** Biblioteca Coil.
* **Arquitetura:** Uso de ViewModel e separação em camadas (Data, Model, UI).

## Requisitos da M3 Atendidos
- [x] Arquitetura Single-Activity
- [x] Camadas (UI, Data, Model)
- [x] ViewModel e StateFlow
- [x] Navegação com Jetpack Navigation
- [x] Integração com SQLite (Room)
- [x] Integração com Firebase Auth

## Como rodar
1. Clone o repositório.
2. Abra no Android Studio.
3. Aguarde o download das dependências (Gradle).
4. Dê o Play (Shift+F10).

**Nota:** O arquivo `google-services.json` já está incluído para a conexão com o Firebase funcionar.

---
**Aluno:** [Erik Malcher e Vitor cardorin]