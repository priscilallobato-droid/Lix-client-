# LixClient

Cliente/mod de utilidades para Minecraft Java 1.8.9, usando Minecraft Forge, pensado para PojavLauncher.

## Requisitos
- JDK 8
- Git
- Gradle (o o wrapper adicionado pelo ambiente ForgeGradle)
- Minecraft Forge MDK 1.8.9-11.15.1.2318

## Importante
Este repositório é o código-fonte inicial. Ele ainda precisa ser compilado e testado no PojavLauncher.
O projeto usa a estrutura clássica do Forge 1.8.9 (ForgeGradle 2.1), que depende de repositórios antigos.
Veja `SETUP.md` para montar o ambiente.

## Recursos incluídos nesta base
- HUD: CPS, FPS e ping
- Toggle Sprint
- No Hurt Cam
- GUI de módulos (Right Shift)
- Logo L para identificação visual local
- Preferências para Free Look, TNT Timer, Timber, Block Overlay, Potion Effects,
  Scoreboard, GUI Scale, Titles, Name Tags e Time Changer

Alguns recursos estão registrados como módulos-base/estrutura e ainda precisam de implementação
e testes específicos no Forge 1.8.9. A logo ao lado do nome é desenhada localmente pelo mod;
não altera o nome no servidor nem garante que outros jogadores a vejam.

## Build
Consulte `SETUP.md`.
