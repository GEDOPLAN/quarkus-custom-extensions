package de.gedoplan.showcase.central.registry.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class RegistryEntry {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String appId;
  String launchMode;

  protected RegistryEntry() {
  }

  public RegistryEntry(String appId, String launchMode) {
    this.appId = appId;
    this.launchMode = launchMode;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getAppId() {
    return appId;
  }

  public void setAppId(String appId) {
    this.appId = appId;
  }

  public String getLaunchMode() {
    return launchMode;
  }

  public void setLaunchMode(String launchMode) {
    this.launchMode = launchMode;
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass())
      return false;
    RegistryEntry that = (RegistryEntry) o;
    return Objects.equals(id, that.id);
  }

  @Override
  public int hashCode() {
    return Objects.hashCode(id);
  }
}
