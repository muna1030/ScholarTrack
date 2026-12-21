# ScholarTrack

ScholarTrack is a Java console application for students to discover scholarships, check eligibility, and manage applications. It uses MySQL for persistence.`r`n`r`n## Demo`r`n`r`n[Watch or download the demo video](assets/ScholarTrack-demo.mp4).

## Requirements

- Java JDK
- MySQL Server
- MySQL Connector/J on the project classpath

## Database setup

Create a MySQL database named `scholartrack_db`, then configure the connection in `src/com/scholartrack/database/DBConnection.java` for your local MySQL username and password. Database table definitions are not included in this repository yet.

## Run in Eclipse

1. Import this folder as an existing Eclipse project.
2. Add MySQL Connector/J to the project build path.
3. Start MySQL and create/configure the database.
4. Run `com.scholartrack.main.Main`.

The project also includes small connection and login utility classes under `com.scholartrack.main`.

## Author

Created by Most Mahbuba Jannat Muna ([@muna1030](https://github.com/muna1030)).



