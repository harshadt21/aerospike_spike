# Running Aerospike Locally (Docker + Colima) and Using AQL + Spark Connector

This guide explains how to:
```
✔ Start Docker using Colima
✔ Run Aerospike Enterprise in Docker
✔ Query Aerospike using AQL
✔ Insert & read sample records
✔ Download and configure Aerospike Spark Connector
✔ Add connector JAR in IntelliJ
```

## 🚀 1. Start Colima (Docker runtime for macOS)
```
colima start --cpu 3 --memory 4 --disk 200
```

This starts a local Docker VM with enough resources to run Aerospike.

## 🐳 2. Start Aerospike server in Docker
```
docker run -d --name aerospike \
-p 3000-3002:3000-3002 \
aerospike/aerospike-server-enterprise
```

This launches Aerospike and exposes ports 3000–3002.

## 🔍 3. Verify the Aerospike container is running
```
docker ps
```

Check that the container aerospike is Up.

## 🛠 4. Connect to Aerospike using AQL

First, fetch Aerospike container's internal IP:
```
docker inspect -f '{{.NetworkSettings.IPAddress}}' aerospike
```

Then run AQL:
```
docker run -it aerospike/aerospike-tools aql -h $(docker inspect -f '{{.NetworkSettings.IPAddress}}' aerospike)
```

This opens the AQL shell connected to your running Aerospike instance.

## 🕊 5. Insert sample records into Aerospike

Inside AQL shell, run:
```
insert into test.birds (PK, species, location) values (1, 'scrub jay', 'Mountain View');
insert into test.birds (PK, species) values (2, 'seagull');
insert into test.birds (PK, location, species) values (3, 'Palo Alto', 'snowy plover');
```
## 🔎 6. Read records

`select * from test.birds;`

## 📄 7. Expected Output
```
+----+-----------------+----------------+
| PK | location        | species        |
+----+-----------------+----------------+
| 3  | "Palo Alto"     | "snowy plover" |
| 2  |                 | "seagull"      |
| 1  | "Mountain View" | "scrub jay"    |
```

## 📦 8. Download Aerospike Spark Connector JAR

Go to:

👉 https://aerospike.com/download/connector/spark/

Download:

Connector Version: `5.0.1`

Spark Version: `Your Spark version (e.g., 3.5)`

Scala Version: `Your Scala version (e.g., 2.12)`

Choose `"All shaded JAR" Jar`

Example downloaded file:

`aerospike-spark-5.0.1-spark3.5-scala2.12-allshaded.jar`

## 🧩 9. Add the JAR in IntelliJ

In IntelliJ:

`File` → `Project Structure` → `Modules` → `Dependencies` → `+` → `JARs or Directories`


Add the downloaded Aerospike Spark connector JAR.

## 🔧 10. Resolve Maven dependencies in IntelliJ

In IntelliJ:

`View` → `Tool Windows` → `Maven` → `Reload All Maven Projects`


This ensures Spark/Scala dependencies are properly loaded.



## ▶️ 12. Running This Code in IntelliJ
    
    1️⃣ Open IntelliJ and right-click the file:
        Right-click LocalSpark.java → Run 'LocalSpark'
    2️⃣ Spark will start locally and run the program.

    If the keys already exist, Aerospike will reject those records because:

    write.mode=create_only

## ▶️ 14. Expected Data in Aerospike After Running LocalSpark

Open AQL:

```docker run -it aerospike/aerospike-tools aql -h $(docker inspect -f '{{.NetworkSettings.IPAddress}}' aerospike)```

Then:

`select * from test.employee;`

You will see something like:
```
+----+-----------+-----+
| id | name      | age |
+----+-----------+-----+
|  5 | "Joe"     | 29  |
|  6 | "John"    | 35  |
|  7 | "Sam"     | 30  |
|  8 | "Ray"     | 31  |
+----+-----------+-----+

4 rows in set
```


