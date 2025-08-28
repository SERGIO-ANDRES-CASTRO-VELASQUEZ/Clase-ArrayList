import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            System.out.println("i = " + i);
//        }

//        ArrayList<String> nombres = new ArrayList<>();
//        nombres.add("Carlos");
//        nombres.add("Sergio");
//        nombres.add("Juan");
//        nombres.add("Pedro");
//        nombres.add("Maria");
//        System.out.println(nombres);

        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(50);
        nums.add(60);
        nums.add(70);
        nums.add(80);
        nums.add(90);
        nums.add(100);

        int contador =nums.stream().reduce(0, (a,b)->a+b);
        System.out.println(contador);

        List<Integer> pares =nums.stream().filter(num -> num % 2 == 0).toList();
        System.out.println(pares);

        boolean esta = false;
        for(int x : nums){
            if ( x == 20) {
                esta = true;
                System.out.println("Si esta el numero 20 en el indice: " + nums.indexOf(20));
                break;
            } else if (x != 20) {
                System.out.println("No esta el numero 20 en el indice: " + nums.indexOf(x));
            }
        }
        int contador2 =nums.stream().reduce(600, (acumulador,elemento)-> {
            return acumulador-elemento;
        });
        System.out.println("El resultado de restar (diferente) la suma total de la lista a 600 da: " +contador2);
        System.out.println("El resultado de restar la suma total de la lista a 600 da: " + (600 - contador));
    }
}