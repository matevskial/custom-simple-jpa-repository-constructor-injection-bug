package com.matevskial.customsimplejparepositoryconstructorinjectionbug.customsimplejparepositoryconstructorinjectionbug;

import jakarta.persistence.EntityManager;
import org.springframework.context.ApplicationContext;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactory;
import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.data.repository.core.RepositoryInformation;

public class CustomBaseJpaRepositoryFactory extends JpaRepositoryFactory {

    private final ApplicationContext applicationContext;

    public CustomBaseJpaRepositoryFactory(EntityManager entityManager, ApplicationContext applicationContext) {
        super(entityManager);
        this.applicationContext = applicationContext;
    }

    @Override
    protected JpaRepositoryImplementation<?, ?> getTargetRepository(RepositoryInformation information, EntityManager entityManager) {
        return new CustomBaseJpaRepositoryImpl(information.getDomainType(), entityManager, applicationContext);
    }
}
