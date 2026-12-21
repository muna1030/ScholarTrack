# ScholarTrack

ScholarTrack is a Java console application for students to discover scholarships, check eligibility, and manage applications. It uses MySQL for persistence.

## Demo

[Watch or download the demo video](assets/ScholarTrack-demo.mp4).

## Requirements

- Java JDK
- MySQL Server
- MySQL Connector/J on the project classpath

## Database setup

Run `database/schema.sql` in MySQL to create the `scholartrack_db` database and the tables used by the application. Then configure the connection in `src/com/scholartrack/database/DBConnection.java` with your local MySQL username and password. The schema creates tables only; it does not add sample scholarships or an admin account.

## Run in Eclipse

1. Import this folder as an existing Eclipse project.
2. Add MySQL Connector/J to the project build path.
3. Start MySQL and run `database/schema.sql`.
4. Run `com.scholartrack.main.Main`.

The project also includes small connection and login utility classes under `com.scholartrack.main`.

## Author

Created by Most Mahbuba Jannat Muna ([@muna1030](https://github.com/muna1030)).






