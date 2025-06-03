import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String path = "E:\\Downloads\\Chrome\\Coding\\Linux\\Debian_11\\Distr\\test.txt";
        try (BufferedReader buffer = new BufferedReader(new FileReader(path))){

            String line;
            int lineCount = 0;
            int letterCount = 0;

            while ((line = buffer.readLine()) != null){
                lineCount++;
                letterCount+=line.indexOf("а", 0);
            }

            System.out.println("Количество строк - "+lineCount + "\nБуква \"а\" встречается " + letterCount + " раз");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}