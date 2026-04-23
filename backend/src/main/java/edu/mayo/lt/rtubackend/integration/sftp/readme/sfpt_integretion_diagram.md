```yaml
                 ┌─────────────────────────────┐
                 │  Main SFTP IntegrationFlow  │
                 │                             │
poll SFTP dir ──>│ list names                  │
                 │ split list                  │
                 │ filter xml/csv              │
                 │ channel(sftpProcessing...)  │
                 │ handle(process file)        │
                 └──────────────┬──────────────┘
                                │
                                │ on failure
                                ▼
                     sftpErrorChannel (ErrorMessage)
                                │
                                ▼
                 ┌─────────────────────────────┐
                 │   Error IntegrationFlow     │
                 │                             │
                 │ read ErrorMessage           │
                 │ extract exception           │
                 │ compose email               │
                 │ send email                  │
                 └─────────────────────────────┘
```
