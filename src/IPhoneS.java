public class IPhoneS implements Celular{
    @Override
    public void fazLigacao() {
        System.out.println("Realizando ligação com o modelo IphoneS...");
    }

    @Override
    public void tiraFoto() {
        System.out.println("Tirando uma fotografia com o modelo IphoneS...");
    }
}
