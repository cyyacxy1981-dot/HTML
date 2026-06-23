# DLO Crawling Framework — Project Rules & Instructions

## Agent Rules

- Think before acting. Read existing files before writing code.
- Be concise in output but thorough in reasoning.
- Prefer editing over rewriting whole files.
- Do not re-read files you have already read.
- Test your code before declaring done.
- No sycophantic openers or closing fluff.
- Keep solutions simple and direct.
- User instructions always override this file.

## Agent Capabilities

| Agent | Tools | Focus |
|---|---|---|
| Code Reviewer | read, search | Python code review, confidence ≥80 only |
| Codebase Analyst | read, search | Trace execution, map architecture, Mermaid diagrams |
| Feature Architect | read, search, edit, agent | Design blueprints, delegates to Codebase Analyst, Claude Opus 4.6 |

## Key Conventions

- Language focus: Python
- Feature Architect delegates deep analysis to Codebase Analyst
- Code Reviewer only reports issues with confidence score ≥ 80
- Code Reviewer prioritizes: security → logic bugs → performance → maintainability
- Codebase Analyst produces Mermaid diagrams for architecture and dependencies
- Feature Architect makes decisive choices (no multiple-option presentations)
- No copilot-instructions.md or .instructions.md at root level

## Python Runtime Policy (Mandatory)

- Never scan or auto-discover external Python environments outside this project.
- Always and only use the project-local `venv/` environment as the Python runtime when it is available.
- If `venv/` is not found or is not configured, use `uv run` with the generated `.venv/` as the fallback runtime.
- If both `venv/` and `.venv/` exist, `venv/` takes precedence.

## Testing Fixture Adaptation Policy

- When production code migrates from dict-based data to Pydantic models, prefer using an AttrDict-based test fixture adapter first.
- Use AttrDict to provide both key-based and attribute-based access in tests, so existing assertions can remain stable.
- Apply this as the default strategy to minimize broad, low-value test rewrites caused only by data container type changes.
- Rewrite tests to pure model fixtures only when the test intent explicitly requires model validation behavior.
