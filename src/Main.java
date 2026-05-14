import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.regex.*;

class Main
{
    public static void main(String[] args)
    {
        Pattern p1 = Pattern.compile("/\\*|\\*/");
        Pattern p2 = Pattern.compile("//");

        try (BufferedReader r = new BufferedReader(new FileReader("C:\\Users\\User\\OneDrive\\Desktop\\re\\test.txt"));
             BufferedWriter w = new BufferedWriter(new FileWriter("C:\\Users\\User\\OneDrive\\Desktop\\re\\test2.txt")))
        {
            StringBuilder sb = new StringBuilder();
            String s;
            while ((s = r.readLine()) != null)
            {
                Matcher m = p2.matcher(s);
                s = m.replaceAll("");
                sb.append(s).append("\n");
            }

            String text = sb.toString();

            Matcher m2 = p1.matcher(text);
            text = m2.replaceAll("");

            w.write(text);
        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }
    }
}