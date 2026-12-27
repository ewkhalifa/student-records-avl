# Student records · ICS 202

A Java console application uses a hash map for ID lookup and AVL trees to keep matches ordered when several students share a surname or academic level.

## Run

Compile with JDK 17 using `javac Main.java Student.java StudentRecords.java` and run `java Main`. The application looks for a local students-details.csv. To start with an empty dataset, create that file with only a header row containing the five fields ID, Last_Name, First_Name, Date_of_Birth and University_Level, separated by commas.

Select option 2 to enter fictional examples. Give two entries the same academic level and use option 3 to check that both appear. Option 4 exits. Updates are stored in memory for the current session.
