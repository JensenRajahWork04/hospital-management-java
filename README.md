# Hospital Patient Management System (Java)

**Module:** PROG6112 Programming 1B | **Student:** Jensen Rajah - ST10442661 | **Institution:** IIE Emeris Westville (Varsity College)

A console application for registering patients and allocating beds in a 20-bed hospital ward.

- **Patients:** register, search, update and delete patients (`Patient`, `Inpatient`, `PatientManager`), with custom exceptions for duplicate IDs and unknown patients.
- **Ward:** a 4 x 5 two-dimensional array of beds (B01 to B20) with allocate and release, and a custom exception for unavailable beds.
- **Reports:** patients sorted by surname or ID using bubble sort.
- **Tests:** 12 JUnit tests in `HospitalSystemTest`.

**Run it:** open `Assignment_1_ST10442661` in NetBeans (Maven project), or run `mvn test` to run the tests.
