import static java.lang.IO.*;

void main() {

    int calc = Integer.parseInt(readln("Informe um método de calculo: "));

    switch(calc) {
        case 1 -> print("Adição");
        case 2 -> print("Subtração");
        case 3 -> print("Multiplicação");
        case 4 -> print("Divisão");
        default -> print("Método inválido!");
    }

}