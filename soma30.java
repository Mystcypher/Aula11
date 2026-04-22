import static java.lang.IO.*;

void main() {

    int num = Integer.parseInt(readln("Digite um número inteiro: "));

    int soma = num * 2;

    if (soma > 30){
        print("Soma = " + soma);
    } else {
        print("A soma é menor ou igual a 30!");
    }
}