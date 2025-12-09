Example: Using Groovy SQL in Katalon

Place JDBC driver jar in Drivers/ folder or project classpath.

Sample snippet:
import groovy.sql.Sql
def sql = Sql.newInstance('jdbc:mysql://localhost:3306/testdb','root','password','com.mysql.cj.jdbc.Driver')
def row = sql.firstRow("SELECT * FROM users LIMIT 1")
println row
