**English** · [Русский](README.ru.md)

# Lumine Leaf Support

A small Fabric mod that lets builders use leaves to support lanterns and decorative coral.

[![CI](https://github.com/ari3lYT/lumine-leaf-support/actions/workflows/ci.yml/badge.svg)](https://github.com/ari3lYT/lumine-leaf-support/actions/workflows/ci.yml) · [MIT](LICENSE)

## Behavior

- Place lanterns on top of leaves or hang them underneath.
- Attach coral plants and fans to leaves, including wall fans on the sides.
- Vanilla support checks still apply to other blocks. Coral retains its normal water requirements.

## Quick start

**Minecraft Java 26.3 · Fabric Loader 0.19.5+ · Java 25**

Run `./gradlew build` and put `build/libs/lumine-leaf-support-1.1.0.jar` in the server's `mods/` directory. The mod also loads on a Fabric client for local worlds. The build needs no Fabric API or resource pack.

Server-side fixtures covered oak and cherry leaves, floor and wall placement, live and dead coral, water conditions and removal of the supporting block. Versions other than 26.3 and Bedrock clients are unverified.
