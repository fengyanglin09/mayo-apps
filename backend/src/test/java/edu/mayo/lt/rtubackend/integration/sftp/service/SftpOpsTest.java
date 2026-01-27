package edu.mayo.lt.rtubackend.integration.sftp.service;

import edu.mayo.lt.rtubackend.integration.sftp.config.SftpProps;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.integration.sftp.session.SftpRemoteFileTemplate;
import org.springframework.test.context.ActiveProfiles;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest(classes = SftpTestConfig.class)
@ActiveProfiles("test") // or whatever profile points to your real DB
@Disabled("Manual integration test against real sfpt server")
//@EnabledIfSystemProperty / @EnabledIfEnvironmentVariable may be better options over hard @Disabled
class SftpOpsTest {


    @Autowired SftpOps sftpOps;
    @Autowired SftpProps props;
    @Autowired
    SftpRemoteFileTemplate sftpTemplate;

    @BeforeAll
    static void validateEnv() throws Exception {
        assertNotNull(System.getenv("CLEO_USER"), "CLEO_USER env var must be set for SFTP integration tests");
        assertNotNull(System.getenv("CLEO_PASS"), "CLEO_PASS env var must be set for SFTP integration tests");
    }

    @BeforeEach
    void setupRemoteDirsAndLocalWorkdir() throws Exception {
        // Ensure remote dirs exist
        sftpOps.ensureRemoteDir(props.remote().inboundDir());
        sftpOps.ensureRemoteDir(props.remote().processingDir());
        sftpOps.ensureRemoteDir(props.remote().archiveDir());
        sftpOps.ensureRemoteDir(props.remote().errorDir());

        // Ensure local work dir exists
        Files.createDirectories(new File(props.local().workDir()).toPath());
    }

    @Test
    void canCreateSessionAndListDot() throws IOException {

        System.out.println("SFTP host=" + props.host() + " port=" + props.port() +
                " user=" + props.username());

        try (var session = sftpTemplate.getSessionFactory().getSession()) {
            var entries = session.list(".");
            assertNotNull(entries);
        }
    }


    @Test
    void list_claim_download_archive_endToEnd() throws Exception {
        String inboundDir = props.remote().inboundDir();
        String processingDir = props.remote().processingDir();
        String archiveDir = props.remote().archiveDir();

        // Create a unique remote file in inbound
        String originalName = "RESULT_IT_" + UUID.randomUUID() + ".csv";
        String inboundPath = inboundDir + "/" + originalName;

        String content = "id,value\n1,hello\n";
        sftpOps.writeRemoteText(inboundPath, content);
        assertTrue(sftpOps.remoteExists(inboundPath));

        // List inbound contains it
        List<String> names = sftpOps.listFileNames(inboundDir);
        assertTrue(names.contains(originalName));

        // Claim: inbound -> processing/<unique>
        String processingName = originalName + ".__" + UUID.randomUUID();
        String processingPath = processingDir + "/" + processingName;

        assertTrue(sftpOps.tryClaim(inboundPath, processingPath));
        assertFalse(sftpOps.remoteExists(inboundPath));
        assertTrue(sftpOps.remoteExists(processingPath));

        // Download to local
        File local = new File(props.local().workDir(), processingName);
        sftpOps.download(processingPath, local);

        assertTrue(local.exists());
        assertEquals(content, Files.readString(local.toPath()));

        // Archive
        String archivePath = archiveDir + "/" + processingName;
        sftpOps.moveRemote(processingPath, archivePath);

        assertFalse(sftpOps.remoteExists(processingPath));
        assertTrue(sftpOps.remoteExists(archivePath));

        // Cleanup local (like your finally block)
        assertTrue(local.delete());
    }

    @AfterEach
    void cleanupLocalWorkdir() throws Exception {
        // Optional: remove any leftover local files from failed runs
        File dir = new File(props.local().workDir());
        File[] files = dir.listFiles();
        if (files != null) {
            for (File f : files) {
                // best effort
                if (f.isFile()) f.delete();
            }
        }
    }

    @AfterAll
    static void teardownNote() {
        // Nothing to “tear down” on a real SFTP server, unless you want to delete remote test folders.
        // I generally recommend leaving archive-it/error-it for inspection.
    }

}
