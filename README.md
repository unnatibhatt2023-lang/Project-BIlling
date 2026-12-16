# Healthcare Billing System

A Healthcare billing app for a healthcare visit. A Kotlin/Micronaut backend calculates the bill, and a React(Vite) frontend form collects information and displays the result.

## Project structure

```
Project-BIlling/
├── backend/           Kotlin + Micronaut API and tests
│   └── src/
│       ├── main/kotlin/com/example/
│       │   ├── Application.kt
│       │   └── billing/
│       │       ├── Billing.kt          billing rules
│       │       └── api/
│       │           ├── BillAPI.kt         request and response classes
│       │           └── BillController.kt
│       └── test/kotlin/com/example/billing/
│           ├── BillcalTest.kt          billing unit tests
│           └── api/billAPITest.kt      API test
├── frontend/          React + Vite form and bill summary
│   └── src/
│       ├── App.jsx
│       ├── api/billing.js
│       └── components/BillSummary.jsx
├── docs/screenshots/  README images
└── README.md
```

## Requirements

- JDK 21
- Node.js
- Git

## Run the backend

- cd backend
1. To run unit and API tests - ./gradlew test
2. Start the server with - ./gradlew run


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

- cd frontend
1. npm install
2. npm run dev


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

The project scaffolding (Gradle setup, Micronaut project files, and Vite setup) was generated with some online documentation. The billing logic, its tests, and the form's API wiring were written by hand. I used AI to help prepare the README file. I first consolidated all my notes and thoughts into a single document and then used AI to organize and structure them into the README.


## Debugging notes

- 400 response from `/api/bill`: Micronaut returned "Failed to convert argument [billRequest]". The cause was a field name mismatch in the frontend. The form stored the specialty as `doctorSpeciality`, but the request read `form.specialty`, so the field was missing from the body.
- Blocked module load in Vite: A broken `BillSummary.jsx` (an extra `= bill` after the array) caused a parse error.
- Stale server responses:  400 mentions an old enum value (for example, `ORTHO` instead of `Ortho`), an old server was running on port 8080. Restart of the srever helps.
- I referred to Stack Overflow for additional help with debugging and troubleshooting.


## Screenshot

![Bill form and summary](docs/screenshots/local_frontend_image.png)

## Future work

- Multi-page form with predefined fields
- Look up patient and doctor details by unique ID (NPI or member ID) from a database
- Validation: NPI format, DOB format, practice start date not in the future, non-negative years and visits
- Accessibility checks and a may be receipt style bill layout
- Loading state on the submit button, disabled until required fields are filled

## UI notes

- The current UI is intentionally basic. The focus of this assignment is the billing logic and the API, so the form uses plain HTML elements with minimal styling.

- The interface could be improved with CSS, JavaScript, and React, and the page design could follow a Figma design.


## Personal Notes to compare Rails with Kotlin, Micronaut;

## Basics

- Define a method: Rails uses `def`. Kotlin uses `fun`. Example: `fun calculateBill(...)` in `Billing.kt`.
- Types: Ruby checks types at runtime. Kotlin checks them at compile time, so `yearsOfExp: Int` rejects a string before the app runs.
- Nullable values: Ruby uses `nil` and `&.`. Kotlin uses `null`, a `?` type, and `!!` to assert non-null. Example: `response.body()!!` in the test.
- String interpolation: Ruby uses `"#{x}"`. Kotlin uses `"$x"` or `"${x}"`.
- Single-expression methods: Ruby returns the last line automatically. Kotlin can write `fun f() = expression`, or use `return` in a block body.

## Web layer

- Routes: Rails uses `config/routes.rb`. Micronaut uses annotations on the class. Example: `@Controller("/api/bill")` in `BillController.kt`.
- Controller: Rails uses a class that inherits from `ApplicationController`. Micronaut uses a plain class with annotated methods. Example: `BillController.createBill`.
- Request input: Rails reads `params[:bill]` and uses strong params. Micronaut binds the body with `@Body billRequest: BillRequest`.
- JSON output: Rails uses `to_json` or `jbuilder` views. Micronaut uses `@Serdeable` on the class. Example: `BillResponse`.
- Bad input: Rails usually checks `params` by hand. Micronaut returns a 400 automatically when the body can't be converted to `BillRequest`.

## Data and types

- Model or DTO: Rails uses ActiveRecord or a plain class. Kotlin uses `data class`. Examples: `Bill` and `BillRequest`.
- Money: Ruby uses `BigDecimal`. Kotlin uses `java.math.BigDecimal` with `setScale`. Example: `money()` in `Billing.kt`, which rounds to two places.
- Constants and choices: Ruby uses constants or symbols. Kotlin uses `enum class`. Example: `enum class Specialty { Ortho, Cardio }`.
- Extending a class: Ruby uses monkey-patching or modules. Kotlin uses extension functions. Example: `fun Bill.toResponse()` in `Dtos.kt`.

## Project setup

- Dependencies: Rails uses a `Gemfile` with Bundler. Micronaut uses `build.gradle` with Gradle. Example: `backend/build.gradle`.
- Start the server: Rails uses `rails server`. Micronaut uses `./gradlew run`, which needs a `main` function. Example: `Application.kt`, which was missing and caused the early error.
- Scaffolding: Rails uses `rails new`. Micronaut uses Micronaut Launch. Example: the generated `build.gradle` and `Application.kt`.
- Frontend: Rails uses ERB views or Hotwire. Here the frontend is a separate React app built with Vite in `frontend/`.

## Testing

- Run tests: Rails uses `bundle exec rspec`. Kotlin uses `./gradlew test` with JUnit 5. Examples: `BillCalTest` and `BillAPITest`.
- API tests: Rails uses request specs. Micronaut uses `@MicronautTest` with an `@Client`. Example: `BillAPITest` posts to `/api/bill`.

## More differences

- Compile errors come first. Kotlin reports type mismatches and typos before the app runs.
- Micronaut has no autoloading. Rails finds a class from its file name. Micronaut needs its entry point and packages set up explicitly, which is why `Application.kt` mattered.
- Errors are typed. A bad request body returns a 400 because Micronaut can't convert it to `BillRequest`.

## References

- [BigDecimal (Java 26)](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/math/BigDecimal.html)
- [BigDecimal (Java 17)](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/math/BigDecimal.html)
- [Micronaut Core guide](https://micronaut-projects.github.io/micronaut-core/latest/guide/index.html)
- [Micronaut Serialization: Serdeable](https://micronaut-projects.github.io/micronaut-serialization/2.16.1/api/io/micronaut/serde/annotation/Serdeable.html)
