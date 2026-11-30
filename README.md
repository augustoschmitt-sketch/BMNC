# Balança-mas-não-cai (Android)

App escolar em **Java + XML + SQLite** com o visual do protótipo (Figma/Bootstrap).

## Como abrir
1. Android Studio → **File > Open** → selecione a pasta `BalancaMasNaoCai`.
2. Aguarde o *Gradle Sync* (precisa de internet na primeira vez).
3. Rode no emulador ou celular (Android 7.0+).

## Login de teste
- E-mail: `teste@email.com.br`
- Senha: `123456`

## Estrutura (app/src/main/java/com/bmnc/balanca)
- `modelo/`  classes de dados (Usuario, Engenheiro, Funcao, Fase, Obra, Linha)
- `dao/`     BancoHelper (cria o SQLite + dados de exemplo) e um Dao por tabela
- `ui/`      Login, Cadastro, Main (barra azul), Home (cartões),
             CrudFragment (base das listas) e um Fragment por módulo
- `util/`    funções auxiliares (hash de senha, datas, toasts)

## Fluxo
Login → Início (cartões: Obras, Engenheiros, Fases, Funções, Usuários)
→ lista do módulo: toque no cartão = editar, 🗑 = excluir, botão + = novo.
