package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;

@Getter
@Setter
@Accessors(chain = true)
@Entity
@Table(name = "Form", schema = "dbo")
public class Form {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "preliminaryId")
    private Preliminary preliminary;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productUseid")
    private ProductUseDef productUseDef;

    // Each Form owns a unique Status instance. Use OneToOne with a unique FK so the same
    // Status cannot be shared across multiple Forms.
    @JsonManagedReference(value = "form-status")
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "statusId", unique = true)
    private Status status;

    // Each Form owns a unique Disposition instance (one-to-one). Make the FK unique so a Disposition
    // cannot be shared across Forms.
    @JsonManagedReference(value = "form-disposition")
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "dispositionId", unique = true)
    private Disposition disposition;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "requestId")
    private Request request;

    @Size(max = 30)
    
    @Column(name = "updt_user", nullable = false, length = 30)
    private String updtUser;

    
    @Column(name = "updt_time", nullable = false)
    private Instant updtTime;

    @Size(max = 30)
    @Column(name = "trackingNumber", length = 30)
    private String trackingNumber;

    @Column(name = "submittedDt")
    private Instant submittedDt;

    @Column(name = "propSubDt")
    private Instant propSubDt;

    @Lob
    @Column(name = "testName")
    private String testName;

    @Lob
    @Column(name = "productUseDesc")
    private String productUseDesc;

    
    @Column(name = "kitLinked", nullable = false)
    private Boolean kitLinked = false;

    
    @Column(name = "kitAttached", nullable = false)
    private Boolean kitAttached = false;

    
    @Column(name = "kitMailed", nullable = false)
    private Boolean kitMailed = false;

    
    @Column(name = "haveSop", nullable = false)
    private Boolean haveSop = false;

    
    @Column(name = "sopLinked", nullable = false)
    private Boolean sopLinked = false;

    
    @Column(name = "sopAttached", nullable = false)
    private Boolean sopAttached = false;

    
    @Column(name = "sopMailed", nullable = false)
    private Boolean sopMailed = false;

    @Lob
    @Column(name = "analytes")
    private String analytes;

    
    @Column(name = "thirdPartyRights", nullable = false)
    private Boolean thirdPartyRights = false;

    @Column(name = "regulatoryAssigned")
    private Boolean regulatoryAssigned;

    @Size(max = 500)
    @Column(name = "methodAssay", length = 500)
    private String methodAssay;

    @Size(max = 250)
    @Column(name = "diseaseCondition", length = 250)
    private String diseaseCondition;

    
    @ColumnDefault("0")
    @Column(name = "haveKit", nullable = false)
    private Boolean haveKit = false;

    @Size(max = 30)
    @Column(name = "type", length = 30)
    private String type;

    @Lob
    @Column(name = "attachments")
    private String attachments;

    @Size(max = 10)
    @Column(name = "version", length = 10)
    private String version;

    @OneToMany(mappedBy = "relatedForm")
    private Set<FormMerge> formMerges = new LinkedHashSet<>();

    @OneToMany(mappedBy = "form")
    private Set<Link> links = new LinkedHashSet<>();

    @OneToMany(mappedBy = "form", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Person> people = new ArrayList<>();

    // Convenience helpers to keep both sides of the bi-directional relationship in sync
    public void addPerson(Person person) {
        if (person == null) return;
        this.people.add(person);
        person.setForm(this);
    }

    public void removePerson(Person person) {
        if (person == null) return;
        this.people.remove(person);
        person.setForm(null);
    }

    /**
     * Clear all people from this form. Because orphanRemoval = true and cascade ALL is enabled,
     * this will cause the Person rows to be deleted when the Form is saved (or at flush/commit).
     */
    public void clearPeople() {
        // avoid ConcurrentModificationException by iterating a copy
        for (Person p : new ArrayList<>(this.people)) {
            p.setForm(null);
            this.people.remove(p);
        }
    }

    /**
     * Clear all people with the type
     * */
    public void clearPeopleWithType(String type){
        if (type == null) return;
        for (Person p : new ArrayList<>(this.people)) {
            if (p.getType() != null && p.getType().equalsIgnoreCase(type)) {
                p.setForm(null);
                this.people.remove(p);
            }
        }
    }

    /**
     * Clear all people with the lanId
     * */
    public void clearPeopleWithLanId(String lanId){
        for (Person p : new ArrayList<>(this.people)) {
            if (p.getLanId() != null && p.getLanId().equals(lanId)) {
                p.setForm(null);
                this.people.remove(p);
            }
        }
    }



    @OneToMany
    private Set<GeneratedResponseLetter> generatedResponseLetters = new LinkedHashSet<>();

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        if (updtTime == null) {
            updtTime = now;
        }
    }

}
