# Apollo Recycler

[Русский](#русский) · [English](#english)

## Русский

**Apollo Recycler** — мод для Fabric, который расширяет добычу с помощью Just Hammers.

### Возможности

- Автоматическая плавка дропа от Just Hammers.
- Сохранение бонусов Fortune при автоматической плавке.
- Приоритет Silk Touch: при его использовании автоматическая плавка не применяется.
- Дополнительные зачарования: Auto Smelt, Magnet, Extractor (Добытчик), Durability и Greed.
- Настраиваемый HUD; клавиша **H** переключает его отображение.

### Требования

- Minecraft **1.21.8**
- Java **21**
- Fabric Loader **0.17.3** или новее
- Fabric API **0.136.1+1.21.8** или совместимая версия
- [Just Hammers](https://modrinth.com/mod/just-hammers) **21.8.3**

### Установка

1. Установите Fabric Loader для Minecraft 1.21.8.
2. Установите Fabric API.
3. Установите Just Hammers версии 21.8.3.
4. Поместите файл Apollo Recycler в папку `mods`.
5. Запустите игру.

> Just Hammers является отдельным модом и должен быть установлен отдельно. Его JAR-файл не распространяется вместе с Apollo Recycler.

### История изменений

Полный список изменений: [CHANGELOG.md](CHANGELOG.md).

### Сборка из исходников

Требуется JDK 21. Gradle Wrapper автоматически загрузит Gradle и зависимость Just Hammers 21.8.3 из Modrinth Maven.

```bash
./gradlew build
```

Готовый JAR появится в `build/libs/`.

### Сторонние зависимости и лицензии

Информация о сторонней зависимости Just Hammers и её лицензии приведена в [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md). Это уведомление не заменяет проверку совместимости лицензий перед публичным распространением.

### Контакты

Telegram: [@XIROSOU](https://t.me/XIROSOU)

### Статус

Текущая версия проекта: **1.2.0**.

## English

**Apollo Recycler** is a Fabric mod that extends mining functionality provided by Just Hammers.

### Features

- Automatically smelts drops produced by Just Hammers.
- Preserves Fortune bonuses during automatic smelting.
- Silk Touch takes priority and disables automatic smelting for that harvest.
- Additional enchantments: Auto Smelt, Magnet, Extractor, Durability, and Greed.
- Configurable HUD visibility; press **H** to toggle it.

### Requirements

- Minecraft **1.21.8**
- Java **21**
- Fabric Loader **0.17.3** or newer
- Fabric API **0.136.1+1.21.8** or compatible
- [Just Hammers](https://modrinth.com/mod/just-hammers) **21.8.3**

### Installation

1. Install Fabric Loader for Minecraft 1.21.8.
2. Install Fabric API.
3. Install Just Hammers 21.8.3.
4. Put the Apollo Recycler JAR into your `mods` folder.
5. Launch the game.

> Just Hammers is a separate mod and must be installed independently. Its JAR is not bundled or redistributed with Apollo Recycler.

### Changelog

See [CHANGELOG.md](CHANGELOG.md) for the full version history.

### Building from source

JDK 21 is required. The Gradle Wrapper downloads Gradle and Just Hammers 21.8.3 from the Modrinth Maven repository.

```bash
./gradlew build
```

The built JAR will be available in `build/libs/`.

### Third-party dependencies and licensing

See [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) for information about the Just Hammers dependency and its license. This notice does not replace a license-compatibility review before public distribution.

### Contact

Telegram: [@XIROSOU](https://t.me/XIROSOU)

### Status

Current project version: **1.2.0**.
