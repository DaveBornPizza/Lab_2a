public class Samsung implements FabricanteCelular {

    private static Samsung instance;
    private Samsung(){
    }
    public static Samsung getInstance() {
        if (instance == null) {
            instance = new Samsung();
        }
        return instance;
    }

    @Override
    public Celular constroiCelular(String modelo) {
        return switch (modelo) {
            case "Galaxy8" -> new Galaxy8();
            case "Galaxy20" -> new Galaxy20();
            default -> throw new IllegalArgumentException("Modelo desconhecido pela Samsung: " + modelo);
        };
    }
}
