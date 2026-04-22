import static java.lang.IO.*;

void main() {

    int via = Integer.parseInt(readln("Informe a regra de velocidade: "));
    int vel = Integer.parseInt(readln("Registre a velocidade do veículo: "));

    if (vel <= via){
        print("Sem multa!");
    } else if (vel <= via + 20){
        print("Multa leve! " + vel + "km/h");
    } else{
        print("Multa grave! " + vel + "km/h");
    }

}