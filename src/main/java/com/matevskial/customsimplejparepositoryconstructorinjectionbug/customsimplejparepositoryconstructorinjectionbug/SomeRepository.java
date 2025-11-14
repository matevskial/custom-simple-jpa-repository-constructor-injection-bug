package com.matevskial.customsimplejparepositoryconstructorinjectionbug.customsimplejparepositoryconstructorinjectionbug;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SomeRepository extends JpaRepository<SomeEntity, String> {
}
