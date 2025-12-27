import java.io.*;

public class txtRW{
    public static void main(String[] args) throws IOException {

        try (BufferedReader reader = new BufferedReader(new FileReader("source.txt"));
             BufferedWriter writer = new BufferedWriter(new FileWriter("result.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if(line.length()>10){
                    writer.write(line + "\n");
                }
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error " + e.getMessage());
        }
//        try (BufferedWriter writer = new BufferedWriter(new FileWriter("result.txt"))) {
//            String lines;
//            if(lines.length()>10){
//                writer.write(lines + "\n");
//            }
//        } catch (IOException e) {
//            System.out.println("Error " + e.getMessage());
//        }
    }
}
