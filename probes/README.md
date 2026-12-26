# Probes

Development tools that compare the engine with the original Sim_IVY 1.2. The web application never uses them, and running the tests does not need Java.

`mypackage/Probe.java` runs programs on the original JAR and records every register, pipeline field and signal. `tests/fixtures/` holds the traces of 40 random programs produced by `scripts/generate-programs.mjs 160 2005`, which `tests/core/differential.test.ts` replays.

Each line of `programs.txt` is `initial R0–R7;assembly=word;...`. The probe rejects nothing: it runs the given word and reports on stderr when the 1.2 assembler disagrees. It needs a JDK with `-Djava.awt.headless=true` and leaves temporary history files behind, so run it from a disposable directory.
