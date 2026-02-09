package edu.mayo.lt.rtubackend.about;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.naming.Context;
import javax.naming.NamingException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AboutService {

    private final UserRepository userRepository;

    public AboutInfo getAboutInfo(){
        AboutInfo aboutInfo = new AboutInfo();
        Object[][] dbInfo = this.userRepository.getDBInfo();
        aboutInfo.setDbUser(String.valueOf(dbInfo[0][0]));
        aboutInfo.setDbName(String.valueOf(dbInfo[0][1]));
        aboutInfo.setDbServer(String.valueOf(dbInfo[0][2]));
        aboutInfo.setDbVersion(String.valueOf(dbInfo[0][3]));
        aboutInfo.setAppServer(getAppServer());
        aboutInfo.setAppBuildNumber(getBuildNumber());
        return aboutInfo;
    }

    private static String getAppServer()
    {
        String appServer = "";
        try
        {
            appServer = InetAddress.getLocalHost().getHostName();
        }
        catch (UnknownHostException exp)
        {
            exp.printStackTrace();
        }
        return appServer;
    }

    private static String getBuildNumber()
    {
        String buildNumber = "(Default)0000.00.00.00.00";
        /*
         * get the build number name from the environment vars
         */
        try
        {
            Context ctx = new javax.naming.InitialContext();
            buildNumber = (String) ctx.lookup("java:comp/env/buildnumber");
        }
        catch (NamingException ne)
        {
            ne.printStackTrace();
        }

        return buildNumber;
    }
}
