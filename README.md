Setup Instructions:
1. Edit private static final String url in DatabaseConnection.java with your pgAdmin 4 database url
   "jdbc:postgresql://<HOST>:<PORT>/<DATABASE_NAME>"
2. Edit private static final String username in DatabaseConnection.java with your pgAdmin 4 database username
3. Edit private static final String password in DatabaseConnection.java with your pgAdmin 4 database password
4. Done in IntelliJ go to Module Settings -> Modules -> Dependencies
   and make sure postgresql-42.7.8.jar is present and set to Compile

Database Instructions:
1. Start the database that belongs to the credentials entered in Setup Instructions
2. Open File -> ddl.sql from repository
3. Execute Script to create tables and view/trigger/index
4. Open File -> dml.sql from repository
5. Execute Script to populate tables

Running Instructions:
1. Run Main.java
2. Follow instructions in terminal to test different queries and operations

DEMO VIDEO: https://youtu.be/Ys0xgi2p1Qs

Notes:
- Extra functions were added that were not required. These were not gone over in the video
- I combined my files for ERD after the video as it was easier to demonstrate