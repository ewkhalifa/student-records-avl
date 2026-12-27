# Student records with AVL trees · ICS 202

A Java console application for looking up students by ID, surname or academic level. A single student can appear in several searches, so the application stores each record once and uses secondary indexes to find it.

## How a lookup works

- **ID** goes directly to the student record in a hash map.
- **Surname or academic level** selects an AVL tree containing the matching IDs. An in-order traversal returns them in sorted order.
- **Add and delete** operations update the primary store and both secondary indexes.

For example, two students can share the same surname. Deleting one ID should still leave the other student available in surname and academic-level searches. See [StudentRecords.java](StudentRecords.java) for the balancing and indexing logic.

## Run

Compile with JDK 17 using `javac Main.java Student.java StudentRecords.java` and run `java Main`. The application looks for a local students-details.csv. To start with an empty dataset, create that file with only a header row containing the five fields ID, Last_Name, First_Name, Date_of_Birth and University_Level, separated by commas.

Select option 2 to enter fictional examples. Give two entries the same academic level and use option 3 to check that both appear. Option 4 exits. Updates are stored in memory for the current session.
