package com.matevskial.customsimplejparepositoryconstructorinjectionbug.customsimplejparepositoryconstructorinjectionbug;

import jakarta.persistence.EntityManager;
import org.springframework.context.ApplicationContext;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import java.util.Optional;

public class CustomBaseJpaRepositoryImpl<ENTITY, ID> extends SimpleJpaRepository<ENTITY, ID> {

    private final ApplicationContext applicationContext;

    public CustomBaseJpaRepositoryImpl(Class<ENTITY> domainClass, EntityManager entityManager, ApplicationContext applicationContext) {
        super(domainClass, entityManager);
        this.applicationContext = applicationContext;
    }

    @Override
    public Optional<ENTITY> findById(ID id) {
        Optional<ENTITY> result = super.findById(id);
        return result;
    }

    @Override
    @Transactional
    public void deleteById(ID id) {
        Assert.notNull(id, "The given id must not be null");
        findById(id).ifPresent(this::delete);
    }
}
