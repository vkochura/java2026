# Лабораторні роботи з Java

Проєкт відкривається через pom.xml. Для компіляції потрібен JDK 21 або новіший.

Основна гілка — master. Кожна наступна робота виконується у власній гілці LR_N і після перевірки зливається з master.

Точки входу:
- LR 0: ua.kochura.java.lr0.Main
- LR 2: ua.kochura.java.lr2.MatrixApp
- LR 3: ua.kochura.java.lr3.Run
- LR 4: mvn test (JsonManagerTest)
- LR 5: ua.kochura.java.lr5.Run, аргумент --info показує структуру бази

У LR 5 локальна база H2 створюється з src/main/resources/database.sql. Усі записи навчальні.
