package edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto;


import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;

@Getter
@Setter
@Accessors(chain = true)
public class AssayOrig {

	private Long id;       
    private String updt_user;     
    private Date updt_time;     
    private boolean cghArray ;     
    private boolean cish ;  
    private boolean culture;
    private boolean dnaSeq;       
    private boolean elisa ;    
    private boolean enzymaticAssay; 
    private boolean fish;          
    private boolean flowCytometry;  
    private boolean genotyping;    
    private boolean hplc ;         
    private boolean immunoassay;   
    private boolean immunoFl ;     
    private boolean massSpec;   
    private boolean mlpa;
    private boolean multiplexSpec;  
    private boolean pcr;  
    private boolean nextGen;
    private boolean other;
    private String description;
    

}
