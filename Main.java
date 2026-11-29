public class Main {
    public static void main(String[] args) {
        FabricaPago tarjeta = new FabricaPagoTarjeta();
        FabricaPago transferencia = new FabricaPagoTransferencia();
        System.out.println(tarjeta.construir(250).cobrar(250));
        System.out.println(transferencia.construir(300).cobrar(300));
    }
}
