package de.gedoplan.showcase.quarkus;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import org.apache.commons.validator.routines.IBANValidator;

@Path("/validator")
public class ValidatorEndpoint {
  @Inject
  IBANValidator validator;

  @POST
  public String validate(String iban) {
    return validator.isValid(iban) ? "valid" : "invalid";
  }
}
