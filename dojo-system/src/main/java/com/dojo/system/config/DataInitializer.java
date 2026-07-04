package com.dojo.system.config;

import com.dojo.system.entity.*;
import com.dojo.system.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepositorio usuarioRepositorio;
    private final CinturonRepositorio cinturonRepositorio;
    private final HorarioRepositorio horarioRepositorio;
    private final SedeRepositorio sedeRepositorio;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepositorio usuarioRepositorio, CinturonRepositorio cinturonRepositorio,
                           HorarioRepositorio horarioRepositorio, SedeRepositorio sedeRepositorio,
                           @Lazy PasswordEncoder passwordEncoder) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.cinturonRepositorio = cinturonRepositorio;
        this.horarioRepositorio = horarioRepositorio;
        this.sedeRepositorio = sedeRepositorio;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        crearSedes();
        crearDirector();
        crearCinturones();
        crearInstructoresYHorarios();
    }

    private void crearSedes() {
        if (sedeRepositorio.count() == 0) {
            sedeRepositorio.save(Sede.builder().nombre("Sede Central").direccion("Av. Principal 123").telefono("01-1234567").build());
            sedeRepositorio.save(Sede.builder().nombre("Sede Norte").direccion("Av. Norte 456").telefono("01-2345678").build());
            sedeRepositorio.save(Sede.builder().nombre("Sede Sur").direccion("Av. Sur 789").telefono("01-3456789").build());
        }
    }

    private void crearDirector() {
        if (!usuarioRepositorio.existsByEmail("director@dojo.com")) {
            usuarioRepositorio.save(Usuario.builder()
                .dni("00000001").nombres("Director").apellidos("Dojo")
                .email("director@dojo.com").contrasena(passwordEncoder.encode("director123"))
                .telefono("999000001").rol(Rol.DIRECTOR).activo(true).build());
        }
    }

    private void crearCinturones() {
        if (cinturonRepositorio.count() == 0) {
            String[][] cinturones = {
                {"Blanco","#FFFFFF","1","Principiante"},{"Amarillo","#FFD700","2","Básico"},
                {"Naranja","#FF8C00","3","Intermedio bajo"},{"Verde","#228B22","4","Intermedio"},
                {"Azul","#1E90FF","5","Intermedio avanzado"},{"Morado","#8B008B","6","Avanzado"},
                {"Rojo","#DC143C","7","Alto avanzado"},{"Marrón","#8B4513","8","Pre-negro"},
                {"Negro","#000000","9","Dan"}
            };
            for (String[] c : cinturones)
                cinturonRepositorio.save(Cinturon.builder()
                    .nombre(c[0]).color(c[1]).orden(Integer.parseInt(c[2])).descripcion(c[3]).build());
        }
    }

    private void crearInstructoresYHorarios() {
        if (horarioRepositorio.count() > 0) return;

        Sede central = sedeRepositorio.findAll().stream().filter(s -> s.getNombre().contains("Central")).findFirst().orElse(null);
        Sede norte   = sedeRepositorio.findAll().stream().filter(s -> s.getNombre().contains("Norte")).findFirst().orElse(null);
        Sede sur     = sedeRepositorio.findAll().stream().filter(s -> s.getNombre().contains("Sur")).findFirst().orElse(null);
        if (central == null || norte == null || sur == null) return;

        // Instructores Sede Central
        Usuario ic1 = crearInstructor("10000001","Carlos","Mendoza","instructor.central1@dojo.com","999001001", central);
        Usuario ic2 = crearInstructor("10000002","Sofia","Torres","instructor.central2@dojo.com","999001002", central);
        // Instructores Sede Norte
        Usuario in1 = crearInstructor("10000003","Miguel","Quispe","instructor.norte1@dojo.com","999002001", norte);
        Usuario in2 = crearInstructor("10000004","Ana","Flores","instructor.norte2@dojo.com","999002002", norte);
        // Instructores Sede Sur
        Usuario is1 = crearInstructor("10000005","Luis","Paredes","instructor.sur1@dojo.com","999003001", sur);
        Usuario is2 = crearInstructor("10000006","Maria","Chavez","instructor.sur2@dojo.com","999003002", sur);

        // Bloques Sede Central (L-M-V: B1,B2,B3 / M-J: B4,B5,B6 / SAB: B7)
        crearBloque("Bloque 1","Lunes,Miercoles,Viernes","16:00","18:00",ic1,central,"Entrenamiento técnico");
        crearBloque("Bloque 2","Lunes,Miercoles,Viernes","18:00","20:00",ic1,central,"Sparring y kata");
        crearBloque("Bloque 3","Lunes,Miercoles,Viernes","20:00","21:00",ic2,central,"Avanzados");
        crearBloque("Bloque 4","Martes,Jueves","16:00","18:00",ic2,central,"Entrenamiento técnico");
        crearBloque("Bloque 5","Martes,Jueves","18:00","20:00",ic1,central,"Sparring y kata");
        crearBloque("Bloque 6","Martes,Jueves","20:00","21:00",ic2,central,"Avanzados");
        crearBloque("Bloque 7","Sabado","09:00","11:00",ic1,central,"Clase especial sábado");

        // Bloques Sede Norte
        crearBloque("Bloque 1","Lunes,Miercoles,Viernes","07:00","09:00",in1,norte,"Entrenamiento matutino");
        crearBloque("Bloque 2","Lunes,Miercoles,Viernes","17:00","19:00",in1,norte,"Entrenamiento vespertino");
        crearBloque("Bloque 3","Lunes,Miercoles,Viernes","19:00","21:00",in2,norte,"Avanzados noche");
        crearBloque("Bloque 4","Martes,Jueves","17:00","19:00",in2,norte,"Técnica");
        crearBloque("Bloque 5","Martes,Jueves","19:00","21:00",in1,norte,"Combate");
        crearBloque("Bloque 6","Sabado","08:00","10:00",in2,norte,"Clase sábado norte");

        // Bloques Sede Sur
        crearBloque("Bloque 1","Lunes,Miercoles,Viernes","06:00","08:00",is1,sur,"Entreno mañana");
        crearBloque("Bloque 2","Lunes,Miercoles,Viernes","16:00","18:00",is1,sur,"Tarde");
        crearBloque("Bloque 3","Lunes,Miercoles,Viernes","18:00","20:00",is2,sur,"Noche");
        crearBloque("Bloque 4","Martes,Jueves","16:00","18:00",is2,sur,"Técnica martes/jueves");
        crearBloque("Bloque 5","Martes,Jueves","18:00","20:00",is1,sur,"Avanzados");
        crearBloque("Bloque 6","Sabado","09:00","12:00",is2,sur,"Clase larga sábado");
    }

    private Usuario crearInstructor(String dni, String nombres, String apellidos, String email, String tel, Sede sede) {
        if (!usuarioRepositorio.existsByEmail(email)) {
            return usuarioRepositorio.save(Usuario.builder()
                .dni(dni).nombres(nombres).apellidos(apellidos).email(email)
                .contrasena(passwordEncoder.encode("instructor123"))
                .telefono(tel).rol(Rol.INSTRUCTOR).sede(sede).activo(true).build());
        }
        return usuarioRepositorio.findAll().stream().filter(u -> u.getEmail().equals(email)).findFirst().orElse(null);
    }

    private void crearBloque(String nombre, String dias, String inicio, String fin, Usuario instructor, Sede sede, String desc) {
        horarioRepositorio.save(Horario.builder()
            .nombre(nombre).diasSemana(dias).horaInicio(inicio).horaFin(fin)
            .instructor(instructor).sede(sede).descripcion(desc).activo(true).build());
    }
}
