public class CostePersonal {

    static float costeDelPersonal(Trabajador[] trabajadores) {
        float costeTotal = 0;

        for (int i = 0; i < trabajadores.length; i++) {
            Trabajador trabajador = trabajadores[i];
            costeTotal += calcularCosteTrabajador(trabajador);
        }

        return costeTotal;
    }

    // Método extraído para sustituir el bloque de cálculo dentro del bucle
    private static float calcularCosteTrabajador(Trabajador trabajador) {
        if (trabajador.getTipoTrabajador() == Trabajador.DIRECTOR
                || trabajador.getTipoTrabajador() == Trabajador.SUBDIRECTOR) {
            return trabajador.getNomina();
        } else {
            return trabajador.getNomina() + (trabajador.getHorasExtras() * 20);
        }
    }
}
