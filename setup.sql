-- Изпълнете веднъж в SSMS с Windows Authentication.
-- Сменете примерната парола само в заявката и не я публикувайте.
CREATE DATABASE games_catalog;
GO
USE games_catalog;
GO

CREATE TABLE dbo.games (
    id INT PRIMARY KEY CHECK (id > 0),
    title NVARCHAR(100) NOT NULL,
    platform NVARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL CHECK (price >= 0),
    qty INT NOT NULL CHECK (qty >= 0)
);

INSERT INTO dbo.games (id, title, platform, price, qty)
VALUES
    (1, N'Grand Theft Auto V', N'PC', 29.99, 12),
    (2, N'Red Dead Redemption 2', N'PlayStation 5', 39.99, 7),
    (3, N'EA Sports FC 26', N'PlayStation 5', 69.99, 5),
    (4, N'Minecraft', N'PC', 26.95, 20),
    (5, N'Cyberpunk 2077', N'Xbox', 34.99, 8),
    (6, N'The Witcher 3: Wild Hunt', N'PC', 19.99, 10),
    (7, N'Mario Kart 8 Deluxe', N'Nintendo Switch', 49.99, 6),
    (8, N'God of War Ragnarök', N'PlayStation 5', 59.99, 4);
GO

USE master;
GO
CREATE LOGIN games_user WITH PASSWORD = 'REPLACE_WITH_YOUR_OWN_StrongPassword!';
GO

USE games_catalog;
GO
CREATE USER games_user FOR LOGIN games_user;
GRANT SELECT, INSERT, DELETE ON dbo.games TO games_user;
GO

SELECT * FROM dbo.games ORDER BY id;
