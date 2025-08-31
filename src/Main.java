import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


//      Primer punto
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(50);
        nums.add(60);

//      Segundo punto
        System.out.println("Segundo punto");
        int acum = 0;
        for (int num : nums) {
            acum += num;
        }
        System.out.println("La suma total de la lista es: " + acum);

//      Tercer punto
        System.out.println();
        System.out.println("Tercer punto");
        ArrayList<String> nombres = new ArrayList<>();
        nombres.add("Carlos");
        nombres.add("Sergio");
        nombres.add("Juan");
        nombres.add("Pedro");
        nombres.add("Maria");

        System.out.println("-----Bucle For-----");
        for(int i = 0; i < nombres.size(); i++) {
            System.out.println(nombres.get(i));
        }

        System.out.println();
        System.out.println("----Bucle For Each------");
        for(String nombre : nombres) {
            System.out.println(nombre);
        }

        System.out.println();
        System.out.println("-----Bucle While------");
        int i = 0;
        while (i < nombres.size()) {
            System.out.println(nombres.get(i));
            i++;
        }

//      Repaso
        System.out.println();
        System.out.println("Repaso");
        List<Integer> pares =nums.stream().filter(num -> num % 2 == 0).toList();
        System.out.println(pares);

        System.out.println();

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

        System.out.println();
        int contador =nums.stream().reduce(0, (a,b)->a+b);
        System.out.println(contador);
        int contador2 =nums.stream().reduce(600, (acumulador,elemento)-> {
            return acumulador-elemento;
        });
        System.out.println("El resultado de restar (diferente) la suma total de la lista a 600 da: " +contador2);
        System.out.println();
        System.out.println("El resultado de restar la suma total de la lista a 600 da: " + (600 - contador));



    }
}