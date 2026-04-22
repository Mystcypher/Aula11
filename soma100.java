import static java.lang.IO.*;

void main() {

    int varA = Integer.parseInt(readln("Digite o primeiro número: "));
    int varB = Integer.parseInt(readln("Digite o segundo número: "));
    int varC = Integer.parseInt(readln("Digite o terceiro número: "));

    int soma = varA + varB + varC;

    if(soma >= 100){
        print("Soma = " + soma);
    } else {
        print("A soma é menor que 100!");
    }
}