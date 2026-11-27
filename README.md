# NotRenderBlocks

Client-side terrain rendering controls for Minecraft 26.2 with Fabric.

![NotRenderBlocks icon](assets/NotRenderBlocks-icon.png)

NotRenderBlocks keeps a configurable render radius around the player. Mining blocks adds temporary radius, and moving gradually consumes that bonus. The mod also provides surface-depth culling with Minecraft's vanilla block renderer.

## Features

- A render radius that grows when you mine and shrinks as you move.
- Configurable base radius, mining bonus per block, maximum bonus, and surface depth.
- A Sodium 0.9.2 integration for the dynamic radius.
- A vanilla-renderer option to skip models for deeply buried solid blocks.
- Client-side only; player and mob rendering stays separate.
- Press **K** to toggle the mod. Rebind it under **Options > Controls > Key Binds**.

## Compatibility

- Minecraft 26.2
- Fabric Loader 0.19.3 or newer and a compatible Fabric API
- Java 25
- Sodium 0.9.2 was used to validate the Sodium integration. Other versions are not guaranteed.

Surface-depth culling uses Minecraft's vanilla block renderer and may not apply while Sodium handles chunk rendering. The effective radius is also limited by loaded chunks and the render-distance setting. Performance varies by world and hardware.

## Build

On Windows, run:

```powershell
./gradlew.bat build
```

The release JAR is written to `outputs/NotRenderBlocks-1.0.0-mc26.2-fabric.jar`.

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE).

---

## Português

Mod Fabric somente para o cliente, para controlar a renderização do terreno no Minecraft 26.2. O raio aumenta ao minerar e diminui conforme você se move. Inclui integração do raio dinâmico com Sodium 0.9.2 e culling de profundidade pelo renderizador vanilla.

Use **K** para ativar/desativar; a tecla pode ser alterada em **Opções > Controles > Teclas**. Consulte [LICENSE](LICENSE) para a licença MIT.
