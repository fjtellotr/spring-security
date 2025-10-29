package pe.idat.service;

import pe.idat.model.Instructor;

import java.util.Collection;

public interface InstructorService {
    public abstract Collection<Instructor> findAll();
}
