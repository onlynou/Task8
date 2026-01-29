public class ConsoleApp {
    
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Использование: java ConsoleApp входной_файл выходной_файл");
            System.out.println("Пример: java ConsoleApp input.txt output.txt");
            return;
        }
        
        String inputFile = args[0];
        String outputFile = args[1];
        
        try {
            int[][] arr = ArrayProcessor.readFile(inputFile);
            int[][] result = ArrayProcessor.removeSameColumns(arr);
            ArrayProcessor.writeFile(result, outputFile);
            
            System.out.println("Готово! Проверьте файл: " + outputFile);
            
        } catch (IOException e) {
            System.out.println("Ошибка файла: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}