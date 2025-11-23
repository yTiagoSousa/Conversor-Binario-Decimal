import java.util.Scanner;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Pressione <shortcut actionId="ShowIntentionActions"/> com seu caret no texto destacado
        // para ver como IntelliJ IDEA sugere corrigi-lo.
            System.out.printf("Insira um numero para converter:");
            Scanner decimal = new Scanner(System.in);
            int numero = decimal.nextInt();
            System.out.printf("O numero escolhido é %d", numero);

    }
}