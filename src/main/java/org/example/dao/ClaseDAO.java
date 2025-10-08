package org.example.dao;

import jakarta.persistence.*;
import org.example.model.Clase;

import java.util.List;

public class ClaseDAO {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("autoescuela");

    // --- INSERTAR un alquiler ---
    public void insertar(Clase clase) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(clase);
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            em.close();
        }
    }

    // --- LISTAR todos los alquileres ---
    public List<Clase> listar() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT c FROM Clase c", Clase.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    // --- BUSCAR alquiler por ID ---
    public Clase buscarPorId(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Clase.class, id);
        } finally {
            em.close();
        }
    }

    // --- ACTUALIZAR un alquiler ---
    public void actualizar(Clase clase) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(clase);
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            em.close();
        }
    }

    // --- ELIMINAR un alquiler ---
    public void eliminar(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Clase clase = em.find(Clase.class, id);
            if (clase != null) {
                em.remove(clase);
            }
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            em.close();
        }
    }

    // --- LISTAR alquileres de un usuario ---
    public List<Clase> listarPorUsuario(String dniUsuario) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                            "SELECT c FROM Clase c WHERE c.alumno.dni = :dni",
                            Clase.class)
                    .setParameter("dni", dniUsuario)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    // --- LISTAR alquileres de un automóvil ---
    public List<Clase> listarPorAutomovil(String dni) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                            "SELECT c FROM Clase c WHERE c.profesor.dni = :dni",
                            Clase.class)
                    .setParameter("dni", dni)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}


