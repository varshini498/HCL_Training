# Defect and Code Quality Summary

## 1. Test Results

| Test Class | Tests | Passed | Failed |
|---|---:|---:|---:|
| GradeCalculatorTest | 9 | 9 | 0 |
| StudentServiceTest | 2 | 2 | 0 |
| StudentControllerTest | 2 | 2 | 0 |
| Total | 13 | 13 | 0 |

All 13 tests passed with zero failures, errors and skipped tests.

## 2. Code Coverage Report

Tool: JaCoCo

| Coverage Metric | Percentage |
|---|---:|
| Instruction Coverage | 96.45% |
| Branch Coverage | 100.00% |
| Line Coverage | 93.55% |
| Complexity Coverage | 93.75% |
| Method Coverage | 91.67% |
| Class Coverage | 100.00% |

### What Code Coverage Proves

- Measures how much application code is executed during testing.
- Identifies untested instructions, methods and branches.
- Helps identify areas requiring additional tests.

### What Code Coverage Does Not Prove

- Does not guarantee defect-free software.
- Does not guarantee correct business logic.
- Does not guarantee security or performance.
- High coverage does not necessarily mean high-quality tests.

## 3. Code Quality Scan

Tool: PMD 7.7.0

| Severity | Findings |
|---|---:|
| Priority 1 - High | 0 |
| Priority 2 - Medium High | 0 |
| Priority 3 - Medium | 0 |
| Priority 4 - Medium Low | 0 |
| Priority 5 - Low | 0 |
| Total | 0 |

No violations were reported by the configured PMD ruleset.

## 4. Defect Summary

- Test failures: 0
- Test errors: 0
- PMD violations reported: 0
- Uncovered instructions: 5
- Uncovered lines: 2
- Uncovered methods: 1

## 5. Conclusion

All implemented tests passed successfully. The application
achieved 100% branch coverage and 93.55% line coverage.

No code-quality violations were reported by PMD.
However, these results do not guarantee that the application
is completely defect-free.
