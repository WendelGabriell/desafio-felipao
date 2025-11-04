import java.util.Scanner;

public class desafio {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o nome do seu Herói: ");
        String nomeHeroi = scanner.next();

        System.out.println("Informe o total de XP do seu Herói: ");
        int totalXP = scanner.nextInt();

        String nivelHeroi;

        if (totalXP < 1000) {
            nivelHeroi = "Ferro";

        }else if(totalXP >= 1000 && totalXP <= 2000){
            nivelHeroi = "Bronze";

        }else if(totalXP > 2000 && totalXP <= 5000){
            nivelHeroi = "Prata";

        }else if(totalXP > 5000 && totalXP <= 7000){
            nivelHeroi = "Ouro";

        }else if(totalXP > 7000 && totalXP <= 8000){
            nivelHeroi = "Platina";

        }else if(totalXP > 8000 && totalXP <= 9000){
            nivelHeroi = "Ascendente";

        }else if(totalXP > 9000 && totalXP <= 10000){
            nivelHeroi = "Imortal";

        }else{
            nivelHeroi = "Radiante";
        }


        System.out.println("O Herói de nome " + nomeHeroi + " está no nível de " + nivelHeroi);
    }
}
