# Panda Milk (Fabric 26.3)

Clic derecho con un **cubo vacío** sobre un **panda adulto** → **cubo de leche**.
Igual que una vaca: sin tiempo de espera, las crías no dan leche y en creativo no se gasta el cubo.
Funciona también si solo lo instalas en el servidor.

## Compilar en NixOS

Necesitas JDK 25:

```bash
cd panda-milk
nix shell nixpkgs#jdk25 --command ./gradlew build
```

El mod queda en `build/libs/pandamilk-26.3-fabric-1.0.0.jar`.
Cópialo a la carpeta `mods` de tu instancia 26.3 en PrismLauncher (necesita Fabric API).

## Versiones
- Minecraft 26.3, Fabric Loader 0.19.5, Fabric API 0.161.0+26.3
- Loom `net.fabricmc.fabric-loom` 1.17-SNAPSHOT, Gradle 9.7.1
