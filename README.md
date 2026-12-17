# Практическая работа №3. RESTful веб-сервис

Проект продолжает каталог «Авторы и книги» из ЛР2. Он предоставляет REST API, работающий с PostgreSQL через прежние слои Spring Data JPA и `BookService`. Представления API выбираются HTTP-заголовком `Accept`: JSON (`application/json`) или XML (`application/xml`). Запросы с телом поддерживают оба формата через `Content-Type`.

## 1. Сравнение JAX-RS и Spring REST

| Критерий | JAX-RS | Spring REST |
|---|---|---|
| Основа | Стандарт Jakarta RESTful Web Services | REST-возможности Spring MVC |
| Типичные аннотации | `@Path`, `@GET`, `@POST` | `@RestController`, `@GetMapping`, `@PostMapping` |
| Переносимость | Реализации совместимы со стандартом Jakarta REST | Интегрирован с приложениями на Spring |
| Согласование формата | Провайдеры JAX-RS | Конвертеры сообщений Spring MVC |
| Когда удобен | Когда проект строится на Jakarta EE и важна переносимость между реализациями стандарта | Когда проект уже использует Spring Beans, Spring MVC и Spring Data |

Для этого приложения выбран Spring REST: ЛР2 уже использует Spring MVC, `BookService` и Spring Data JPA. Контроллеры REST могут обращаться к тому же сервисному слою, а конвертеры Spring MVC выбирают JSON или XML по `Accept` и `Content-Type`. Переносить приложение на Jakarta REST для этой работы не требуется.

## 2. REST API

Базовый адрес: `http://localhost:8080/api`.

| Метод | Путь | Действие |
|---|---|---|
| GET | `/books` | список книг |
| GET | `/books/{id}` | карточка книги и ссылка на автора |
| POST | `/books` | добавить книгу |
| PUT | `/books/{id}` | изменить книгу |
| DELETE | `/books/{id}` | удалить книгу |
| GET | `/authors` | список авторов |
| GET | `/authors/{id}` | автор и ссылки на его книги |
| GET | `/authors/{id}/books` | книги выбранного автора |

Отправляйте `Accept: application/json` или `Accept: application/xml`. Для POST/PUT передавайте соответствующий `Content-Type`. JSON пример: `{"title":"Новая книга","publishedYear":2026,"authorId":1}`. XML пример: `<book><title>Новая книга</title><publishedYear>2026</publishedYear><authorId>1</authorId></book>`. POST отвечает кодом 201 и заголовком `Location`; PUT — 200; DELETE — 204. Ошибки валидации имеют HTTP 400, отсутствующая запись — 404.

XML-ответы автоматически получают processing instruction со ссылкой на `/xsl/library.xsl`. XSL-файл расположен в статической части `src/main/resources/static/xsl/library.xsl`; браузер отображает через него списки и карточки книг/авторов с навигационными ссылками. API можно открыть прямо в браузере: `/api/books` и `/api/authors` отдают XML по умолчанию браузерному запросу.

## 3. Запуск

1. Установите Java 17+, Maven 3.6.3+ и PostgreSQL. Создайте базу `library_db`.
2. Выполните `sql/01-library.sql` в этой базе.
3. Из PowerShell в корне проекта укажите пароль базы и запустите:

   ```powershell
   $env:DB_USER = "postgres"
   $env:DB_PASSWORD = "пароль PostgreSQL"
   mvn spring-boot:run
   ```

4. Откройте `http://localhost:8080/api/books` или `http://localhost:8080/api/authors`. Остановите сервер сочетанием Ctrl+C.

Адрес подключения и учётные данные задаются в `src/main/resources/application.properties` или переменными `DB_URL`, `DB_USER`, `DB_PASSWORD`. Схема не создаётся автоматически: Hibernate проверяет таблицы, созданные SQL-файлом.

Для проверки JSON и XML из PowerShell можно использовать Invoke-RestMethod с заголовками Accept/Content-Type; команды и примеры сохранения/изменения/удаления приведены ниже.

### Примеры CRUD в PowerShell

```powershell
$base = "http://localhost:8080/api"
$headers = @{ Accept = "application/json" }
$body = @{ title = "Тестовая книга"; publishedYear = 2026; authorId = 1 } | ConvertTo-Json
$newBook = Invoke-RestMethod "$base/books" -Method Post -Headers $headers -ContentType "application/json" -Body $body
$id = $newBook.id

$update = @{ title = "Название после изменения"; publishedYear = 2025; authorId = 2 } | ConvertTo-Json
Invoke-RestMethod "$base/books/$id" -Method Put -Headers $headers -ContentType "application/json" -Body $update
Invoke-RestMethod "$base/books/$id" -Method Delete -Headers $headers
```

XML пример запроса:

```powershell
$xml = '<book><title>XML книга</title><publishedYear>2026</publishedYear><authorId>1</authorId></book>'
Invoke-RestMethod "$base/books" -Method Post -Headers @{ Accept = "application/xml" } -ContentType "application/xml" -Body $xml
```

## 4. Слои проекта

- `data` — JPA-сущности и Spring Data репозитории.
- `service` — существующий бизнес-слой `BookService` с CRUD и транзакциями.
- `api` — REST-контроллеры, DTO для XML/JSON и фильтр XSL-инструкции.
- `resources/static/xsl` — браузерное XSL-преобразование.
