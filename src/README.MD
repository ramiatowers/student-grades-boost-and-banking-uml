Student Map & +10% Grade Boost + UML (Banking)

A tiny Java 17 exercise using a Map<String, Student> and a utility that increases every grade by 10% (rounded, max 100). Includes a use case diagram and a class diagram for an online banking system.

What it does
•	Student (name, grade 0..100) with validation.
•	Map<String, Student> keyed by student name.
•	increaseGrades(Map) boosts all grades by 10% and caps them at 100.
•	Demo Main with 4 classmates.

How to run

•	Java 17+

•	Compile & run:

•	javac -d out src/main/java/com/ramiro/students/*.java


•	java -cp out com.ramiro.students.Main


UML Diagrams

Use Case — Online Banking (Mermaid)
```mermaid
flowchart LR
  User([User])
  Admin([Admin])
  UC1((Deposit to account))
  UC2((Withdraw from account))
  UC3((Transfer funds))
  UC4((Freeze account))
  User --> UC1
  User --> UC2
  User --> UC3
  Admin --> UC4
```

Class Diagram — Online Banking (Mermaid)
```mermaid
classDiagram
class Money {
  +amount: BigDecimal
  +currency: String
  +add(m: Money): Money
  +subtract(m: Money): Money
}
class User {
  +id: UUID
  +name: String
}
class Admin {
  +freezeAccount(a: Account): void
}
class Account {
  +id: UUID
  +owner: User
  +balance: Money
  +deposit(amount: Money): void
  +withdraw(amount: Money): void
}
class TransferService {
  +transfer(from: Account, to: Account, amount: Money): void
}
class Transaction {
  +id: UUID
  +type: TransactionType
  +amount: Money
  +timestamp: Instant
  +from?: Account
  +to?: Account
}

Admin --|> User
User "1" --> "many" Account
Account "1" --> "many" Transaction
TransferService ..> Account
Transaction o-- Money
```
