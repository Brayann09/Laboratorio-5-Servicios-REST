package co.edu.uniandes.csw.mueblesdelosalpes.servicios;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Mueble;
import co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces.IServicioCarritoMockRemote;
import java.util.List;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.PathParam;


/**
 *
 * @author Brayan Albornoz
 */

@Path("/carroCompras")
@Stateless
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CarroComprasService {

    @EJB
    private IServicioCarritoMockRemote carroEjb;

    // POST - Agregar muebles
    @POST
    @Path("/agregar")
    public List<Mueble> agregarMuebles(List<Mueble> mb) {
        for (Mueble mueble : mb) {
            carroEjb.agregarItem(mueble);
        }
        return carroEjb.getInventario();
    }

    // DELETE - Eliminar mueble por referencia
    @DELETE
    @Path("/eliminar/{referencia}")
    public void eliminarMueble(@PathParam("referencia") Long referencia) {

        Mueble mueble = new Mueble();
        mueble.setReferencia(referencia);

        carroEjb.removerItem(mueble, true);
    }

    // GET - Obtener todos los muebles
    @GET
    @Path("/muebles")
    public List<Mueble> getTodosLosMuebles() {
        return carroEjb.getInventario();
    }

    // PUT - Actualizar carrito completo
    @PUT
    @Path("/actualizar")
    public List<Mueble> actualizarMuebles(List<Mueble> muebles) {

        carroEjb.limpiarLista();

        for (Mueble mueble : muebles) {
            carroEjb.agregarItem(mueble);
        }

        return carroEjb.getInventario();
    }
}