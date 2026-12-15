# Healthcare Billing System

An Healthcare billing app for a healthcare visit. A Kotlin/Micronaut backend calculates the bill, and a React(Vite) frontend form collects information and displays the result.

## Project layout

Project-BIlling/
 backend -   Kotlin + Micronaut REST API, JUnit 5 tests
 frontend -   React + Vite form and bill summary

## Requirements

- JDK 21
- Node.js
- Git

## Run the backend

cd backend
To run unit and API tests - ./gradlew test
Start the server with - ./gradlew run


### API

POST /api/bill

Request:

JSON
{
  "specialty": "Ortho",
  "yearsOfExp": 15,
  "priorCompletedVisits": 3
}


Response:

JSON
{
  "fees": 800.00,
  "discount": 24.00,
  "GST": 93.12,
  "total": 869.12,
  "insurance": 782.21,
  "copay": 86.91
}

specialty values will be Ortho and Cardio.

## Run the frontend

cd frontend
npm install
npm run dev


## Bill calculation:

1. Discount: 1% per prior completed visit, maxed at 10%. Applied to the consultation fee.
2. GST: 12% on the fee after discount.
3. Total: fee after discount plus GST.
4. Insurance: 90% of the total.
5. Co-pay: the remaining 10% of the total.

## Assumptions

- GST is applied after the discount, not before.
- Experience tiers are: under 20 years, 20–29 years, and 30 years or more.
- There's no database, so the number of completed visits is entered by the user in given form.
- The discount cap is 10%, so 10 or more prior visits all give 10%.
- Money is rounded to two decimal places, half-up, at each step.


## Tests

- Unit tests cover fee tiers, the discount cap, the full bill calculation, and the example from the assignment.
- An API test starts the Micronaut server and checks the `POST /api/bill` response.
- No database or external services are needed to run the tests.


## Development approach

- Tests were written before the code they test.
- Each change was committed on its own, with a message describing what changed.

## Setup notes

The project scaffolding (Gradle setup, Micronaut project files, and Vite setup) was generated with some online documentation. The billing logic, its tests, and the form's API wiring were written by hand.

## Debugging notes

- 400 response from `/api/bill`: Micronaut returned "Failed to convert argument [billRequest]". The cause was a field name mismatch in the frontend. The form stored the specialty as `doctorSpeciality`, but the request read `form.specialty`, so the field was missing from the body.
- Blocked module load in Vite: A broken `BillSummary.jsx` (an extra `= bill` after the array) caused a parse error.
- Stale server responses:  400 mentions an old enum value (for example, `ORTHO` instead of `Ortho`), an old server was running on port 8080. Restart of the srever helps.

## Future work

- Multi-page form with predefined fields
- Look up patient and doctor details by unique ID (NPI or member ID) from a database
- Validation: NPI format (10 digits), DOB format, practice start date not in the future, non-negative years and visits
- Accessibility checks and a may be receipt style bill layout
- Loading state on the submit button, disabled until required fields are filled

## References

- [BigDecimal (Java 26)](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/math/BigDecimal.html)
- [BigDecimal (Java 17)](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/math/BigDecimal.html)
- [Micronaut Core guide](https://micronaut-projects.github.io/micronaut-core/latest/guide/index.html)
- [Micronaut Serialization: Serdeable](https://micronaut-projects.github.io/micronaut-serialization/2.16.1/api/io/micronaut/serde/annotation/Serdeable.html)
- [Micronaut security test guide](https://micronaut-projects.github.io/micronaut-guides/latest/micronaut-security-test-gradle-kotlin.html) (consulted; this project does not use security yet)