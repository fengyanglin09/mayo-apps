//package edu.mayo.lt.rtubackend.integration.sftp;
//
//import org.springframework.integration.sftp.session.SftpRemoteFileTemplate;
//import org.springframework.stereotype.Service;
//
//@Service
//public class SftpArchiver {
//
//    private final SftpRemoteFileTemplate template;
//
//    public SftpArchiver(SftpRemoteFileTemplate template) {
//        this.template = template;
//    }
//
//    public void moveRemote(String from, String to) {
//        template.execute(session -> {
//            // Ensure archive folder exists if your server requires it
//            // session.mkdir("/archive"); // optionally guard/try-catch
//            session.rename(from, to);
//            return null;
//        });
//    }
//}
