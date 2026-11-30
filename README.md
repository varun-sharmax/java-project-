# Pet Vaccination Schedule Tracker - CE-1

## Requirements
- JDK 17 or later recommended
- VS Code with Extension Pack for Java (or another Java IDE)

## Run in VS Code
1. Open the `PetVaccinationTracker_CE1` folder in VS Code.
2. Make sure the JDK is installed and configured.
3. Open `src/Main.java`.
4. Click **Run** above `main()`.

All Java source files are inside `src/`. The project uses packages:
- `model`
- `enums`
- `service`
- `exception`
- `util`

## Important data-storage note
This CE-1 version does not use File Handling or a database. Owners, pets, vaccines, and vaccination records are held in Java collections (`ArrayList` and `HashMap`) in RAM. Data is lost when the application closes.

## CE-1 features
- Owner registration, search, and display
- Pet registration, search, display, and owner-wise listing
- Four pet species: DOG, CAT, BIRD, RABBIT
- Vaccine catalogue: add, search, display, update
- Record completed vaccinations
- Automatic next-dose date calculation when an interval is configured
- Pet-wise vaccination history
- Project statistics
- Input validation and custom exception handling

## Vaccine schedule caution
The recommended age and interval are configurable catalogue values for this academic project. They are not veterinary advice. Actual vaccination schedules should be confirmed with a veterinarian.

## Suggested test sequence
1. Register an owner (example ID: O101).
2. Register a pet linked to O101 (example ID: P101).
3. Add a vaccine for the same species (example ID: V101).
4. Record a completed vaccination (example ID: R101).
5. Open Vaccination History and enter P101.
6. Try duplicate IDs and invalid IDs to test exception handling.
