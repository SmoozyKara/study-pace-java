# Study Pace

Консольная программа распределяет страницы книги по дням. В первые дни нагрузка может быть на одну страницу больше.

## Сборка и запуск

Нужны JDK 17 и Maven 3.9.

```sh
mvn -B -ntp clean verify
java -jar target/study-pace.jar 100 7
```

Результат `2 x 15 + 5 x 14` означает, что первые два дня нужно читать по 15 страниц, а следующие пять дней по 14. Первое число на входе — количество страниц (от нуля), второе — число дней (от единицы).

## GitHub Actions

При push, pull request и ручном запуске workflow проверяет проект, запускает шесть тестов JUnit и проверяет вывод JAR. Зависимости Maven кэшируются по pom.xml. Чтобы скачать сборку, откройте Actions → Study Pace CI → успешный запуск → Artifacts → study-pace. Распакуйте архив и выполните `java -jar study-pace.jar 100 7`.

## Docker

Сборка и запуск из корня проекта:

```sh
docker build -t study-pace .
docker run --rm study-pace 100 7
```

Запуск готового образа из GitHub Container Registry (Linux, amd64):

```sh
docker pull ghcr.io/smoozykara/study-pace-java:v1.0.1
docker run --rm ghcr.io/smoozykara/study-pace-java:v1.0.1 100 7
```

На ARM для запуска через эмуляцию добавьте `--platform linux/amd64` после `pull` и после `run` либо соберите образ локально. Без аргументов программа берёт 100 страниц и 7 дней.

В Dockerfile Maven собирает и тестирует приложение. Во второй этап копируется только JAR. Контейнер запускается от непривилегированного пользователя.

При push в main или ручном запуске Study Pace Docker задание publish проверяет локальную сборку, входит в GHCR и в одном шаге выполняет docker tag и docker push. Последнее число в теге v1.0.N — номер запуска workflow. После публикации задание удаляет локальный образ, скачивает его из GHCR и проверяет результат.
