\# Gocomet API Automation Framework



Java-based API Automation Framework built using RestAssured, TestNG, Maven, and Jenkins.



This framework is designed for scalable backend/API automation with clear separation of concerns and reusable components.



\## Tech Stack



\- Java 8  

\- RestAssured  

\- TestNG  

\- Maven  

\- Jenkins  





\## Framework Overview



This API automation framework follows a layered design approach.



\- EndPoints define API routes  

\- Payloads handle request bodies  

\- Services contain business logic and API calls  

\- Tests contain validations and assertions  

\- Utilities provide reusable helpers  

\- Configs manage environment and base URLs  



The framework supports clean test implementation, reusability, and CI execution.





\## Prerequisites



\- Java JDK 8+

\- Maven 3+

\- IDE (Eclipse / IntelliJ)

\- Jenkins (for CI)



Verify installations:

java -version

mvn -version



Run Tests Using TestNG:



Right click `testng.xml` → Run as TestNG Suite





\## Test Execution Flow



TestNG → Tests → Services → Payloads → EndPoints → RestAssured → Assertions → Reports





\## Reports



After execution, TestNG reports are generated inside:







