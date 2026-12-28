# bridgelabz-training

Daily practice and assignments from the Capgemini training.

## Branches

| Branch | Contents |
| --- | --- |
| `main` | Only this `README.md`: overview, file list and daily log |
| `dev` | Empty project skeleton: `.gitignore` and the topic folders |
| `feature/core-programming` | All solutions in topic-wise folders, cut from `dev` |

The feature branch is not merged into `dev` or `main`. Maven is not used yet.

## Files on `feature/core-programming` (98 programs)

| Folder | Programs | Files |
| --- | --- | --- |
| `programprerequisites/` | 10 | `AddTwoNumbers`, `AreaOfCircle`, `AverageOfThreeNumbers`, `CelsiusToFahrenheit`, `KilometersToMiles`, `PerimeterOfRectangle`, `PowerCalculation`, `SimpleInterest`, `VolumeOfCylinder`, `WelcomeToBridgelabz` |
| `programmingelement/level1/` | 16 | `AverageMarks`, `BasicCalculator`, `DistanceConverter`, `EarthVolume`, `FeetConverter`, `HandshakeCount`, `HarryAge`, `HeightConverter`, `KilometerToMile`, `PenDistribution`, `ProfitAndLoss`, `SquareSide`, `StudentFeeDiscount`, `TotalPrice`, `TriangleArea`, `UniversityDiscount` |
| `programmingelement/level2/` | 12 | `AthleteRounds`, `CelsiusToFahrenheit`, `ChocolateDivision`, `DoubleOpt`, `FahrenheitToCelsius`, `IntOperation`, `PoundsToKilograms`, `QuotientRemainder`, `SimpleInterest`, `SwapNumbers`, `TotalIncome`, `TravelComputation` |
| `controlflow/level1/` | 15 | `DivisibleByFive`, `FactorialFor`, `FactorialWhile`, `LargestOfThree`, `NaturalNumberSum`, `NaturalSumFor`, `NaturalSumWhile`, `NumberSign`, `RocketCountdownFor`, `RocketCountdownWhile`, `SmallestOfThree`, `SpringSeason`, `SumUntilZero`, `SumUntilZeroOrNegative`, `VotingEligibility` |
| `controlflow/level2/` | 14 | `EmployeeBonus`, `FactorsFor`, `FactorsWhile`, `FizzBuzzFor`, `FizzBuzzWhile`, `GreatestFactorFor`, `GreatestFactorWhile`, `MultiplesFor`, `MultiplesWhile`, `MultiplicationTable`, `OddEvenNumbers`, `PowerFor`, `PowerWhile`, `YoungestAndTallestFriend` |
| `controlflow/level3/` | 11 | `AbundantNumber`, `ArmstrongNumber`, `BodyMassIndex`, `Calculator`, `DayOfWeek`, `DigitCount`, `HarshadNumber`, `LeapYear`, `LeapYearLogical`, `PrimeNumber`, `StudentGrade` |
| `arrays/level1/` | 10 | `CopyMatrixToArray`, `FactorsArray`, `FizzBuzzArray`, `MeanHeight`, `MultiplicationTable`, `NumberCheck`, `OddEvenArrays`, `StoreAndSum`, `TableSixToNine`, `VotingCheck` |
| `arrays/level2/` | 10 | `BodyMassIndex`, `BodyMassIndex2D`, `DigitFrequency`, `EmployeeBonus`, `LargestDigits`, `LargestDigitsResized`, `ReverseNumber`, `StudentGrades`, `StudentGrades2D`, `YoungestAndTallest` |

## How to run

Switch to the feature branch and run these from the repository root (Java 11 or later):

```bash
git switch feature/core-programming
java arrays/level1/VotingCheck.java
java controlflow/level1/SpringSeason.java 4 15
java controlflow/level3/DayOfWeek.java 12 27 2026
```

## Daily log

| Date | Topic folder | Work done | Issues faced |
| --- | --- | --- | --- |
| 21-12-2026 | programprerequisites | Java fundamentals and prerequisite programs | Prerequisite programs stayed on my laptop and were not pushed to the repository |
| 22-12-2026 | programmingelement | Created the repository and overview README, studied programming elements | Handout says 1 km = 1.6 miles; the correct relation is 1 mile = 1.6 km |
| 23-12-2026 | programmingelement | Project skeleton on `dev`, pushed programming element programs | Handout repeats question numbers 10 and 11; some Level 1 programs went into `level2` |
| 24-12-2026 | arrays | Studied the Java arrays material | Handout sample `class 2DArray` cannot compile, as a class name cannot start with a digit |
| 25-12-2026 | controlflow | Pushed control flow Level 1, 2 and 3 programs | Commit message missed the name prefix; README named a branch that did not exist |
| 26-12-2026 | methods | Studied the Java methods material and the revised repository guide | Separate branches per topic did not match the guide |
| 27-12-2026 | All topics | Reviewed the uploaded branches against the revised guide | Branch was named `coreprogramming` instead of `core-programming` |
| 28-12-2026 | programmingelement, arrays | Added remaining programming element programs and arrays Level 1 and 2, restructured branches without Maven | Maven is not covered yet, so it was dropped; pound hint is reversed; arrays question 4 says program 2 but means program 3 |
