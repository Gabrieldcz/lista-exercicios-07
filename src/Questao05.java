public class Questao05 {
    public static void main(String[] args) {
        int[] idades = {25, -3, 151};

        for (int idade : idades) {
            try {
                Pessoa p = new Pessoa(idade);
                System.out.println("Idade válida: " + p.getIdade());
            } catch (IdadeInvalidaException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
