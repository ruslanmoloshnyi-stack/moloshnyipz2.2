# Приклади запитів

Перелік запчастин:

```bash
curl http://localhost:8080/api/parts
```

Фільтр за категорією:

```bash
curl "http://localhost:8080/api/parts?category=Фільтри"
```

Одна запчастина:

```bash
curl http://localhost:8080/api/parts/1
```

Створення (відповідь 201):

```bash
curl -i -X POST http://localhost:8080/api/parts \
  -H "Content-Type: application/json" \
  -d '{"name":"Повітряний фільтр","brand":"Mann","category":"Фільтри","partNumber":"C25114","price":310.50,"stock":12,"description":"Фільтр повітря двигуна."}'
```

Оновлення (відповідь 200):

```bash
curl -i -X PUT http://localhost:8080/api/parts/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Масляний фільтр","brand":"Mann","category":"Фільтри","partNumber":"W712","price":210.00,"stock":30,"description":"Масляний фільтр."}'
```

Видалення (відповідь 204):

```bash
curl -i -X DELETE http://localhost:8080/api/parts/1
```

Неіснуючий id (відповідь 404):

```bash
curl -i http://localhost:8080/api/parts/999
curl -i -X PUT http://localhost:8080/api/parts/999 \
  -H "Content-Type: application/json" \
  -d '{"name":"Тест","brand":"Тест","category":"Тест","partNumber":"0","price":1,"stock":1,"description":"Тест"}'
curl -i -X DELETE http://localhost:8080/api/parts/999
```
