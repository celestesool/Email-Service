package com.example.tecno_proyect.service;

import com.example.tecno_proyect.model.Persona;
import com.example.tecno_proyect.model.Client;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class EmailResponseService {

    private static final String SEPARATOR = "================================================";
    private static final String MINI_SEPARATOR = "------------------------";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    /**
     * Genera el encabezado estándar para todas las respuestas
     */
    private String generateHeader(String comando) {
        StringBuilder header = new StringBuilder();
        header.append(SEPARATOR).append("\n");
        header.append("    SISTEMA DE GESTIÓN - GRUPO 03SA\n");
        header.append("    Respuesta para comando: ").append(comando).append("\n");
        header.append("    Fecha: ").append(LocalDateTime.now().format(DATE_FORMATTER)).append("\n");
        header.append(SEPARATOR).append("\n\n");
        return header.toString();
    }

    /**
     * Formatea respuesta para listado de personas
     */
    public String formatListPersonasResponse(List<Persona> personas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));

        if (personas.isEmpty()) {
            response.append("📋 RESULTADO DEL LISTADO\n");
            response.append(MINI_SEPARATOR).append("\n");
            response.append(" No se encontraron personas en la base de datos.\n");
        } else {
            response.append(" LISTADO DE PERSONAS\n");
            response.append(MINI_SEPARATOR).append("\n");
            response.append("Total de registros encontrados: ").append(personas.size()).append("\n\n");

            int contador = 1;
            for (Persona persona : personas) {
                response.append(" PERSONA #").append(contador).append("\n");
                response.append("   • CI: ").append(persona.getCi()).append("\n");
                response.append("   • Nombre: ").append(persona.getNombre()).append(" ").append(persona.getApellido()).append("\n");
                response.append("   • Cargo: ").append(persona.getCargo()).append("\n");
                response.append("   • Teléfono: ").append(persona.getTelefono()).append("\n");
                response.append("   • Celular: ").append(persona.getCelular()).append("\n");
                response.append("   • Email: ").append(persona.getEmail()).append("\n");
                response.append("\n");
                contador++;
            }
        }
        return response.toString();
    }

    /**
     * Formatea respuesta para inserción exitosa de persona
     */
    public String formatInsertPersonaSuccess(Persona persona, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        
        response.append(" INSERCIÓN EXITOSA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("La persona ha sido registrada correctamente en el sistema.\n\n");
        
        response.append(" DATOS REGISTRADOS:\n");
        response.append("   • CI: ").append(persona.getCi()).append("\n");
        response.append("   • Nombre Completo: ").append(persona.getNombre()).append(" ").append(persona.getApellido()).append("\n");
        response.append("   • Cargo: ").append(persona.getCargo()).append("\n");
        response.append("   • Teléfono: ").append(persona.getTelefono()).append("\n");
        response.append("   • Celular: ").append(persona.getCelular()).append("\n");
        response.append("   • Email: ").append(persona.getEmail()).append("\n");

        return response.toString();
    }

    /**
     * Formatea respuesta para actualización exitosa de persona
     */
    public String formatUpdatePersonaSuccess(Persona persona, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        
        response.append(" ACTUALIZACIÓN EXITOSA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Los datos de la persona han sido actualizados correctamente.\n\n");
        
        response.append(" DATOS ACTUALIZADOS:\n");
        response.append("   • CI: ").append(persona.getCi()).append("\n");
        response.append("   • Nombre Completo: ").append(persona.getNombre()).append(" ").append(persona.getApellido()).append("\n");
        response.append("   • Cargo: ").append(persona.getCargo()).append("\n");
        response.append("   • Teléfono: ").append(persona.getTelefono()).append("\n");
        response.append("   • Celular: ").append(persona.getCelular()).append("\n");
        response.append("   • Email: ").append(persona.getEmail()).append("\n");

        return response.toString();
    }

    /**
     * Formatea respuesta para eliminación exitosa de persona
     */
    public String formatDeletePersonaSuccess(String ci, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        
        response.append(" ELIMINACIÓN EXITOSA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("La persona con CI: ").append(ci).append(" ha sido eliminada correctamente del sistema.\n");

        return response.toString();
    }

    /**
     * Formatea respuesta para búsqueda exitosa de persona
     */
    public String formatSearchPersonaSuccess(Persona persona, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        
        response.append(" BÚSQUEDA EXITOSA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Se encontró la persona solicitada:\n\n");
        
        response.append(" INFORMACIÓN PERSONAL:\n");
        response.append("   • CI: ").append(persona.getCi()).append("\n");
        response.append("   • Nombre Completo: ").append(persona.getNombre()).append(" ").append(persona.getApellido()).append("\n");
        response.append("   • Cargo: ").append(persona.getCargo()).append("\n");
        response.append("   • Teléfono: ").append(persona.getTelefono()).append("\n");
        response.append("   • Celular: ").append(persona.getCelular()).append("\n");
        response.append("   • Email: ").append(persona.getEmail()).append("\n");

        return response.toString();
    }

    /**
     * Formatea respuesta para búsqueda sin resultados de persona
     */
    public String formatSearchPersonaNotFound(String ci, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        
        response.append(" NO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("No se encontró ninguna persona con el CI: ").append(ci).append("\n");
        response.append("\n Verifique que el número de CI sea correcto y esté registrado en el sistema.\n");

        return response.toString();
    }

    /**
     * Formatea respuesta para listado de clientes
     */
    public String formatListClientesResponse(List<Client> clientes, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));

        if (clientes.isEmpty()) {
            response.append(" RESULTADO DEL LISTADO\n");
            response.append(MINI_SEPARATOR).append("\n");
            response.append(" No se encontraron clientes en la base de datos.\n");
        } else {
            response.append(" LISTADO DE CLIENTES\n");
            response.append(MINI_SEPARATOR).append("\n");
            response.append("Total de registros encontrados: ").append(clientes.size()).append("\n\n");

            int contador = 1;
            for (Client cliente : clientes) {
                response.append(" CLIENTE #").append(contador).append("\n");
                response.append("   • Nombre: ").append(cliente.getName()).append("\n");
                response.append("   • Email: ").append(cliente.getEmail()).append("\n");
                response.append("   • Teléfono: ").append(cliente.getPhone()).append("\n");
                response.append("   • Dirección: ").append(cliente.getAddress()).append("\n");
                response.append("\n");
                contador++;
            }
        }

        return response.toString();
    }

    /**
     * Formatea respuesta para inserción exitosa de cliente
     */
    public String formatInsertClienteSuccess(Client cliente, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        
        response.append(" INSERCIÓN EXITOSA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("El cliente ha sido registrado correctamente en el sistema.\n\n");
        
        response.append(" DATOS REGISTRADOS:\n");
        response.append("   • Nombre: ").append(cliente.getName()).append("\n");
        response.append("   • Email: ").append(cliente.getEmail()).append("\n");
        response.append("   • Teléfono: ").append(cliente.getPhone()).append("\n");
        response.append("   • Dirección: ").append(cliente.getAddress()).append("\n");

        return response.toString();
    }

    /**
     * Formatea respuesta para errores
     */
    public String formatErrorResponse(String error, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        
        response.append(" ERROR EN LA OPERACIÓN\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Se produjo un error al procesar su solicitud:\n\n");
        response.append(" Detalle del error:\n");
        response.append("   ").append(error).append("\n\n");
        
        response.append(" AYUDA:\n");
        response.append("   • Verifique que todos los parámetros sean correctos\n");
        response.append("   • Asegúrese de usar el formato correcto del comando\n");
        response.append("   • Contacte al administrador si el problema persiste\n");

        return response.toString();
    }

    /**
     * Formatea respuesta para comandos no reconocidos
     */
    public String formatUnknownCommandResponse(String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader("COMANDO NO RECONOCIDO"));
        
        response.append(" COMANDO NO VÁLIDO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("El comando '").append(command).append("' no es reconocido por el sistema.\n\n");
        
        response.append(" COMANDOS DISPONIBLES:\n\n");
        response.append(" GESTIÓN DE PERSONAS:\n");
        response.append("   • LISPER[\"*\"] - Listar todas las personas\n");
        response.append("   • INSPER[\"ci\",\"nombre\",\"apellido\",\"cargo\",\"telefono\",\"celular\",\"email\"]\n");
        response.append("   • UPDPER[\"ci\",\"nombre\",\"apellido\",\"cargo\",\"telefono\",\"celular\",\"email\"]\n");
        response.append("   • DELPER[\"ci\"] - Eliminar persona\n");
        response.append("   • BUSPER[\"ci\"] - Buscar persona por CI\n\n");
        
        response.append(" GESTIÓN DE CLIENTES:\n");
        response.append("   • LISCLI[\"*\"] - Listar todos los clientes\n");
        response.append("   • INSCLI[\"nombre\",\"email\",\"telefono\",\"direccion\"]\n\n");
        
        response.append(" NOTA: Todos los parámetros deben ir entre comillas dobles.\n");

        return response.toString();
    }

    /**
     * Formatea respuesta para parámetros insuficientes
     */
    public String formatInsufficientParametersResponse(String command, String expectedFormat) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        
        response.append(" PARÁMETROS INSUFICIENTES\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("El comando no tiene los parámetros necesarios.\n\n");
        
        response.append(" Formato correcto:\n");
        response.append("   ").append(expectedFormat).append("\n\n");
        
        response.append(" EJEMPLO:\n");
        if (command.startsWith("INSPER")) {
            response.append("   INSPER[\"12345678\",\"Juan\",\"Pérez\",\"Gerente\",\"2234567\",\"70123456\",\"juan@email.com\"]\n");
        } else if (command.startsWith("INSCLI")) {
            response.append("   INSCLI[\"Empresa ABC\",\"contacto@empresa.com\",\"2345678\",\"Av. Principal 123\"]\n");
        } else if (command.startsWith("BUSPER")) {
            response.append("   BUSPER[\"12345678\"]\n");
        } else if (command.startsWith("DELPER")) {
            response.append("   DELPER[\"12345678\"]\n");
        }

        return response.toString();
    }

    // Métodos para clientes adicionales
    public String formatSearchClienteSuccess(Client cliente, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" BÚSQUEDA EXITOSA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("   • Nombre: ").append(cliente.getName()).append("\n");
        response.append("   • Email: ").append(cliente.getEmail()).append("\n");
        response.append("   • Teléfono: ").append(cliente.getPhone()).append("\n");
        response.append("   • Dirección: ").append(cliente.getAddress()).append("\n");
        return response.toString();
    }

    public String formatSearchClienteNotFound(String identificador, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" NO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("No se encontró cliente con identificador: ").append(identificador).append("\n");
        return response.toString();
    }

    public String formatUpdateClienteSuccess(Client cliente, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" ACTUALIZACIÓN EXITOSA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("   • Nombre: ").append(cliente.getName()).append("\n");
        response.append("   • Email: ").append(cliente.getEmail()).append("\n");
        response.append("   • Teléfono: ").append(cliente.getPhone()).append("\n");
        response.append("   • Dirección: ").append(cliente.getAddress()).append("\n");
        return response.toString();
    }

    public String formatDeleteClienteSuccess(String identificador, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" ELIMINACIÓN EXITOSA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("El cliente '").append(identificador).append("' ha sido eliminado correctamente.\n");
        return response.toString();
    }

    public String formatListClientesConProyectosResponse(List<Client> clientes, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" CLIENTES CON PROYECTOS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(clientes.size()).append("\n\n");
        for (Client cliente : clientes) {
            response.append("   • ").append(cliente.getName()).append(" (").append(cliente.getEmail()).append(")\n");
        }
        return response.toString();
    }

    public String formatEstadisticasClientesResponse(String estadisticas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" ESTADÍSTICAS DE CLIENTES\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append(estadisticas).append("\n");
        return response.toString();
    }

    // Métodos para tareas
    public String formatListTareasResponse(List<?> tareas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" LISTADO DE TAREAS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(tareas.size()).append("\n");
        return response.toString();
    }

    public String formatSearchTareaSuccess(Object tarea, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TAREA ENCONTRADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append(tarea.toString()).append("\n");
        return response.toString();
    }

    public String formatSearchTareaNotFound(Long id, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TAREA NO ENCONTRADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("No se encontró tarea con ID: ").append(id).append("\n");
        return response.toString();
    }

    public String formatInsertTareaSuccess(Object tarea, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TAREA INSERTADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatUpdateTareaSuccess(Object tarea, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TAREA ACTUALIZADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatDeleteTareaSuccess(Long id, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TAREA ELIMINADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Tarea con ID ").append(id).append(" eliminada.\n");
        return response.toString();
    }

    public String formatListTareasPorCronogramaResponse(List<?> tareas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TAREAS POR CRONOGRAMA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(tareas.size()).append("\n");
        return response.toString();
    }

    public String formatListTareasPorUsuarioResponse(List<?> tareas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TAREAS POR USUARIO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(tareas.size()).append("\n");
        return response.toString();
    }

    public String formatListTareasActivasResponse(List<?> tareas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TAREAS ACTIVAS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(tareas.size()).append("\n");
        return response.toString();
    }

    public String formatListTareasCompletadasResponse(List<?> tareas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TAREAS COMPLETADAS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(tareas.size()).append("\n");
        return response.toString();
    }

    public String formatListTareasPendientesResponse(List<?> tareas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TAREAS PENDIENTES\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(tareas.size()).append("\n");
        return response.toString();
    }

    // Métodos genéricos para otros modelos
    public String formatListCronogramasResponse(List<?> cronogramas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" CRONOGRAMAS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(cronogramas.size()).append("\n");
        return response.toString();
    }

    public String formatSearchCronogramaSuccess(Object cronograma, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" CRONOGRAMA ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatSearchCronogramaNotFound(Long id, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" CRONOGRAMA NO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("No se encontró cronograma con ID: ").append(id).append("\n");
        return response.toString();
    }

    public String formatInsertCronogramaSuccess(Object cronograma, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" CRONOGRAMA INSERTADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatUpdateCronogramaSuccess(Object cronograma, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" CRONOGRAMA ACTUALIZADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatListCronogramasPorProyectoResponse(List<?> cronogramas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" CRONOGRAMAS POR PROYECTO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(cronogramas.size()).append("\n");
        return response.toString();
    }

    public String formatListCronogramasPorUsuarioResponse(List<?> cronogramas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" CRONOGRAMAS POR USUARIO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(cronogramas.size()).append("\n");
        return response.toString();
    }

    public String formatListCronogramasActivosResponse(List<?> cronogramas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" CRONOGRAMAS ACTIVOS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(cronogramas.size()).append("\n");
        return response.toString();
    }

    public String formatListCronogramasCompletadosResponse(List<?> cronogramas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" CRONOGRAMAS COMPLETADOS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(cronogramas.size()).append("\n");
        return response.toString();
    }

    public String formatListProyectosResponse(List<?> proyectos, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PROYECTOS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(proyectos.size()).append("\n");
        return response.toString();
    }

    public String formatInsertProyectoSuccess(Object proyecto, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PROYECTO INSERTADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatSearchProyectoSuccess(Object proyecto, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PROYECTO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatSearchProyectoNotFound(String nombre, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PROYECTO NO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("No se encontró proyecto: ").append(nombre).append("\n");
        return response.toString();
    }

    public String formatUpdateProyectoSuccess(Object proyecto, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PROYECTO ACTUALIZADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatListProyectosPorClienteResponse(List<?> proyectos, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PROYECTOS POR CLIENTE\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(proyectos.size()).append("\n");
        return response.toString();
    }

    public String formatListProyectosPorUsuarioResponse(List<?> proyectos, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PROYECTOS POR USUARIO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(proyectos.size()).append("\n");
        return response.toString();
    }

    public String formatListProyectosPorEstadoResponse(List<?> proyectos, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PROYECTOS POR ESTADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(proyectos.size()).append("\n");
        return response.toString();
    }

    public String formatEstadisticasProyectosResponse(String estadisticas, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" ESTADÍSTICAS DE PROYECTOS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append(estadisticas).append("\n");
        return response.toString();
    }

    // Métodos para usuarios
    public String formatListUsuariosResponse(List<?> usuarios, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" USUARIOS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(usuarios.size()).append("\n");
        return response.toString();
    }

    public String formatSearchUsuarioSuccess(Object usuario, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" USUARIO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatSearchUsuarioNotFound(String identificador, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" USUARIO NO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("No se encontró usuario: ").append(identificador).append("\n");
        return response.toString();
    }

    public String formatInsertUsuarioSuccess(Object usuario, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" USUARIO INSERTADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatUpdateUsuarioSuccess(Object usuario, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" USUARIO ACTUALIZADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatDeleteUsuarioSuccess(String identificador, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" USUARIO ELIMINADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Usuario '").append(identificador).append("' eliminado.\n");
        return response.toString();
    }

    public String formatListUsuariosPorRolResponse(List<?> usuarios, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" USUARIOS POR ROL\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(usuarios.size()).append("\n");
        return response.toString();
    }

    // Métodos para cotizaciones
    public String formatListCotizacionesResponse(List<?> cotizaciones, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" COTIZACIONES\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(cotizaciones.size()).append("\n");
        return response.toString();
    }

    public String formatSearchCotizacionSuccess(Object cotizacion, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" COTIZACIÓN ENCONTRADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatSearchCotizacionNotFound(Long id, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" COTIZACIÓN NO ENCONTRADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("No se encontró cotización con ID: ").append(id).append("\n");
        return response.toString();
    }

    public String formatInsertCotizacionSuccess(Object cotizacion, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" COTIZACIÓN INSERTADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatUpdateCotizacionSuccess(Object cotizacion, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" COTIZACIÓN ACTUALIZADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatDeleteCotizacionSuccess(Long id, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" COTIZACIÓN ELIMINADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Cotización con ID ").append(id).append(" eliminada.\n");
        return response.toString();
    }

    public String formatListCotizacionesPorProyectoResponse(List<?> cotizaciones, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" COTIZACIONES POR PROYECTO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(cotizaciones.size()).append("\n");
        return response.toString();
    }

    public String formatListCotizacionesPorUsuarioResponse(List<?> cotizaciones, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" COTIZACIONES POR USUARIO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(cotizaciones.size()).append("\n");
        return response.toString();
    }

    public String formatListCotizacionesPorTipoMetroResponse(List<?> cotizaciones, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" COTIZACIONES POR TIPO METRO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(cotizaciones.size()).append("\n");
        return response.toString();
    }

    public String formatTotalCotizacionesAprobadasResponse(java.math.BigDecimal total, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TOTAL COTIZACIONES APROBADAS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(total).append("\n");
        return response.toString();
    }

    public String formatCalcularTotalCotizacionResponse(java.math.BigDecimal total, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" CÁLCULO TOTAL COTIZACIÓN\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(total).append("\n");
        return response.toString();
    }

    public String formatAprobarCotizacionSuccess(Object cotizacion, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" COTIZACIÓN APROBADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatRechazarCotizacionSuccess(Object cotizacion, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" COTIZACIÓN RECHAZADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    // Métodos para diseños
    public String formatListDisenosResponse(List<?> disenos, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISEÑOS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(disenos.size()).append("\n");
        return response.toString();
    }

    public String formatSearchDisenoSuccess(Object diseno, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISEÑO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatSearchDisenoNotFound(Long id, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISEÑO NO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("No se encontró diseño con ID: ").append(id).append("\n");
        return response.toString();
    }

    public String formatInsertDisenoSuccess(Object diseno, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISEÑO INSERTADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatUpdateDisenoSuccess(Object diseno, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISEÑO ACTUALIZADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatDeleteDisenoSuccess(Long id, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISEÑO ELIMINADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Diseño con ID ").append(id).append(" eliminado.\n");
        return response.toString();
    }

    public String formatListDisenosPorUsuarioResponse(List<?> disenos, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISEÑOS POR USUARIO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(disenos.size()).append("\n");
        return response.toString();
    }

    public String formatListDisenosAprobadosResponse(List<?> disenos, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISEÑOS APROBADOS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(disenos.size()).append("\n");
        return response.toString();
    }

    public String formatAprobarDisenoSuccess(Object diseno, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISEÑO APROBADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatRechazarDisenoSuccess(Object diseno, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISEÑO RECHAZADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatListDisenosAprobadosPorUsuarioResponse(List<?> disenos, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISEÑOS APROBADOS POR USUARIO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(disenos.size()).append("\n");
        return response.toString();
    }

    public String formatListDisenosPendientesPorUsuarioResponse(List<?> disenos, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISEÑOS PENDIENTES POR USUARIO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(disenos.size()).append("\n");
        return response.toString();
    }

    public String formatListPlanesPagoResponse(List<?> planesPago, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PLANES DE PAGO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(planesPago.size()).append("\n");
        return response.toString();
    }

    public String formatSearchPlanPagoSuccess(Object planPago, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PLAN DE PAGO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatSearchPlanPagoNotFound(Object identificador, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PLAN DE PAGO NO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("No se encontró plan de pago: ").append(identificador).append("\n");
        return response.toString();
    }

    public String formatInsertPlanPagoSuccess(Object planPago, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PLAN DE PAGO INSERTADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatUpdatePlanPagoSuccess(Object planPago, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PLAN DE PAGO ACTUALIZADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatListPlanesPagoPorEstadoResponse(List<?> planesPago, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PLANES DE PAGO POR ESTADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(planesPago.size()).append("\n");
        return response.toString();
    }

    public String formatTotalDeudaPendienteResponse(java.math.BigDecimal totalDeuda, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TOTAL DEUDA PENDIENTE\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(totalDeuda).append("\n");
        return response.toString();
    }

    public String formatTotalPagadoResponse(java.math.BigDecimal totalPagado, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TOTAL PAGADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(totalPagado).append("\n");
        return response.toString();
    }

    public String formatUpdateDeudaTotalSuccess(Object planPago, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DEUDA TOTAL ACTUALIZADA\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatCalcularPorcentajePagoResponse(java.math.BigDecimal porcentaje, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PORCENTAJE DE PAGO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Porcentaje: ").append(porcentaje).append("%\n");
        return response.toString();
    }

    public String formatCambiarEstadoSuccess(Object planPago, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" ESTADO CAMBIADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatListPagosResponse(List<?> pagos, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PAGOS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(pagos.size()).append("\n");
        return response.toString();
    }

    public String formatSearchPagoSuccess(Object pago, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PAGO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatSearchPagoNotFound(Long id, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PAGO NO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("No se encontró pago con ID: ").append(id).append("\n");
        return response.toString();
    }

    public String formatInsertPagoSuccess(Object pago, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PAGO INSERTADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatUpdatePagoSuccess(Object pago, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PAGO ACTUALIZADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatListPagosPorClienteResponse(List<?> pagos, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PAGOS POR CLIENTE\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(pagos.size()).append("\n");
        return response.toString();
    }

    public String formatTotalPagadoPorClienteResponse(java.math.BigDecimal totalPagado, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" TOTAL PAGADO POR CLIENTE\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(totalPagado).append("\n");
        return response.toString();
    }

    public String formatPlanPagoTienePagosResponse(boolean tienePagos, Long idPayPlan, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PLAN TIENE PAGOS\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Plan ID: ").append(idPayPlan).append(" | Tiene pagos: ").append(tienePagos).append("\n");
        return response.toString();
    }

    public String formatContarPagosPorPlanPagoResponse(long cantidadPagos, Long idPayPlan, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" CANTIDAD DE PAGOS POR PLAN\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Plan ID: ").append(idPayPlan).append(" | Cantidad: ").append(cantidadPagos).append("\n");
        return response.toString();
    }

    public String formatListMaterialesResponse(List<?> materiales, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" MATERIALES\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(materiales.size()).append("\n");
        return response.toString();
    }

    public String formatSearchMaterialSuccess(Object material, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" MATERIAL ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatSearchMaterialNotFound(String nombre, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" MATERIAL NO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("No se encontró material: ").append(nombre).append("\n");
        return response.toString();
    }

    public String formatInsertMaterialSuccess(Object material, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" MATERIAL INSERTADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatUpdateMaterialSuccess(Object material, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" MATERIAL ACTUALIZADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatListMaterialesPorTipoResponse(List<?> materiales, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" MATERIALES POR TIPO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(materiales.size()).append("\n");
        return response.toString();
    }

    public String formatUpdatePrecioMaterialSuccess(Object material, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PRECIO DEL MATERIAL ACTUALIZADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatUpdateStockMaterialSuccess(Object material, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" STOCK DEL MATERIAL ACTUALIZADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatReducirStockMaterialSuccess(Object material, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" STOCK DEL MATERIAL REDUCIDO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatAumentarStockMaterialSuccess(Object material, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" STOCK DEL MATERIAL AUMENTADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatVerificarDisponibilidadMaterialResponse(boolean disponible, String material, Integer cantidad, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" DISPONIBILIDAD DE MATERIAL\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Material: ").append(material).append(" | Cantidad: ").append(cantidad).append(" | Disponible: ").append(disponible).append("\n");
        return response.toString();
    }

    public String formatListMaterialesProyectoResponse(List<?> materialesProyecto, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" MATERIALES DE PROYECTO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(materialesProyecto.size()).append("\n");
        return response.toString();
    }

    public String formatSearchMaterialProyectoSuccess(Object materialProyecto, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" MATERIAL PROYECTO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatSearchMaterialProyectoNotFound(Long id, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" MATERIAL PROYECTO NO ENCONTRADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("No se encontró material proyecto con ID: ").append(id).append("\n");
        return response.toString();
    }

    public String formatInsertMaterialProyectoSuccess(Object materialProyecto, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" MATERIAL PROYECTO INSERTADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatUpdateMaterialProyectoSuccess(Object materialProyecto, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" MATERIAL PROYECTO ACTUALIZADO\n");
        response.append(MINI_SEPARATOR).append("\n");
        return response.toString();
    }

    public String formatListMaterialesPorProyectoResponse(List<?> materialesProyecto, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" MATERIALES POR PROYECTO\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(materialesProyecto.size()).append("\n");
        return response.toString();
    }

    public String formatListProyectosPorMaterialResponse(List<?> proyectosMaterial, String command) {
        StringBuilder response = new StringBuilder();
        response.append(generateHeader(command));
        response.append(" PROYECTOS POR MATERIAL\n");
        response.append(MINI_SEPARATOR).append("\n");
        response.append("Total: ").append(proyectosMaterial.size()).append("\n");
        return response.toString();
    }
}