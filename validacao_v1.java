import static java.lang.IO.*;

void main() {

    int num = Integer.parseInt(readln("Digite um número de 1 a 9: "));

    if(num > 0 && num < 9){
        print("O valor está na faixa permitida!");
    } else {
        print("O valor está fora da faixa!");
    }
}