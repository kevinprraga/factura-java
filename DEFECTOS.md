# Defectos encontrados en Factura 
 
- `agregarCantidadCeroLanzaExcepcion` / `agregarCantidadNegativaLanzaExcepcion`: `agregar(codigo, cantidad)` permite cantidades menores a 1 (0 o -2) sin lanzar `IllegalArgumentException`, incumpliendo la regla R1. 
- `totalConDiezPorCientoDescuentoAplicaAntesDeIva` / `totalConCienPorCientoDescuentoEsCero`: `total()` calcula el IVA antes de aplicar el descuento (por ejemplo, con subtotal 100 y 10 %% de descuento da 105,00 en lugar de 103,50), incumpliendo las reglas R4 y R6.
