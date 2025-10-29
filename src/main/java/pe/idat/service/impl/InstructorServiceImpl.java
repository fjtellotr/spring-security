package pe.idat.service.impl;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.idat.model.Instructor;
import pe.idat.repository.InstructorRepository;
import pe.idat.service.InstructorService;

import java.util.Collection;

@Service
public class InstructorServiceImpl implements InstructorService {

    @Autowired
    private InstructorRepository instructorRepository;

    @Override
    @Transactional
    public Collection<Instructor> findAll() {
        return (Collection<Instructor>) instructorRepository.findAll();
    }

}
