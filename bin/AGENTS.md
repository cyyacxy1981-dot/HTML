# AGENTS.md

This file provides guidance to Codex (Codex.ai/code) when working with code in this repository.

## Project Overview

A learning/practice project containing self-contained HTML demos (vanilla JS) and a minimal Python CSV-writing framework. The HTML files explore DOM manipulation, async patterns, and UI design without frameworks or build tools.

## Commands

```bash
# Run the CSV writer example (produces out.csv)
python examples/cli_write.py out.csv

# Run the CSV writer with custom delimiter
python examples/cli_write.py out.csv --delimiter "|"

# Use the CSVWriter in Python
python -c "from csv_framework.writer import CSVWriter; CSVWriter.write_dicts_to_file('test.csv', [{'a': 1}], fieldnames=['a'])"
```

There are no build steps, tests, or linters — the HTML files open directly in a browser.

## Architecture

### HTML Demos (`*.html`)

All HTML files are self-contained (CSS in `<style>`, JS in `<script>`) with no external dependencies or build tools.

| File | Topic | Key Techniques |
|------|-------|----------------|
| `a.html` | Ajax wrapper example | `XMLHttpRequest` encapsulation, promise-like callbacks, JSONPlaceholder API, GET/POST/error handling |
| `b.html` | Login page | Glassmorphism design, `backdrop-filter`, `submit` event listener, form validation, mock credential check |
| `login.html` | Login page | Gradient design, CSS animations (`slideUp`, `shake`, `spin`, `fadeInDown`), `Promise`-based mock login, `localStorage`, toast notifications |
| `csv_viewer.html` | CSV file viewer | `FileReader` API, CSV parser (handles quoted fields/embedded commas/newlines), dynamic `<table>` rendering, drag-and-drop, responsive layout |

### Python CSV Framework (`csv_framework/`)

```
csv_framework/
  __init__.py        # Package init, exports writer
  writer.py          # CSVWriter class
examples/
  cli_write.py       # CLI entry point using argparse
```

**`CSVWriter`** (in `writer.py`):
- Dual-mode: dict mode (with `fieldnames`) and sequence mode (without)
- Context manager support (`with CSVWriter(...) as w:`)
- `write_row(row)` — single row
- `write_rows(rows)` — batch write
- `write_dicts_to_file(...)` — static convenience method
- Configurable delimiter and encoding

No tests exist. No type stubs or pyproject.toml — the framework is used by importing directly.

## Style Conventions

- **HTML/CSS**: Chinese comments (`/* ========== */`), BEM-like class names, CSS custom properties avoided (plain values)
- **JavaScript**: `var` (older demos), `const`/`let` (newer demos), ES5 function syntax in most files, `'use strict'` in `csv_viewer.html`
- **Python**: Type hints throughout, Google-style docstrings, snake_case naming
 
 ## Preferences

- **Language**: Always respond in Chinese (中文). All explanations, code comments (where new), and conversation should use Chinese.
