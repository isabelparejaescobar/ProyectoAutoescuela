package org.example.dao;
import jakarta.persistence.*;
import org.example.model.Profesor;

import java.util.List;


public class ProfesorDAO {
    //mirar esto
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("autoescuela");

    public void insertar(Profesor p) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(p);
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            em.close();
        }
    }

    public List<Profesor> listar() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT p FROM Profesor p", Profesor.class).getResultList();
        } finally {
            em.close();
        }
    }

    public List<String> listarDnis() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT p.dni FROM Profesor p", String.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }


    public Profesor buscarPorDni(String dni) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Profesor.class, dni);
        } finally {
            em.close();
        }
    }

    public void actualizar(Profesor p) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(p);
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
            Profesor p = em.find(Profesor.class, dni);
            if (p != null) em.remove(p);
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            em.close();
        }
    }
}
