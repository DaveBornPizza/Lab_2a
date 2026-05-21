public class Main {
    public static void main(String[] args) {

        System.out.println("--- 1. TESTANDO O FABRICANTE APPLE (SINGLETON & FACTORY) ---");

        // Obtendo a instância única da Apple através do Singleton
        FabricanteCelular fabricaApple = Apple.getInstance();

        // Criando os modelos da Apple através da Fábrica
        Celular iphoneX = fabricaApple.constroiCelular("IPhoneX");
        Celular iphoneS = fabricaApple.constroiCelular("IPhoneS");

        // Demonstrando o funcionamento dos telemóveis Apple
        System.out.print("[IPhoneX]: ");
        iphoneX.fazLigacao();
        System.out.print("[IPhoneX]: ");
        iphoneX.tiraFoto();

        System.out.print("[IPhoneS]: ");
        iphoneS.fazLigacao();

        System.out.println("\n--- 2. TESTANDO O FABRICANTE SAMSUNG (SINGLETON & FACTORY) ---");

        // Obtendo a instância única da Samsung através do Singleton
        FabricanteCelular fabricaSamsung = Samsung.getInstance();

        // Criando os modelos da Samsung através da Fábrica
        Celular galaxy8 = fabricaSamsung.constroiCelular("Galaxy8");
        Celular galaxy20 = fabricaSamsung.constroiCelular("Galaxy20");

        // Demonstrando o funcionamento dos telemóveis Samsung
        System.out.print("[Galaxy8]: ");
        galaxy8.fazLigacao();

        System.out.print("[Galaxy 20]: ");
        galaxy20.tiraFoto();

        System.out.println("\n--- 3. TESTANDO TRATAMENTO DE ERROS ---");
        try {
            // Tentando construir um modelo que a Samsung não fabrica
            Celular modeloInvalido = fabricaSamsung.constroiCelular("Nokia 3310");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado capturado com sucesso: " + e.getMessage());
        }
    }
}
