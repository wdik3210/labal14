import java.nio.file.*;

public class Main{

    public static void main(String[] args) throws Exception {
        String source = "test.txt";
        String syncCopy = "sync_copy.txt";
        String asyncCopy = "async_copy.txt";

        Files.writeString(Paths.get(source), "Это тестовый файл для копирования");
        System.out.println("Начало синхронного копирования.");
        long start = System.currentTimeMillis();
        Files.copy(Paths.get(source), Paths.get(syncCopy), StandardCopyOption.REPLACE_EXISTING);
        long end = System.currentTimeMillis();
        System.out.println("Синхронное копирование заняло: " + (end - start) + " мс");


        System.out.println("Начало асинхронного копирования.");
        start = System.currentTimeMillis();

        Thread asyncThread = new Thread(() -> {
            try {
                Files.copy(Paths.get(source), Paths.get(asyncCopy), StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Асинхронное копирование завершено!");
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        });
        asyncThread.start();
        asyncThread.join();
        end = System.currentTimeMillis();
        System.out.println("Асинхронное копирование заняло: " + (end - start) + " мс");
    }
}