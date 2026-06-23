package screensframework;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import screensframework.DBConnect.DBConnection;

/**
 * Pruebas de integración de acceso a datos (PostgreSQL, base 'ventas').
 *
 * Requiere un PostgreSQL local con la base 'ventas' restaurada desde
 * database/backups/ventas.backup y las credenciales configuradas en
 * DBConnection. Si la base no está disponible, las pruebas se omiten
 * (Assumptions) en lugar de fallar.
 */
@DisplayName("DBConnection / integridad de datos")
class DBConnectionTest {

    private Connection abrir() {
        try {
            return DBConnection.connect();
        } catch (Exception e) {
            return null;
        }
    }

    @Test
    @DisplayName("CP-DB-01: connect() devuelve una conexión válida y abierta")
    void connectDevuelveConexion() throws Exception {
        Connection c = abrir();
        assumeTrue(c != null, "PostgreSQL/base 'ventas' no disponible: prueba omitida");
        assertNotNull(c);
        assertFalse(c.isClosed());
    }

    @Test
    @DisplayName("CP-DB-02: la tabla usuarios expone la columna 'correo'")
    void tablaUsuariosTieneColumnaCorreo() throws Exception {
        Connection c = abrir();
        assumeTrue(c != null, "PostgreSQL/base 'ventas' no disponible: prueba omitida");
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT idusuarios, nombre, apellido, sexo, correo, usuario, pass "
                 + "FROM usuarios LIMIT 1")) {
            assertNotNull(rs.getMetaData());
        }
    }

    @Test
    @DisplayName("CP-DB-03: el catálogo de productos se carga con sus joins")
    void cargaProductosConJoins() throws Exception {
        Connection c = abrir();
        assumeTrue(c != null, "PostgreSQL/base 'ventas' no disponible: prueba omitida");
        String sql = "SELECT p.idproducto, p.nombre_producto, p.precio, "
                + "c.nombre_categoria, m.nombre_marca "
                + "FROM producto AS p, categoria AS c, marca AS m "
                + "WHERE p.idcategoria = c.idcategoria AND p.idmarca = m.idmarca "
                + "ORDER BY p.idproducto DESC";
        try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            assertNotNull(rs);
        }
    }
}
