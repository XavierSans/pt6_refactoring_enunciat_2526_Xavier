package org.entdes;

public class JocService {


    private static final int JUGADA_NO_VALIDA = -1;
    private static final int EMPAT = 0;
    private static final int GUANYA_JUGADOR_1 = 1;
    private static final int GUANYA_JUGADOR_2 = 2;

    private static final int PEDRA = 1;
    private static final int PAPER = 2;
    private static final int TISORES = 3;

    public int jugar(int jugadaJugador1, int jugadaJugador2) {

            if (!esJugadaValida(jugadaJugador1) || !esJugadaValida(jugadaJugador2)) {
                return JUGADA_NO_VALIDA;
            }
            if (jugadaJugador1 == jugadaJugador2) {
                return EMPAT;
            } 

            if (guanyaJugador1(jugadaJugador1, jugadaJugador2)) {
                return GUANYA_JUGADOR_1;
            }
            return GUANYA_JUGADOR_2;
    }


    public String getNomJugada(int jugada) {
        if (jugada == PEDRA) {
            return "Pedra";
        } else if (jugada == PAPER) {
            return "Paper";
        } else if (jugada == TISORES) {
            return "Tisores";
        } else {
            return "?";
        }
    }

    public String getResultatText(int resultat) {
        return switch (resultat) {
            case EMPAT -> "EMPAT!";
            case GUANYA_JUGADOR_1 -> "GUANYA JUGADOR 1!";
            case GUANYA_JUGADOR_2 -> "GUANYA JUGADOR 2!";
            default -> "Jugada no vàlida";
        };
    }

    private boolean esJugadaValida(int jugada) {
        return jugada >= PEDRA && jugada <= TISORES;
    }

private boolean guanyaJugador1(int jugadaJugador1, int jugadaJugador2) {
    return switch (jugadaJugador1) {
        case PEDRA -> jugadaJugador2 == TISORES;
        case PAPER -> jugadaJugador2 == PEDRA;
        case TISORES -> jugadaJugador2 == PAPER;
        default -> false;
    };
}

}
