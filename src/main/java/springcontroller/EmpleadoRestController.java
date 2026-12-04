package springcontroller;

import modelo.Empleado;
import facade.EmpresaFacade;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class EmpleadoRestController {

    private final EmpresaFacade empresa = new EmpresaFacade();

    @GetMapping("/empleados")
    public List<Empleado> obtenerEmpleados() throws SQLException {
        return empresa.obtenerEmpleados();
    }
}