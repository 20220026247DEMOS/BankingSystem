

| Category | Issue |
| :---- | :---- |
| Naming conventions | Parameters named a and sc are unclear. Using amount and scanner parameters improves readability. |
| Code formatting | Excessive blank lines and unnecessary spaces appear after braces { and between every statement in main(), deposit(), and withdraw(). |
| Logical errors | Accounts are not checked for positivity so inputting a negative in deposit subtracts the balance while it adds when withdrawing a negative number. |
| Input Validation | Allows 0 and negative input which should be rejected. |
| Exception handling | Typing strings or letters during choice or amount crashes the program. |
| Encapsulation | accountName and balance lack private access modifiers making other classes in the same package access and modify balance directly without going through deposit() or withdraw(). |
| Security | Any person with the application can access John’s account without asking for any pin numbers, identification, or password. |
| Maintainability | Hard coding John into the account and using static fields prevents supporting multiple bank accounts. |
| Software reliability | Using double for currency causes binary floating-point rounding errors and Scanner is not closed before exiting. |
| Testing | Logic is tightly coupled to System.in and System.out inside main(), making it impossible to run unit tests for edge cases (such as exact-balance withdrawals, negative inputs, zero amounts, or invalid menu choices). |

