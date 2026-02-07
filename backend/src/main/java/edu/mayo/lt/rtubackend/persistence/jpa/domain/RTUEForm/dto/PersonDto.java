package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Person;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.PersonOrig;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.LaboratoryRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.SiteRepository;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link Person}
 */
@Value
public class PersonDto implements Serializable {
    Long id;
    @NotNull
    @Size(max = 30)
    String updtUser;
    @NotNull
    Instant updtTime;
    @Size(max = 35)
    String type;
    @Size(max = 10)
    String lanId;
    @Size(max = 100)
    String name;
    @Size(max = 50)
    String phone;
    @Size(max = 100)
    String email;
    @NotNull
    Boolean active;
    @Size(max = 50)
    String otherType;
    @Size(max = 100)
    String otherSite;
    
    public static Person personOrigToPerson(PersonOrig personOrig, LaboratoryRepository labRepo, SiteRepository siteRepo) {
        if(personOrig != null) {
            Person person = new Person();
            
            person.setType(personOrig.getType());


            person.setOtherType(personOrig.getOtherType());
            person.setUpdtUser(personOrig.getUpdtUser());
            person.setName(personOrig.getName());
            person.setLanId(personOrig.getLanId());
            person.setPhone(personOrig.getPhone());
            person.setEmail(personOrig.getEmail());
            person.setOtherSite(personOrig.getOtherSite());

            String laboratory = personOrig.getLaboratory();

            if(!laboratory.isBlank()){
                var lab = labRepo.findByName(laboratory);
                lab.ifPresent(person::setLaboratory);
            }

            String site = personOrig.getSite();

            if(!site.isBlank()){
                var site1 = siteRepo.findByName(site);
                site1.ifPresent(person::setSite);
            }

            return person;
            
        }
        return null;
    }
}
