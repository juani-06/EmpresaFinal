package springcontroller;

import facade.EmpresaFacade;
import modelo.Empleado;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import modelo.Empleado;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import exceptions.DatosNoCorrectos;

import java.sql.SQLException;
import java.util.List;

@Controller
@RequestMapping("/spring")
public class EmpleadoController {

    private final EmpresaFacade empresa = new EmpresaFacade();

    @GetMapping("/empleados")
    public String listarEmpleados(Model model) throws SQLException {

        List<Empleado> empleados = empresa.obtenerEmpleados();

        model.addAttribute("empleados", empleados);

        return "empleados";
    }

    @GetMapping("/alta")
    public String mostrarAlta() {
        return "altaEmpleado";
    }

    @GetMapping("/buscar")
    public String mostrarBusqueda() {
        return "buscarEmpleados";
    }

    @GetMapping("/salario")
    public String mostrarSalario() {
        return "salario";
    }


    @PostMapping("/alta")
    public String altaEmpleado(
            @RequestParam("nombre") String nombre,
            @RequestParam("dni") String dni,
            @RequestParam("sexo") char sexo,
            @RequestParam("categoria") int categoria,
            @RequestParam("anyos") int anyos,
            Model model) {

        try {
            Empleado empleado = new Empleado(
                    nombre, dni, sexo, categoria, anyos
            );

            empresa.altaEmpleadoConNomina(empleado);

            model.addAttribute("mensaje", "Empleado dado de alta correctamente.");

        } catch (DatosNoCorrectos e) {
            model.addAttribute("mensaje", e.getMessage());

        } catch (Exception e) {
            model.addAttribute("mensaje", "Error al dar de alta el empleado.");
        }

        return "resultadoAlta";
    }


    @PostMapping("/buscar")
    public String buscarEmpleados(
            @RequestParam(value = "dni", required = false, defaultValue = "") String dni,
            @RequestParam(value = "nombre", required = false, defaultValue = "") String nombre,
            @RequestParam(value = "sexo", required = false, defaultValue = "") String sexo,
            @RequestParam(value = "categoria", required = false, defaultValue = "") String categoria,
            @RequestParam(value = "anyos", required = false, defaultValue = "") String anyos,
            Model model) {

        try {
            List<Empleado> empleados = empresa.buscarEmpleados(
                    dni, nombre, sexo, categoria, anyos
            );

            model.addAttribute("empleados", empleados);

        } catch (Exception e) {
            model.addAttribute("mensaje", e.getMessage());
        }

        return "resultadosBusqueda";
    }

    @PostMapping("/salario")
    public String consultarSalario(
            @RequestParam("dni") String dni,
            Model model) {

        try {
            double sueldo = empresa.obtenerSueldo(dni);

            model.addAttribute("dni", dni);
            model.addAttribute("sueldo", sueldo);

        } catch (Exception e) {
            model.addAttribute("mensaje", "Error al consultar el salario.");
        }

        return "resultadoSalario";
    }

    @PostMapping("/eliminar")
    public String eliminarEmpleado(
            @RequestParam("dni") String dni) {

        try {
            empresa.eliminarEmpleado(dni);
            return "redirect:/spring/empleados?eliminado=si";

        } catch (Exception e) {
            return "redirect:/spring/empleados?error=dni";
        }
    }


}