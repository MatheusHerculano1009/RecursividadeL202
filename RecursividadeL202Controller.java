package controller;

public class RecursividadeL202Controller {

    public int Divisao(int dividendo, int divisor) {

        int divisorPositivo = divisor;
        if (divisorPositivo < 0) {
            divisorPositivo = -divisorPositivo;
        }
        if (dividendo >= 0) {
            if (dividendo < divisorPositivo) {
                return dividendo;
            }
        } 
        else { 
            if (-dividendo < divisorPositivo) {
                return dividendo;
            }
        }

        if (dividendo > 0) {
            return Divisao(dividendo - divisorPositivo, divisor);
        } else {
            return Divisao(dividendo + divisorPositivo, divisor);
        }
    }
}
