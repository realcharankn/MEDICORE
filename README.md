# MEDICORE
MediCore is a Java-based Hospital Emergency Room Management System designed to manage patient registration, doctor assignments, emergency triage, treatments, billing, and performance reports using Object-Oriented Programming concepts.

CLASS : 01
# EmergencyPatient – Patient Registration Module

## Overview
The `EmergencyPatient` class is part of the MediCore Hospital Emergency Room Management System. It manages basic emergency patient information, including registration, updating patient details, and displaying patient records.

## Concepts Implemented
- **Encapsulation:** All patient attributes are declared `private` to prevent direct access from outside the class.
- **Constructor:** Initializes patient details when an object is created.
- **Getter Methods:** Provides controlled access to private patient attributes.
- **Update Method:** Allows modification of the patient's name, age, and mobile number.
- **Object Creation:** Demonstrates creating and managing patient objects.

## Patient Attributes

| Attribute | Data Type | Description |
|---|---|---|
| patientId | int | Unique patient ID |
| patientName | String | Patient's name |
| age | int | Patient's age |
| gender | String | Patient's gender |
| bloodGroup | String | Patient's blood group |
| mobileNumber | long | Patient's mobile number |

## Methods

| Method | Purpose |
|---|---|
| `EmergencyPatient()` | Initializes patient details |
| `registerPatient()` | Displays registration confirmation |
| `updatePatient()` | Updates name, age, and mobile number |
| `displayPatient()` | Displays complete patient details |
| `getPatientId()` | Returns patient ID |
| `getPatientName()` | Returns patient name |
| `getAge()` | Returns patient age |
| `getGender()` | Returns patient gender |
| `getBloodGroup()` | Returns blood group |
| `getMobileNumber()` | Returns mobile number |

## Sample Execution

The `main()` method demonstrates:
1. Creating an emergency patient object.
2. Registering the patient.
3. Displaying the patient's initial details.
4. Updating the patient's information.
5. Displaying the updated information.
6. Accessing the patient ID using a getter method.

## Sample Output

```text
Patient registered successfully.

------------------------------
Patient ID    : 225
Name          : Arjun
Age           : 19
Gender        : Male
Blood Group   : B+
Mobile Number : 987654321
------------------------------

Patient details updated successfully.

------------------------------
Patient ID    : 225
Name          : Arjun Kumar
Age           : 20
Gender        : Male
Blood Group   : B+
Mobile Number : 987654321
------------------------------

225
```

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- Eclipse IDE

## Project
**MediCore – Hospital Emergency Room Management System**

Package: `module1`

