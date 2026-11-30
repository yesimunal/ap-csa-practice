# Contributing

Thanks for helping! Teachers and students are both welcome.

## Adding an exercise

1. Create `exercises/unit-N-.../N.TT-name/` (N.TT = course framework topic) with:
   - `README.md` – the task
   - `ClassName.java` – starter code with `// TODO` markers
   - `ClassNameTest.java` – tests using the small `check` helper (copy one from an existing test)
2. Put the full solution in `solutions/unit-N-.../N.TT-name/ClassName.java`.
3. Add a row to the course map in the main `README.md`.
4. Open a pull request. The automatic tests (`run-tests.sh`) must pass.

## Adding an MCQ or FRQ

- MCQs: add to `mcq/unit-N.md` in the same format, with 4 choices, the answer, an explanation and the topic number. If the question traces code, run the code to check the answer.
- FRQs: add a folder under `frq/` like the existing ones, with the solution and a `SCORING.md` in `solutions/frq/`.

## Style

- Stick to the Java subset in the AP CSA Java Quick Reference.
- Keep each exercise small: one concept, 10–30 minutes.
- Be kind in reviews: many contributors are students.
