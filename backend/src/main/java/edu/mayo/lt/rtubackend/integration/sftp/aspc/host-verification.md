1. open SSH client session to SFTP server (using Spring’s DefaultSftpSessionFactory)
2. during session establishment, server sends its host key (public key)
3. client checks if host key is known/trusted (using Spring’s SftpSessionFactory.setHostKeyVerifier)
4. if host key is trusted, session continues; if not, session establishment fails with exception
5. if session is established, client can perform SFTP operations (list, download, etc)
6. if host key verification fails, client should log error and alert (e.g. email) to investigate potential security issue



#### Fetch the public host key from the SFTP server (e.g. using ssh-keyscan) and add it to your Spring SftpSessionFactory config:

```shell
ssh-keyscan -t rsa dev.imftportal.mayo.edu
```

#### turn the public key into fingerprint format (e.g. using ssh-keygen):

```shell
ssh-keyscan -t rsa dev.imftportal.mayo.edu | ssh-keygen -lf -
```


