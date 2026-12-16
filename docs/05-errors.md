# 05 — Чести грешки

| Симптом | Решение |
|---|---|
| javac is not recognized | Провери JDK, не само Java Runtime. Отвори нов PowerShell/VS Code след инсталацията; провери PATH с Get-Command javac. |
| java показва 8 | Провери Get-Command java -All; JDK 17 трябва да е преди старата Java в PATH. |
| file not found: src/App.java | Get-Location и Get-ChildItem. Влез във вътрешната папка със src и lib. |
| No suitable driver found | Провери дали подходящият jre11 JAR е в lib и стартираш с java -cp "bin;lib/*" App. |
| Set DB_PASSWORD | Задай $env:DB_PASSWORD = Read-Host "Database password" в същия терминал, от който стартираш. |
| Login failed for user | Провери дали акаунтът и паролата са създадени в същия SQL Server, Mixed Mode е активен, login е Enabled. Не използвай sa. |
| TCP/IP connection failed | SQL Server Configuration Manager: TCP/IP Enabled, Listen All, IPAll, фиксиран порт; рестарт на услугата. Test-NetConnection localhost -Port 1433. |
| Cannot open database | Провери databaseName в Java и наличието на базата, user mapping и правата. |
| Invalid object name / column | Java SELECT/INSERT/DELETE и ResultSet трябва да използват таблицата и колоните от setup.sql. |
| Duplicate primary key | Въведи свободно ID. |
| CREATE DATABASE / CREATE LOGIN already exists | Не изпълнявай целия скрипт отново. Провери съществуващите обекти и изпълни само необходимите липсващи стъпки. Не изтривай база с данни. |
| SQL 2025: Visual C++ / 0x80070666 | Провери инсталираните x64/x86 redistributables; кодът може да показва вече инсталирана по-нова версия. Repair, рестарт и преглед на setup логовете. Ако не става, опитай 2022 Express, без да премахваш произволно системни библиотеки или чужди инстанции. |
| git is not recognized | Инсталирай Git и отвори нов терминал. При стандартна инсталация временно: $env:Path += ";C:\Program Files\Git\cmd". |
| git remote origin already exists | git remote -v; провери адреса. При грешен адрес: git remote set-url origin <правилен URL>. |
| Git push е rejected | Провери дали repository е празно и дали си в правилния акаунт. Не използвай force push на сляпо. |
| LF will be replaced by CRLF | Предупреждение за окончания на редовете, не грешка. |
| Видеото показва само VS Code | Активирай Java прозореца преди Win+Alt+R или използвай Snipping Tool с видео. |

## Смяна на забравена локална SQL парола
С Windows Authentication и администраторски права в SSMS:
```sql
USE master;
ALTER LOGIN catalog_user WITH PASSWORD = 'REPLACE_WITH_A_NEW_StrongPassword!';
```
Замени примерната стойност само в заявката. Ако използваш друго име на SQL потребителя, адаптирай и него. Задай новата парола в DB_PASSWORD. Не публикувай изпълнената заявка.

Ако парола е попаднала в публичен Git commit, смени я веднага; изтриването от текущия файл не я премахва от историята.
