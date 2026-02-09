package edu.mayo.lt.rtubackend.integration.sftp.service;

import edu.mayo.lt.rtubackend.integration.sftp.models.rtu.Eform;
import edu.mayo.lt.rtubackend.integration.sftp.models.rtu.MCeform;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.EFormService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
@RequiredArgsConstructor
public class SftpFileProcessor {

    private final RTUXmlJaxbReader xmlJaxbReader;

    private final EFormService eformService;

    /**
     * This is where the main business logic for processing a downloaded file goes.
     * Throw an exception to signal failure.
     */
    public void process(File localFile) throws Exception {
        // TODO: RTU logic
        // Example: validate file exists

        MCeform form = xmlJaxbReader.readFromXfaData(localFile);

        Eform eform = Eform.fromMCeForm(form);

        eformService.validateAndSaveEForm(eform);

        if (!localFile.exists() || localFile.length() == 0) {
            throw new IllegalStateException("File missing/empty: " + localFile.getAbsolutePath());
        }
    }
}
