package org.example.dao;
import jakarta.persistence.*;
import org.example.model.Alumno;

import java.util.List;

public class AlumnoDAO {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("autoescuela");


    //DAR DE ALTA AL USUARIO
    public void insertar(Alumno a) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(a);
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            em.close();
        }
    }

    public List<Alumno> listar() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT a FROM Alumno a", Alumno.class).getResultList();
        } finally {
            em.close();
        }
    }
    public List<String> listarDnis() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT a.dni FROM Alumno a", String.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }


    public Alumno buscarPorDni(String dni) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Alumno.class, dni);
        } finally {
            em.close();
        }
    }

    public void actualizar(Alumno a) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(a);
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            em.close();
        }
    }

    public void eliminar(String dni) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Alumno a = em.find(Alumno.class, dni);
            if (a != null) em.remove(a);
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            em.close();
        }
    }



}
