package com.matevskial.customsimplejparepositoryconstructorinjectionbug.customsimplejparepositoryconstructorinjectionbug;

import jakarta.persistence.*;

@Entity
@Table(name = "some_entity")
public class SomeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    public String id;
}
