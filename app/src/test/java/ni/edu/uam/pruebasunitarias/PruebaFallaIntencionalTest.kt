package ni.edu.uam.pruebasunitarias

import org.junit.Assert.assertEquals
import org.junit.Test

class PruebaFallaIntencionalTest {

    @Test
    fun pruebaQueFallaIntencionalmente() {
        val calculadora = Calculadora()

        val resultado = calculadora.sumar(5, 3)

        assertEquals(10, resultado)
    }
}