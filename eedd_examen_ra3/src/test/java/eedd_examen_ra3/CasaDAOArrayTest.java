package eedd_examen_ra3;

import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import eedd.ra3.hogwarts.dao.impl.CasaDaoArray;
import eedd.ra3.hogwarts.vo.Casa;


/**
*
* CasaDAOArrayTest: Clase que realiza ....
* @author David Rodríguez García - IES Virgen de la Paloma
* @date 14 abr 2026
*
*
*/
public class CasaDAOArrayTest {
	
	private CasaDaoArray casaDao;

    @BeforeEach
    void setUp() {
        // Inicializamos el DAO antes de cada test para tener los datos limpios
        casaDao = new CasaDaoArray();
    }

    @Test
    void testObtenerCasaPorNombreExiste() {
        // CASO 1: Devuelve la casa correcta cuando el nombre existe ("Gryffindor")
      
        Casa resultado = casaDao.obtenerCasaPorNombre("Gryffindor");
        
        assertNotNull(resultado, "La casa Gryffindor debería existir");
        assertEquals("Gryffindor", resultado.getNombre());
        assertEquals(1, resultado.getIdentificador());
    }

    @Test
    void testObtenerCasaPorNombreCaseInsensitive() {
        // CASO 2: La búsqueda no distingue entre mayúsculas y minúsculas
        // "gryffindor" devuelve el mismo resultado que "Gryffindor"
        // Fuente: [cite: 1, 2]
        Casa resultado = casaDao.obtenerCasaPorNombre("gryffindor");
        
        assertNotNull(resultado, "Debería encontrar la casa incluso si el texto está en minúsculas");
        assertEquals("Gryffindor", resultado.getNombre());
    }

    @Test
    void testObtenerCasaPorNombreNoExiste() {
        // CASO 3: Devuelve null cuando el nombre no corresponde a ninguna casa existente
        // Fuente: [cite: 1, 2]
        Casa resultado = casaDao.obtenerCasaPorNombre("Voldemort");
        
        assertNull(resultado, "Debería devolver null para una casa que no existe en el sistema");
    }
}
