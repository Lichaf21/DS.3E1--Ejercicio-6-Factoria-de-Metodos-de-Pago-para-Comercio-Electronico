public class FabricaPagoTarjeta extends FabricaPago { protected PasarelaPago crearPasarela() { return new PasarelaTarjeta(); } }
