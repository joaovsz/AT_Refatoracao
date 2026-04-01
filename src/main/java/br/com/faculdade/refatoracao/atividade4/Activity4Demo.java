package br.com.faculdade.refatoracao.atividade4;

public class Activity4Demo {
    public static void main(String[] args) {
        User user = new User("João", "joao@email.com");
        user.addAddress(new Address("Rua A, 100", "João Pessoa", "PB", "58000-000"));
        user.addAddress(new Address("Rua B, 200", "Recife", "PE", "50000-000"));

        System.out.println("Usuário: " + user.getName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Total de endereços: " + user.getAddresses().size());
    }
}
