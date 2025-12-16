
import java.awt.*; // для Браузера
import java.net.URI;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите запрос: ");
        String userRequest = scanner.nextLine();

        Request request = new Request(userRequest); // создали наш класс взаимодействия с запросом
        request.urlEncode();

        List<WikiArticle> results = WikiSearch.search(request.toString()); // возвращает список найденных статей

        if (results.isEmpty()) {
            System.out.println("Ничего не найдено");
            return;
        }

        System.out.println("Результаты: "); // вывод статей
        for (int i = 0; i < results.size(); i++) {
            System.out.println(i + 1 + " " + results.get(i).getTitle());
        }


        while (true) { // ожидаем номер статьи
            System.out.print("Выберите статью: (введите 0 если хотите завершить программу) ");
            String input = scanner.nextLine().trim();
            if (!input.matches("\\d+")) {
                System.out.println("Введи число!");
                continue;
            }

            int choice = Integer.valueOf(input);
            if (choice == 0) break;
            if (choice > results.size() || choice < 0) {
                System.out.println("Неверный номер, введите заново");
            }
            else {
                int pageId = results.get(choice - 1).getPageId(); // искомое название


                String articleUrl = "https://ru.wikipedia.org/w/index.php?curid=" + pageId;
                try {
                    Desktop.getDesktop().browse(new URI(articleUrl));
                }
                catch (Exception e) {
                    System.out.println("Ошибка при открытии браузера: " + e.getMessage());
                }
            }

        }

    }
}