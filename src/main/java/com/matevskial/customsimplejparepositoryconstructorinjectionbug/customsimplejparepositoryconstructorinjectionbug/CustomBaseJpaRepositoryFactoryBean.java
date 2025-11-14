package com.matevskial.customsimplejparepositoryconstructorinjectionbug.customsimplejparepositoryconstructorinjectionbug;

import jakarta.persistence.EntityManager;
import org.springframework.context.ApplicationContext;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactoryBean;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.core.support.RepositoryFactorySupport;

public class CustomBaseJpaRepositoryFactoryBean<T extends Repository<S, ID>, S, ID> extends JpaRepositoryFactoryBean<T, S, ID> {

    private final ApplicationContext applicationContext;

    public CustomBaseJpaRepositoryFactoryBean(Class<? extends T> repositoryInterface, ApplicationContext applicationContext) {
        super(repositoryInterface);
        this.applicationContext = applicationContext;
    }

    @Override
    protected RepositoryFactorySupport createRepositoryFactory(EntityManager entityManager) {
        return new CustomBaseJpaRepositoryFactory(entityManager, applicationContext);
    }
}
