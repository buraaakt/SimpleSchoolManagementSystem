# Simple School Management System

This is a simple Java project created to practice Object-Oriented Programming concepts.

## Description

The project represents a basic school management system. It includes different person types such as Student, Teacher, and Admin.

Student, Teacher, and Admin inherit from the Person superclass. Teacher and Admin can create reports using the IReportable interface. All user types can log in using the ILoginable interface.

## Practiced Concepts

- Class and Object
- Constructor
- Encapsulation
- Getter and Setter
- Inheritance
- Method Overriding
- Interface
- Polymorphism
- ArrayList
- instanceof

## Classes

- Person: Superclass that stores common information such as name, age, and id.
- Student: Represents a student with department and grade information.
- Teacher: Represents a teacher with branch and course information.
- Admin: Represents an admin with authority level information.
- ILoginable: Interface for login behavior.
- IReportable: Interface for report behavior.

## Example Features

- Display information for different user types.
- Check if a student passed or failed.
- Use interfaces for login and report actions.
- Store different person types in an ArrayList.
- Use instanceof to check reportable users.

## Purpose

This project was created for learning and practicing basic Java OOP concepts.