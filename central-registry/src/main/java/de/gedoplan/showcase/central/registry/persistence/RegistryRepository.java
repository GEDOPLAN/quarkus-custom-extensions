package de.gedoplan.showcase.central.registry.persistence;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RegistryRepository implements PanacheRepository<RegistryEntry> {
}
