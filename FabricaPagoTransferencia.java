public class FabricaPagoTransferencia extends FabricaPago { protected PasarelaPago crearPasarela() { return new PasarelaTransferencia(); } }
