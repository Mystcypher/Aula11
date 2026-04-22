import static java.lang.IO.*;

void main() {

    int placa = Integer.parseInt(readln("Informe o final da placa do carro: "));

    if (placa == 1 || placa == 2){
        IO.print("Rodízio: Segunda-feira!");
    } else if (placa == 3 || placa == 4){
        IO.print("Rodízio: Terça-feira!");
    } else if (placa == 5 || placa == 6){
        IO.print("Rodízio: Quarta-feira!");
    } else if (placa == 7 || placa == 8){
        IO.print("Rodízio: Quinta-feira!");
    } else if (placa == 9 || placa == 0){
        IO.print("Rodízio: Sexta-feira!");
    } else {
        IO.print("Placa inválida!");
    }
}