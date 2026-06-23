---
description: "Workspace agents for code review, analysis, and development tasks"
---

# DLO Crawling Framework — Agents

This workspace provides specialized agents for different development tasks. Select the agent that best fits your current work.

## Available Agents

### Code Reviewer
**Reviews code for bugs, logic errors, security issues, and quality problems**

Use when: auditing JAVA code, checking for vulnerabilities, validating logic correctness, or ensuring project conventions are followed.

- Filters to high-confidence findings only
- Prioritizes by impact: security → bugs → performance
- Language focus: JAVA
- Tools: File reading, workspace search

**Try it:** Select "Code Reviewer" in the agent picker, then paste code or provide a file path to review.

### Codebase Analyst
**Deeply analyzes existing code by tracing execution paths, mapping architecture, and documenting dependencies**

Use when: onboarding to unfamiliar code, understanding how a feature works end-to-end, mapping module dependencies, identifying design patterns before extending a feature.

- Traces execution from entry point through all layers
- Produces Mermaid architecture and dependency diagrams
- Documents patterns, abstractions, and invariants
- Language focus: JAVA
- Tools: File reading, workspace search

**Try it:** Select "Codebase Analyst" in the agent picker, then ask "How does the crawling pipeline work?" or "Map the dependencies of module X".

### Feature Architect
**Designs feature architectures grounded in existing codebase patterns, producing implementation blueprints**

Use when: planning a new feature, deciding which files to create or modify, mapping data flows for new functionality, or creating a build sequence before coding.

- Delegates to Codebase Analyst for deep code analysis
- Produces Mermaid architecture and data flow diagrams
- Specifies files to create/modify, component designs, and build order
- Can scaffold skeleton files on request
- Language focus: JAVA
- Tools: File reading, workspace search, file editing, agent delegation

**Try it:** Select "Feature Architect" in the agent picker, then ask "Design a retry mechanism for failed crawl jobs" or "Plan the architecture for adding webhook notifications".

---

## Creating Requests

1. **Open Copilot Chat** (Ctrl+Shift+Alt+A)
2. **Select agent** from the agent picker dropdown at the top
3. **Describe your task** and provide code or file paths
4. **Review findings** — agents report only high-priority issues

## Quick Tips

- Provide full context: file paths help agents understand your codebase conventions
- Be specific: "review for security issues" vs. "review this file"
- Ask for specific categories: "check for logic bugs" or "find performance problems"
