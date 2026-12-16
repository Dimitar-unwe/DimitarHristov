# 02 — Избери и адаптирай собствена тема

Шаблонът е работеща основа, не готова индивидуална курсова работа. Избери различна тема и разбери как се свързват Java полетата и SQL колоните.

## Лесни теми
| Тема | ID | Име | Категория | Цена | Последно поле |
|---|---|---|---|---|---|
| Лаптопи | id | model | brand | price | stock |
| Книги | id | title | author | price | qty |
| Китари | id | model | brand | price | qty |
| Монитори | id | model | brand | price | refresh_rate |
| Филми на DVD | id | title | genre | price | qty |

Най-лесно: запази два текстови и три числови атрибута (ID, цена и количество). Ако смениш количеството с година или честота, адаптирай и проверките за допустими стойности.

## Пример: Book Catalog
1. В setup.sql смени product_catalog → book_catalog, catalog_user → book_user, products → books, name → title, category → author. Смени 8-те примерни записа с книги.
2. В App.java смени URL, USER и всички SQL заявки и rs.getString("name") / rs.getString("category") с новите колони.
3. Смени заглавията Name → Title, Category → Author в JLabel и DefaultTableModel; имената на бутоните Add Product → Add Book и Delete Product → Delete Book.
4. По желание преименувай Java променливите и методите nameField, categoryField, showProducts, addProduct, deleteProduct. Използвай F2 върху Java символ във VS Code; провери всички извиквания.
5. В TITLE напиши тема, твоето име и факултетен номер. Попълни README с твоите данни и описание.
6. Увери се, че SQL типовете и Java типовете съвпадат: INT → int; NVARCHAR → String; DECIMAL → BigDecimal.

Не сменяй само надписите на графичния интерфейс. SQL схемата, примерните записи и заявките трябва да са съгласувани. Не използвай глобална замяна на общи думи без преглед (например name).

## Какво прави кодът
- App extends JFrame — наследява готов прозорец.
- App() — конструктор, създава формата и свързва бутоните със събития.
- connect() — свързва Java и SQL чрез JDBC.
- showProducts() — SELECT и while(rs.next()) за попълване на JTable.
- addProduct() — взима текста, преобразува числата, валидира, изпълнява INSERT.
- deleteProduct() — DELETE WHERE id = ?, проверява броя засегнати редове.
- PreparedStatement — подава стойностите отделно от SQL, вместо да ги долепя.
- try-with-resources — затваря Connection, Statement и ResultSet автоматично.
- main() — стартира програмата; invokeLater създава интерфейса в Swing нишката.

Използвана е DECIMAL за цените, за да не възникват грешки от двоичното представяне на дробни числа. BigDecimal е съответният Java тип.
