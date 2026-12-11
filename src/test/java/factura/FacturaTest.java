package factura;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FacturaTest {

    private ServicioPrecios precios;
    private Factura factura;

    @BeforeEach
    void preparar() {
        precios = mock(ServicioPrecios.class);
        when(precios.precioDe("CUADERNO")).thenReturn(2.50);
        when(precios.precioDe("MOCHILA")).thenReturn(30.00);
        factura = new Factura(precios);
    }

    @Test
    void subtotalMultiplicaCantidadPorPrecio() {
        factura.agregar("CUADERNO", 4);
        assertEquals(10.00, factura.subtotal(), 0.001);
    }

    @Test
    void ivaEsQuincePorCientoSinDescuento() {
        factura.agregar("MOCHILA", 2);
        assertEquals(9.00, factura.iva(), 0.001);
    }

    @Test
    void agregarCantidadCeroLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> factura.agregar("CUADERNO", 0));
    }

    @Test
    void agregarCantidadNegativaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> factura.agregar("CUADERNO", -2));
    }

    @Test
    void subtotalSumaVariosProductos() {
        factura.agregar("CUADERNO", 4);
        factura.agregar("MOCHILA", 3);
        assertEquals(100.00, factura.subtotal(), 0.001);
    }

    @Test
    void descuentoFueraDeRangoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> factura.aplicarDescuento(101));
        assertThrows(IllegalArgumentException.class, () -> factura.aplicarDescuento(-1));
    }

    @Test
    void totalConDiezPorCientoDescuentoAplicaAntesDeIva() {
        factura.agregar("CUADERNO", 4);
        factura.agregar("MOCHILA", 3);
        factura.aplicarDescuento(10);
        assertEquals(103.50, factura.total(), 0.001);
    }

    @Test
    void totalConCienPorCientoDescuentoEsCero() {
        factura.agregar("MOCHILA", 1);
        factura.aplicarDescuento(100);
        assertEquals(0.00, factura.total(), 0.001);
    }

    @Test
    void totalEnFacturaVaciaEsCero() {
        assertEquals(0.00, factura.total(), 0.001);
    }

    @Test
    void consultaElPrecioUnaSolaVezPorProducto() {
        factura.agregar("CUADERNO", 4);
        verify(precios, times(1)).precioDe("CUADERNO");
    }
}