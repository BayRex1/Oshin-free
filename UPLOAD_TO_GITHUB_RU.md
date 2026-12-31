# OShin 16.15.3020 — публикация исходников и сборка APK

## Что находится в этом архиве

- Исходный проект OShin 16.15.3020.
- Русская локализация `app/src/main/res/values-ru/strings.xml`.
- GitHub Actions workflow `.github/workflows/android.yml`: собирает debug APK при push в `main`/`master` или вручную через `workflow_dispatch`.

В исходном проекте русская локализация содержит те же 541 ключ, что и базовая `values/strings.xml`; отсутствующих ключей нет. Это проверка наличия ключей, а не экспертная редактура качества каждого перевода.

## Как загрузить проект в https://github.com/BayRex1/Oshin-free

Репозиторий должен получить содержимое распакованной папки проекта, а не ZIP-файл как единственный файл.

### Через GitHub Desktop

1. Распакуйте архив.
2. В GitHub Desktop выберите **File → Add Local Repository** и укажите распакованную папку `OShin-16.15.3020-3020-`.
3. Если GitHub Desktop сообщает, что это не Git-репозиторий, выберите **Create a Repository** в этой папке.
4. В настройках репозитория задайте remote `https://github.com/BayRex1/Oshin-free.git` (если remote ещё не задан).
5. Создайте commit и нажмите **Push origin**.

### Через Git

В терминале, находясь внутри распакованной папки:

```bash
git init
git branch -M main
git add .
git commit -m "Import OShin 16.15.3020 Russian source and Android CI"
git remote add origin https://github.com/BayRex1/Oshin-free.git
git push -u origin main
```

Если `origin` уже существует, вместо `git remote add origin ...` выполните:

```bash
git remote set-url origin https://github.com/BayRex1/Oshin-free.git
```

## Как получить APK

После push откройте вкладку **Actions** репозитория. Workflow **Android APK build** соберёт `:app:assembleDebug`. После успешного завершения откройте запуск workflow и скачайте artifact `OShin-16.15.3020-debug-apk`.

Также сборку можно запустить вручную: **Actions → Android APK build → Run workflow**.

## Важные замечания

- Для сборки используются JDK 21, Android SDK Platform 36, Build Tools 36.0.0, NDK 28.2.13676358 и CMake 3.22.1.
- Это debug APK для проверки, а не подписанный релизный APK.
- Совместимость с конкретной прошивкой OPPO A6 Pro / ColorOS 16 необходимо проверять на устройстве. Успешная компиляция не гарантирует работу всех LSPosed hooks.
- Проект распространяется по AGPL-3.0. Сохраняйте LICENSE, авторство, Credits, Extra Notes, Umeng SDK и модуль проверки запуска для китайского региона согласно исходному уведомлению проекта.
- Этот архив не отключает проверку платной лицензии. Платные визуальные эффекты можно заменить отдельными самостоятельными реализациями, не вмешиваясь в механизм лицензирования автора; это требует отдельной разработки и тестирования.
