# 01 — Подготовка на Windows

Не инсталирай повторно програми, които вече работят. Първо пробвай в PowerShell:
```powershell
java -version
javac -version
Get-Service -Name '*MSSQL*'
git --version
```

## JDK 17 и VS Code
- JDK: `winget install --id Microsoft.OpenJDK.17 -e` или https://learn.microsoft.com/en-us/java/openjdk/download (Windows x64 MSI; включи PATH и JAVA_HOME).
- Затвори и отвори нов PowerShell; java и javac трябва да показват 17.
- VS Code: https://code.visualstudio.com/download
- Extensions (Ctrl+Shift+X) → Extension Pack for Java от Microsoft.
- Разархивирай ZIP. File → Open Folder → избери папката с README.md, src, lib и setup.sql, не външната папка.

## SQL Server Express
Ако вече имаш работещ SQL Server с подходящи права, използвай него.
За чиста инсталация препоръчваме версия 2022 Express:
https://www.microsoft.com/en-us/download/details.aspx?id=108838

1. Стартирай инсталатора и избери Custom → Install.
2. Installation Center → New SQL Server stand-alone installation.
3. Не включвай Azure Extension; в Feature Selection избери Database Engine Services.
4. Instance Configuration → Named instance SQLEXPRESS.
5. Server Configuration → Database Engine Automatic. Не е необходим SQL Server Browser при фиксиран порт.
6. Database Engine Configuration → Mixed Mode. Задай собствена силна парола за sa и провери дали Windows потребителят ти е администратор.
7. Завърши инсталацията и провери за Succeeded. Не публикувай паролата за sa. Приложението използва отделен ограничен потребител.

## SSMS
https://learn.microsoft.com/en-us/ssms/install/install
Инсталирай основните компоненти. Рестартирай при необходимост.

## TCP/IP и локален порт
1. Win+R → SQLServerManager16.msc (SQL Server 2022).
2. SQL Server Network Configuration → Protocols for SQLEXPRESS → Enable TCP/IP.
3. TCP/IP → Properties → Protocol: Listen All = Yes.
4. IP Addresses → IPAll: изтрий TCP Dynamic Ports (празно), TCP Port = 1433.
5. Apply → OK. SQL Server Services → SQL Server (SQLEXPRESS) → Restart.
6. В PowerShell: `Test-NetConnection localhost -Port 1433`. Търси TcpTestSucceeded : True.

Не отваряй входящи портове във firewall за този локален проект. Ако 1433 вече е зает от друга инстанция, избери свободен порт и смени порта навсякъде (URL в App.java, SSMS и теста). Не спирай чужди услуги.

## Свързване през SSMS
Server name: localhost,1433; Windows Authentication; Encrypt Mandatory, Trust server certificate включено само за локалната учебна инстанция. Connect.
За JDBC: изтегли драйвера според lib/README.md.

Официални справки:
- https://learn.microsoft.com/en-us/sql/tools/configuration-manager/tcp-ip-properties-ip-addresses-tab
- https://learn.microsoft.com/en-us/sql/connect/jdbc/using-the-jdbc-driver
