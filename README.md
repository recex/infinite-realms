# INFINITE REALMS

RPG de fantasia para Minecraft **Forge 1.20.1** (Java 17): magias, espadas lendárias, armaduras, auras, chefes e 11 dimensões, com progressão de **Comum** até **Supremo Divino**.

> **Estado: em desenvolvimento por etapas.** Este README diz o que existe de verdade. Nada é marcado como pronto sem teste.

## Etapas

| # | Etapa | Estado |
|---|-------|--------|
| 1 | Fundação: build, 8 raridades, catálogo completo (28 magias, 34 espadas, 11 auras, 8 chefes, 11 dimensões, armaduras), testes de fidelidade e de cor | **feita e testada** |
| 2 | Progressão: nível, XP, spins, salvo no jogador, comandos `/ir` | **feita e testada** (lógica e NBT); comandos só compilados |
| 3 | Motor de magias jogáveis: cast, recarga, dano, efeitos (começando pelas 5 comuns) | pendente |
| 4 | Espadas e armaduras (itens, modelos, habilidades) | pendente |
| 5 | Auras | pendente |
| 6 | Chefes | pendente |
| 7 | Dimensões e portais | pendente |
| 8 | Interface (menus de magias, espadas, status, spins...) | pendente |
| 9 | Documentação final e balanceamento | pendente |

## Etapa 2: progressão

- **Curva de XP** (nível 1 a 100), spins por nível (+2 de bônus a cada 10 níveis), 3 spins iniciais.
- **Sorteio por raridade:** cada magia fica mais rara a cada degrau (Comum ~12% por spin, Supremo Divino ~0,024%). Um teste pegou uma inversão no meu primeiro desenho (uma magia Celestial saía tão fácil quanto uma Mítica) e o sorteio foi corrigido. Repetida vira XP.
- **Salvo no jogador** (NBT persistente), sobrevive a morte e a relogar. Dado corrompido, antigo ou com magia removida não quebra o carregamento.
- **Comandos:** `/ir info`, `/ir spin`, `/ir equip <magia>` (todos); `/ir xp`, `/ir spins`, `/ir unlock`, `/ir reset` (operador).
- **Honestidade:** a lógica e a gravação NBT têm teste automático (48 testes no total). Os **comandos só foram compilados**, não rodados no Minecraft. Magias Supremo Divino praticamente não saem de spin (1 em ~2.000): devem vir de chefes e missões, que ainda não existem.

## O que a etapa 1 entrega (e o que NÃO entrega)

**Existe e é verificado por 27 testes:**
- As 8 raridades com cor, nível de poder, multiplicador de dano, nível exigido, requisito e densidade de partículas própria.
- O catálogo de dados, com os nomes exatos e a ordem do documento: 28 magias (163 ataques no total), 34 espadas, 11 auras, 8 chefes, 11 dimensões, 7 conjuntos de armadura.
- A regra de cores como dado e como teste: **Tempo só verde**, **Nuclear só amarelo/dourado/branco**, medido por matiz (HSV). Os testes foram sabotados de propósito (amarelo no Tempo, verde no Nuclear, ataque renomeado, removido, ordem trocada) e cada sabotagem foi pega.
- O mod carrega no Forge 1.20.1 e registra a configuração.

**NÃO existe ainda (é só dado, sem comportamento em jogo):** itens, habilidades executáveis, entidades, modelos 3D, texturas, animações, sons, partículas, auras visíveis, chefes, dimensões, portais, interface, receitas e estruturas. Isso vem nas próximas etapas.

## Lacunas do documento (decisões que cabem a você)

- **Catálogo original das espadas:** o documento manda implementar as habilidades "conforme o catálogo original do projeto", que não foi enviado. Cada espada está ligada à magia do mesmo tema; nenhuma habilidade "aprovada" foi inventada.
- **Suprema e passiva** só têm nome onde o documento os dá (Criação, Destruição, Tempo, Nuclear). Nas demais, ficam em aberto.
- **Chefes:** o documento dá os nomes, não a raridade nem a dimensão. O vínculo chefe-dimensão e os títulos são propostas por tema.
- **Requisitos de dimensão e de obtenção** são propostas de progressão (o documento pede, mas não define).
- **Armaduras:** o documento nomeia 7 exemplos; só esses 7 estão registrados.
- O título "Espadas Comuns" lista 10 espadas de temas variados; mantido como escrito.

## Construir

```
./gradlew build      # compila, roda os testes e gera build/libs/infiniterealms-0.1.0.jar
./gradlew runClient  # abre o Minecraft de teste
```

(O repositório ainda não tem o gradle wrapper; copie `gradlew` e `gradle/` do MDK Forge 1.20.1 ou use Gradle 8.8 com JDK 17. Também não tem workflow de CI: o token usado para publicar não tinha permissão `workflow`, então o `build.yml` (JDK 17 + Gradle 8.8) precisa ser adicionado por você.)

## Estrutura

```
com.infiniterealms
  rarity/      Rarity (8 níveis)
  catalog/     Spells, Swords, Auras, Bosses, Dimensions, ArmorSets, Palette
  spell/ sword/ armor/ aura/ boss/ dimension/ progression/ client/ net/    (próximas etapas)
```
