# Auto Collapse on Open

[English](#english) · [Русский](#русский)

## English

Auto Collapse on Open is a lightweight plugin for JetBrains IDEs that
automatically collapses every available folding region the first time a file
opens during a project session.

It relies on the folding providers supplied by the IDE and installed language
plugins. This makes it language-independent: functions, methods, classes,
blocks, objects, markup sections, and other supported scopes start folded.

There are no actions to run and no per-language configuration. Install the
plugin and open a file. Reopening it or moving it to another editor window in
the same project session preserves the folding state you set manually.

## Русский

Плагин для IDE на IntelliJ Platform автоматически схлопывает все доступные
fold-регионы при первом открытии файла в текущей сессии проекта. Он не зависит
от конкретного языка: функции, классы, блоки, объекты и другие области
схлопываются в соответствии с folding-провайдером установленного языкового
плагина.

При повторном открытии файла или переносе вкладки в другое окно плагин сохраняет
настроенное вручную состояние сворачивания.

## Сборка

Проект по умолчанию собирается против локального WebStorm:

```bash
./gradlew buildPlugin
```

Готовый ZIP появится в `build/distributions/`.

## Установка

1. Откройте **Settings → Plugins**.
2. Нажмите на шестерёнку и выберите **Install Plugin from Disk…**.
3. Выберите ZIP из `build/distributions/`.
4. Перезапустите IDE, если она попросит.

Плагин использует только API IntelliJ Platform, поэтому один ZIP подходит для
WebStorm, IntelliJ IDEA, PyCharm, PhpStorm и других совместимых продуктов.

## License

[MIT](LICENSE)
