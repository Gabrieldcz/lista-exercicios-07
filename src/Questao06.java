public class Questao06 {
    static int converter(String texto) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Falha ao converter o valor: " + texto, e);
        }
    }

    public static void main(String[] args) {
        try {
            converter("abc");
        } catch (IllegalArgumentException e) {
            System.out.println("Exceção relançada: " + e.getMessage());
            Throwable causa = e.getCause();
            System.out.println("Causa: " + causa.getClass().getName());
            System.out.println("Mensagem da causa: " + causa.getMessage());
        }
    }
}
