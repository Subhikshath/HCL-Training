# Day 11 – Code Review Report

## Project: Prompt & Review Drill

### Objective

Compare Java code generated using a vague prompt and a specific prompt, then review and improve the StudentService implementation.

## 1. Prompt Comparison

### Vague Prompt

"Create a Student class in Java."

The generated class contained basic student fields and a constructor, but lacked proper encapsulation, validation, and standard POJO methods.

### Specific Prompt

"Create a Java Student POJO with private fields, constructors, getters, setters, age validation, name and email validation, and toString()."

The specific prompt produced a more structured and complete class.

### Comparison

| Feature | Vague Prompt | Specific Prompt |
|---|---|---|
| Private fields | No | Yes |
| Constructors | Parameterized | Both constructors |
| Getters and setters | No | Yes |
| Age validation | No | Yes |
| Name validation | No | Yes |
| Email validation | No | Basic validation |
| toString() | No | Yes |

## 2. StudentService Code Review

| No. | Issue Found | Fix Applied |
|---|---|---|
| 1 | Student fields were not private | Used private access modifiers |
| 2 | Getters and setters were missing | Added getters and setters |
| 3 | Age accepted invalid values | Added age range validation |
| 4 | Empty student names were accepted | Added name validation |
| 5 | Invalid email values were accepted | Added basic email validation |
| 6 | Duplicate student IDs were possible | Added duplicate ID checking |
| 7 | Null student objects could be added | Added null checking |
| 8 | Missing students were not handled during update or delete | Added not-found exception handling |

## 3. Improvements

- Improved code readability and maintainability.
- Applied encapsulation.
- Added input validation.
- Prevented duplicate student records.
- Added proper error handling for missing records.

## 4. Conclusion

This exercise demonstrated that specific prompts produce more structured code than vague prompts. It also highlighted the importance of reviewing AI-generated code to identify missing validations, security concerns, and potential logical errors before using it in an application.