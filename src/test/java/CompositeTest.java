import com.zhilyuk.task2.composite.TextComposite;
import com.zhilyuk.task2.service.impl.TextServiceImpl;
import com.zhilyuk.task2.parser.impl.TextParserParagraph;
import java.nio.file.Files;
import java.nio.file.Paths;

public class CompositeTest {
    public static void main(String[] args) throws Exception {
        String text = new String(Files.readAllBytes(Paths.get("data/input.txt")));

        TextParserParagraph parser = new TextParserParagraph();
        TextComposite composite = parser.textParse(text);

        TextServiceImpl service = new TextServiceImpl();

        System.out.println("=== Сортировка предложений по количеству лексем ===");
        service.printByNumberLexemes(composite);

        System.out.println("=== Swap first/last lexemes ===");
        service.printSwapFirstLastLexemes(composite);

        System.out.println("=== Подсчёт предложений с одинаковыми словами ===");
        int res = service.countSentencesSameWords(composite);
        System.out.println("Результат: " + res);
    }
}