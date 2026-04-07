class Procesador implements Runnable {
    // Método que declara que puede lanzar una excepción
    public void validarDato(int valor) throws Exception {
        if (valor < 0) {
            throw new Exception("Valor negativo no permitido");
        }
    }

    @Override
    public void run() {
        try {
            validarDato(-5);
        } catch (Exception e) {
            System.err.println("Hilo capturó error: " + e.getMessage());
        }
    }
}

public class EjemploThrows {
    public static void main(String[] args) {
        Thread t = new Thread(new Procesador());
        t.start();
    }
}