# Sim_IVY Reloaded

A simulator of the IVY-1 processor that runs in the browser. It reimplements Sim_IVY 1.2, the Java application Antonio Moreno Pérez wrote in 2005 and 2006. The interface is in Spanish and English.

**[Open the simulator](https://marvintm.github.io/Sim_IVY_Reloaded/)**

## Run it on your computer

You need Node.js 22 or later.

```sh
npm install
npm run dev
```

Open the address it prints. `npm run build` writes the whole application to one file, `dist/index.html`. Open it directly or put it on any web server.

## Check it

| Command | What it checks |
|---|---|
| `npm test` | Engine, session and formatting. Includes the recordings and random programs captured from the original JAR. |
| `npm run build && npm run test:browser` | The acceptance walkthroughs, in the installed Google Chrome |

## Find your way around

| Folder | Contents |
|---|---|
| `src/core` | Assembler and processor. No interface code. |
| `src/session` | Playback, history, editing, examples and saving |
| `src/ui`, `src/i18n` | Interface and its two languages |
| `docs` | [Specifications and IVY-1 reference](docs/README.md), including the [defects of version 1.2 that are corrected](docs/ivy-1-reference.md#8-corrected-defects) |
| `original` | The 2006 program, report and examples, unchanged |
| `recovered` | Java source decompiled from the JAR, for reference |
| `probes`, `scripts` | Development tools: comparison with the JAR and generated files |

## License

[MIT](LICENSE)
