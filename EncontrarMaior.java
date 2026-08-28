public class EncontrarMaior {

    public static void main(String[] args) {
        
int [] numeros = {10, 20, 30, 40, 50};
System.out.println("O maior número é: " + busca(numeros));

}

public static int busca(int[] numeros){

int maior = numeros[0];

    for(int i = 1; i < numeros.length; i++){
        if(numeros[i] > maior){
            maior = numeros[i];
        }
    } 

    return maior;

}


}


