# MFOR Android

Projeto Android nativo, offline, com `minSdk 26` (Android 8) e `targetSdk 37`
(Android 17). As versões QPR, incluindo QPR2, usam a mesma API do Android 17;
não exigem um target separado.

## Estado do port

Este projeto implementa a interface inicial e a seleção local de um arquivo de
ROM. **Ainda não gera seeds nem patches.** O repositório contém uma
decompilação de `MFOR.py`, mas ela está incompleta e não compila. O launcher
também depende de `Randomizer`, `GUI` e módulos `Fusion_*` que só estão
disponíveis como bytecode `.pyc`. O executável Windows, esse bytecode e
`flips/flips-linux` não podem ser usados diretamente como motor Android. O
botão Gerar explica essa limitação e não cria arquivos de saída fictícios.

O próximo passo do port é reimplementar/adaptar o motor do randomizador e o
tratamento de patches para Android, com testes que comparem resultados com
seeds MFOR conhecidas. Até lá, este projeto é uma estrutura de interface, não
um port funcional do randomizador.

Para compilar, abra `Project Android` no Android Studio com suporte ao Android
Gradle Plugin 9.0.0, JDK 17 ou superior, Gradle 9.1 e Android SDK Platform 37.
O app não declara permissão de Internet e a seleção de ROM usa o seletor de
documentos do Android.
