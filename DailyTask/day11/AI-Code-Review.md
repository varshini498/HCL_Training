# Day 11 – AI Code Review

## Review Table

| No. | Class | Issue Found | Fix Applied |
|---|---|---|---|
| 1 | StudentService | Negative search ID accepted | Added ID validation |
| 2 | StudentService | Zero deletion ID accepted | Added ID validation |
| 3 | StudentService | Missing explicit update ID validation | Added target ID validation |
| 4 | Student | Student ID could be changed | Restricted ID modification |
| 5 | Student | Uninitialized students were considered equal | Corrected equals() |

## Review Checklist

- Encapsulation
- Defensive copying
- equals() and hashCode()
- Null handling
- Collection choice
- Exception handling

## Result

Reviewed five findings across Student and StudentService. All 28 demonstration and regression tests passed successfully.