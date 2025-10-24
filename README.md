<img width="432" height="131" alt="DATABASE" src="https://github.com/user-attachments/assets/47a7c610-1734-43da-9da9-a47b4cabfde6" /><img width="780" height="627" alt="POST" src="https://github.com/user-attachments/assets/e2a75112-0ea7-485b-b59f-aa7b755a2552" /><img width="691" height="566" alt="GET(id)" src="https://github.com/user-attachments/assets/08a8b5aa-2a64-4735-82d8-763056f16216" /><img width="1370" height="783" alt="GET(JSON)" src="https://github.com/user-attachments/assets/6f7f282c-8279-49ed-b87f-d1d87db29399" /># Banking REST API

This project exposes core banking operations as RESTful APIs using Java, JDBC, and Jersey. It builds on my earlier JDBC-based Bank Application and reflects my learning in API design, deployment, and professional presentation.

## 🔧 Tech Stack
- Java
- JDBC
- Jersey (JAX-RS)
- SQL Server
- Tomcat
- Maven

## 📦 Features
- Create, view, update, and delete bank accounts
- XML/JSON serialization using JAXB
- Secure database access via `.properties` file
- Meaningful HTTP status codes and error handling
- Deployed on Apache Tomcat

## 📁 Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/Bank` | View all accounts |
| GET    | `/Bank/{id}` | View account by ID |
| POST   | `/Bank/create` | Create new account |
| PUT    | `/Bank/update/{id}` | Update account |
| DELETE | `/Bank/delete/{id}` | Delete account |

1 To view all the data in JSON form:
##📸 Screenshots![Uploading GET(JSON).png…]()

2 To view all the data in XML form:
<img width="656" height="831" alt="GET(XML)" src="https://github.com/user-attachments/assets/8f562ba8-3ddf-4385-b740-c3f7c7119272" />
3 To view specific account data by giving AccountID:
![Uploading GET(id).png…]()
4 TO create a new account:
<img width="780" height="627" alt="POST" src="https://github.com/user-attachments/assets/23edc404-125e-4e77-93e1-c0a76b468368" />
5 To make changes in the existing account:
<img width="784" height="541" alt="PUT" src="https://github.com/user-attachments/assets/a2e2dd05-052d-432b-a462-4a83dcf636a0" />
6 To delete an account by it's AccountId:
<img width="797" height="528" alt="DELETE" src="https://github.com/user-attachments/assets/bce034e1-80ef-4b28-b220-57ccac88696e" />
7 The final changes in the DataBase:
![Uploading DATABASE.png…]()
## 🚀 Future Improvements
- Add bank-to-bank transfers
- Swagger/OpenAPI documentation
- Authentication and user roles

## 📌 Related Projects
- [JDBC Bank Application](https://github.com/praveenKavali/Banking-Application-JDBC)

## 📬 Contact
Connect with me on [LinkedIn](linkedin.com/in/praveen-kavali-ba2378314) or reach out via GitHub.
