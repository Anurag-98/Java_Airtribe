# Design Notes

## Why ArrayList instead of Array?

ArrayList provides dynamic resizing and easier insertion/removal.
Arrays have fixed size and require manual resizing logic.

---

## Where static was used and why?

Static members were used in IdGenerator to generate unique IDs globally.

Only one counter is required per entity type, hence static is appropriate.

---

## Inheritance Usage

Person is a base class for Student.

This avoids duplication of common fields like firstName and lastName and allows polymorphic behavior via getDisplayName().

---

## Clean Code Practices

- Small focused methods
- Meaningful names (addStudent, getStudentById)
- Separation of concerns:
  - Entity → Data
  - Service → Logic
  - UI → Display
- Centralized validation via InputValidator
- Custom exceptions for clarity
