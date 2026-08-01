public class Pet {

    // Public
    public String nome;

    // Private
    private String especie;
    private int idade;
    private double peso;

    // Protected
    protected int energia;
    protected int fome;
    protected int felicidade;

    // Construtor
    public Pet() {
        energia = 50;
        fome = 50;
        felicidade = 50;
    }

    // Getters e Setters

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public int getFome() {
        return fome;
    }

    public void setFome(int fome) {
        this.fome = fome;
    }

    public int getFelicidade() {
        return felicidade;
    }

    public void setFelicidade(int felicidade) {
        this.felicidade = felicidade;
    }

    // Alimentar
    public void alimentar() {
        fome += 20;
        energia -= 5;

        if (fome > 100) {
            fome = 100;
        }

        if (energia < 0) {
            energia = 0;
        }

        System.out.println("\nPet alimentado!");
    }

    // Brincar
    public void brincar() {
        felicidade += 20;
        energia -= 15;
        fome -= 10;

        if (felicidade > 100) {
            felicidade = 100;
        }

        if (felicidade < 0) {
            felicidade = 0;
        }

        if (energia > 100) {
            energia = 100;
        }

        if (energia < 0) {
            energia = 0;
        }

        if (fome > 100) {
            fome = 100;
        }

        if (fome < 0) {
            fome = 0;
        }

        System.out.println("\nO pet brincou!");
    }

    // Dormir
    public void dormir() {
        energia += 30;
        fome += 10;

        if (energia > 100) {
            energia = 100;
        }

        if (fome > 100) {
            fome = 100;
        }

        System.out.println("\nO pet dormiu!");
    }

    // Verificar estado
    public void verificarEstado() {

        System.out.println("\n===== ESTADO DO PET =====");

        if (felicidade >= 70) {
            System.out.println("Felicidade: Muito feliz");
        } else if (felicidade >= 40) {
            System.out.println("Felicidade: Feliz");
        } else {
            System.out.println("Felicidade: Triste");
        }

        System.out.println("Energia: " + energia);

        if (energia < 20) {
            System.out.println("O pet está cansado!");
        }
    }

    // Calcular banho
    public double calcularBanho() {

        if (peso <= 5) {
            return 30.00;
        } else if (peso <= 10) {
            return 45.00;
        } else {
            return 60.00;
        }
    }

    // Verificar saúde
    public void verificarSaude() {

        boolean saudavel = idade < 15
                && peso > 1
                && energia >= 30
                && fome >= 30;

        System.out.println("\n===== SAÚDE DO PET =====");

        if (saudavel) {
            System.out.println("O pet está saudável!");
        } else {
            System.out.println("O pet não está saudável.");
        }
    }

    // Mostrar ficha
    public void mostrarFicha() {

        System.out.println("\n==============================");
        System.out.println("       FICHA DO PET");
        System.out.println("==============================");

        System.out.println("Nome: " + nome);
        System.out.println("Espécie: " + especie);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Energia: " + energia);
        System.out.println("Fome: " + fome);
        System.out.println("Felicidade: " + felicidade);

        System.out.println("\n--- Estado atual ---");

        if (felicidade >= 70) {
            System.out.println("Muito feliz");
        } else if (felicidade >= 40) {
            System.out.println("Feliz");
        } else {
            System.out.println("Triste");
        }

        if (energia < 20) {
            System.out.println("O pet está cansado!");
        }

        System.out.println("==============================");
    }
}