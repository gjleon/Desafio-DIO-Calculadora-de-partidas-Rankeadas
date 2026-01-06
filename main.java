import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int vitorias;
        int derrotas;
        int saldoVitorias;

        System.out.println("\tBem vindo a Calculadora de partidas Rankeadas");
        System.out.println("Insira a quantidade de vitorias:");
        vitorias = scanner.nextInt();
        System.out.println("Insira a quantidade de derrotas:");
        derrotas = scanner.nextInt();

        saldoVitorias = calculadoraDePartidas(vitorias,derrotas);
        String nivel = verificadorDeNivel(saldoVitorias);

        System.out.println("O Herói tem de saldo de "+ saldoVitorias +" está no nível de "+ nivel);
    }

    private static String verificadorDeNivel(int saldoVitorias) {
        if (saldoVitorias <= 10) {
            return "Ferro";
        }else if (saldoVitorias <= 20) {
            return "Bronze";
        }else if (saldoVitorias <= 50) {
            return "Prata";
        }else if (saldoVitorias <= 80) {
            return "Ouro";
        }else if (saldoVitorias <= 90) {
            return "Diamante";
        }else if (saldoVitorias <= 100) {
            return "Lendário";
        }else {
            return "Imortal";
        }
    }

    private static int calculadoraDePartidas(int vitorias, int derrotas) {
        return vitorias - derrotas;
    }
}
