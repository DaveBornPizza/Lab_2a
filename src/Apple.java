public class Apple implements FabricanteCelular{

    private static Apple instance;
    private Apple(){
    }

    public static Apple getInstance() {
        if(instance == null) {
            instance = new Apple();
        }
        return instance;
    }

    @Override
    public Celular constroiCelular(String modelo) {
        return switch (modelo) {
            case "IPhoneX" -> new IPhoneX();
            case "IPhoneS" -> new IPhoneS();
            default -> throw new IllegalArgumentException("Modelo desconhecido pela Apple: " + modelo);
        };
    }
}
