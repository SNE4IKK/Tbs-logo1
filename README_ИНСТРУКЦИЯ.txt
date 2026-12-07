=== TBS Menu (Меню в стиле The Broken Script) ===
Внутри архива всё уже готово: все 64 арта (в PNG), 9 кадров мерцающего логотипа glitch_logo и 4 трека menu1-menu4.ogg!

Здесь есть 2 варианта:

------------------------------------------------------------
ВАРИАНТ 1: Единый проект мода (1.21.4 Fabric + 1.21.1 NeoForge)
------------------------------------------------------------
Оба модуля используют общую папку ресурсов `shared-assets/` (арты и музыка не дублируются).
Как собрать .jar файлы на ПК:
1. Установи Java 21 (JDK 21) и Gradle (или открой корневую папку в IntelliJ IDEA).
2. В корневой папке выполни:
   - Для обоих версий сразу: `gradle build`
   - Только для Fabric 1.21.4: `gradle :fabric-1.21.4:build`
   - Только для NeoForge 1.21.1: `gradle :neoforge-1.21.1:build`
3. Готовые .jar файлы появятся в:
   - `fabric-1.21.4/build/libs/`
   - `neoforge-1.21.1/build/libs/`

------------------------------------------------------------
ВАРИАНТ 2: Готовый пресет FancyMenu (без компиляции, для телефона и ПК)
------------------------------------------------------------
Работает и на 1.21.4 Fabric, и на 1.21.1 NeoForge прямо в Zalith Launcher / на ПК.
1. Установи моды: FancyMenu + Konkrete + Melody (+ Fabric API для Fabric).
2. Скопируй папку `fancymenu-universal-preset/config/` в свою папку `.minecraft/`.
3. Скопируй 64 картинки из `shared-assets/assets/tbsmenu/textures/menu/`
   в `.minecraft/config/fancymenu/slideshows/tbs_art/images/`.
4. Скопируй 4 трека из `shared-assets/assets/tbsmenu/sounds/music/`
   в `.minecraft/config/fancymenu/music/`.
5. В игре:
   - `Customization -> Global Customizations`: выключи `Play Vanilla Menu Music` и добавь треки из `config/fancymenu/music/` в `Custom Menu Music Tracks`.
   - Открой редактор Title Screen: `Menu Backgrounds -> Slideshow -> tbs_art` (+ `Preserve Background Aspect Ratio`), сдвинь кнопки влево, а вместо логотипа вставь `New Element -> Image` и выбери `config/fancymenu/assets/glitch_logo.gif` (он уже анимирован!).
