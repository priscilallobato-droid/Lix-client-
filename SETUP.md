# Montar e compilar

1. Instale JDK 8 (Forge 1.8.9/ForgeGradle 2.1 é da geração Java 8).
2. Baixe o **Forge MDK 1.8.9 - 11.15.1.2318** do site oficial do Forge.
3. Extraia o MDK e copie para esta pasta os arquivos de build do MDK (`gradlew`, `gradlew.bat`,
   `gradle/`, `build.gradle` e `gradle.properties`).
4. Mantenha o `src/` deste repositório.
5. No terminal, execute `./gradlew setupDecompWorkspace` e depois `./gradlew build`.
6. O JAR será gerado em `build/libs/`.

No Windows use `gradlew.bat build`. No PojavLauncher, coloque o JAR em `.minecraft/mods`
e selecione o perfil Forge 1.8.9.

## GitHub
Crie um repositório chamado `LixClient`, envie todos os arquivos desta pasta e adicione o MDK
conforme os passos acima. Não envie arquivos de cache (`.gradle/`, `build/`).
