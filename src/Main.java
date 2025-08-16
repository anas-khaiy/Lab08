import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        List<Integer> nums = FileUtil.readNumbers("numbers.txt");

        // Affichage simple du résultat
        System.out.println("Nombres lus : " + nums);

    }
}