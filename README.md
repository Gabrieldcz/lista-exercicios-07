# Lista de exercícios 07

## 1. Explique a hierarquia das exceções em Java. Qual é a diferença entre Throwable, Exception, RuntimeException e Error

```
Object
 └── Throwable
      ├── Error
      └── Exception
           └── RuntimeException
```

- **Throwable:** superclasse de tudo que pode ser lançado com `throw` e capturado com `catch`.
- **Error:** problemas graves da JVM, dos quais a aplicação normalmente não deve tentar se recuperar (`OutOfMemoryError`, `StackOverflowError`). São não verificados.
- **Exception:** condições que a aplicação pode tratar. As subclasses que não herdam de `RuntimeException` são verificadas (checked): precisam ser capturadas ou declaradas com `throws` (`IOException`, `SQLException`).
- **RuntimeException:** exceções não verificadas (unchecked), geralmente erros de lógica do programa; o compilador não exige tratamento (`NullPointerException`, `ArrayIndexOutOfBoundsException`, `IllegalArgumentException`).

## 2. Explique o que é o bloco try-with-resources e quando ele deve ser usado. Quais interfaces são compatíveis com esse recurso?

É um `try` que declara recursos entre parênteses e os fecha automaticamente ao final do bloco, mesmo se ocorrer exceção, sem precisar de `finally`. Deve ser usado com recursos que precisam ser fechados: arquivos, streams, conexões com banco, sockets, `Scanner`.

```java
try (BufferedReader br = new BufferedReader(new FileReader("dados.txt"))) {
    System.out.println(br.readLine());
} catch (IOException e) {
    System.out.println(e.getMessage());
}
```

Interfaces compatíveis: `java.lang.AutoCloseable` e `java.io.Closeable` (que estende `AutoCloseable`).

## 3. O que é o recurso de multi-catch introduzido no Java 7? Qual o principal cuidado que se deve ter ao utilizá-lo?

Permite capturar vários tipos de exceção em um único `catch`, separando-os com `|`.

```java
try {
    int n = Integer.parseInt(texto);
    System.out.println(10 / n);
} catch (NumberFormatException | ArithmeticException e) {
    System.out.println("Erro: " + e.getMessage());
}
```

Cuidados: os tipos não podem ter relação de herança entre si (ex.: `IOException | Exception` não compila), e a variável `e` é implicitamente `final`, não podendo receber outro valor.

## 4. Escreva um programa que leia 5 números e os armazene em um array. Permita que o usuário acesse um índice do array. Trate o caso em que o usuário tenta acessar um índice inválido.

```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Questao04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = sc.nextInt();
        }

        System.out.print("Digite o índice que deseja acessar: ");
        try {
            int indice = sc.nextInt();
            System.out.println("Valor no índice " + indice + ": " + numeros[indice]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Índice inválido. Use um valor entre 0 e " + (numeros.length - 1) + ".");
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Digite um número inteiro.");
        } finally {
            sc.close();
        }
    }
}
```

## 5. Crie uma exceção chamada IdadeInvalidaException. Depois, crie uma classe que recebe a idade de uma pessoa e lança essa exceção caso a idade seja menor que 0 ou maior que 150.

```java
public class IdadeInvalidaException extends Exception {
    public IdadeInvalidaException(String mensagem) {
        super(mensagem);
    }
}

public class Pessoa {
    private int idade;

    public Pessoa(int idade) throws IdadeInvalidaException {
        setIdade(idade);
    }

    public void setIdade(int idade) throws IdadeInvalidaException {
        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException("Idade inválida: " + idade);
        }
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }
}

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
```

## 6. Crie um programa que capture uma exceção e relance uma nova exceção, mantendo a original como causa. Mostre como acessar a causa da exceção relançada.

```java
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
```
