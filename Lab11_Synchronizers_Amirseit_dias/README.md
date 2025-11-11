# Лабораторная работа 11: Синхронизаторы в Java

**Студент:** Amirseit Dias

**Группа:** КИ 23-03 

**Дата:** 11.11.2025

## Описание
В этой работе реализованы три задания, демонстрирующие синхронизаторы из `java.util.concurrent`:
- Semaphore — управление доступом к принтерам
- CountDownLatch — загрузка данных перед стартом приложения
- CyclicBarrier — синхронизация потоков при поэтапной обработке матрицы

## Структура проекта
```
Lab11_Synchronizers_Student3/
├── src/
│   ├── task1/PrinterManager.java
│   ├── task2/DataLoader.java
│   └── task3/MatrixProcessor.java
└── README.md
```

## Как запускать
Компиляция и запуск из корня проекта:

### Задание 1 (Semaphore)
```
javac src/task1/PrinterManager.java
java -cp src task1.PrinterManager
```

### Задание 2 (CountDownLatch)
```
javac src/task2/DataLoader.java
java -cp src task2.DataLoader
```

### Задание 3 (CyclicBarrier)
```
javac src/task3/MatrixProcessor.java
java -cp src task3.MatrixProcessor
```

## Краткие выводы
- Semaphore ограничивает параллельный доступ к ресурсам.
- CountDownLatch хорош для ожидания завершения нескольких задач.
- CyclicBarrier позволяет синхронизировать потоки на этапах.