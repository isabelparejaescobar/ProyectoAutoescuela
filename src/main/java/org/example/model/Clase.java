package org.example.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;


@Entity
@Table(name="clases")
public class Clase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    //relacion N:1 con alumno
    @ManyToOne
    @JoinColumn(name = "dni_alumno")
    private Alumno alumno;

    //relacion M:1 con profesor
    @ManyToOne
    @JoinColumn(name = "dni_profesor")
    private Profesor profesor;

    private LocalDate fecha;
    private LocalTime hora;
    private TClase tClase;

    public Clase() {
    }

    public Clase(long id, Alumno alumno, Profesor profesor, LocalDate fecha, LocalTime hora, TClase tClase) {
        this.id = id;
        this.alumno = alumno;
        this.profesor = profesor;
        this.fecha = fecha;
        this.hora = hora;
        this.tClase = tClase;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public TClase gettClase() {
        return tClase;
    }

    public void settClase(TClase tClase) {
        this.tClase = tClase;
    }
}


