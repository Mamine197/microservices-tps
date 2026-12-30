# TP 12 : Service SOAP avec Apache CXF (JAX-WS, JAXB, WSDL, WS-Security)

## Build
```bash
mvn -q -DskipTests package
```

## Endpoints
- Service non sécurisé : `http://localhost:8080/services/hello?wsdl` (`com.acme.cxf.Server`)
- Service sécurisé WS-Security (`UsernameToken` `student` / `secret123`) : `http://localhost:8080/services/hello-secure?wsdl` (`com.acme.cxf.SecureServer`)
