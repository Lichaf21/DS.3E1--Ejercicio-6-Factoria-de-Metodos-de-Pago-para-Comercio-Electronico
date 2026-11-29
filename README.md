# DS.3E1--Ejercicio-6-Factoria-de-Metodos-de-Pago-para-Comercio-Electronico

**Explicación y Razonamiento de la Solución:**

&gt; **Razonamiento:** Para procesar transacciones monetarias dinámicamente según el medio de pago seleccionado y validar montos mínimos sin acoplar la plataforma de e-commerce, se aplica **Factory Method**:

* **Interfaz de Producto (** **PasarelaPago** **):** Declara el contrato común de cobro que procesa la orden y retorna un `ComprobanteTransaccion`.
* **Productos Concretos (** **PagoTarjetaCredito** **,** **PagoTransferenciaBancaria** **,** **PagoMonederoDigital** **):** Implementan las reglas particulares de recargos y validaciones técnicas de cada canal financiero.
* **Creador Abstracto (** **FabricaPasarelaPago** **):** Define el método de fábrica `crearPasarela()` y un método de plantilla (`procesarOrden()`) que valida que el monto de la compra cumpla con el mínimo exigido por la pasarela seleccionada antes de ejecutar el cobro.
* **Creadores Concretos:** Instancian y configuran polimórficamente el conector correspondiente al medio elegido por el cliente.

* <img width="1280" height="226" alt="captura" src="https://github.com/user-attachments/assets/60126c13-1319-4f56-b7b4-3a751fb9e961" />
