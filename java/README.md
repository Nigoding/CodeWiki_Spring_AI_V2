# CodeWiki Java Agent Runtime

This module now follows a Spring-oriented architecture instead of a direct Python-to-Java translation.

## Highlights

- Spring IoC manages agents, tools, repositories, services, and the LLM client.
- `ModuleDocumentationOrchestrator` owns the application flow for one module.
- `AgentSelector` chooses between `ComplexModuleAgent` and `LeafModuleAgent`.
- `ToolRegistry` discovers all `Tool` beans and exposes only the tools allowed by the selected agent.
- `AgentExecutor` runs the JSON-based think-act loop against the configured `LlmClient`.
- Repositories and runtime settings are injected through `@ConfigurationProperties`.

## Main Flow

1. `DocumentationApplicationService` receives a `ModuleTask`.
2. `ModuleDocumentationOrchestrator` loads module state and checks skip rules.
3. `AgentSelector` picks a Spring-managed agent strategy.
4. The agent delegates execution to `AgentExecutor`.
5. `ToolRegistry` resolves tool beans for the active agent.
6. `DocumentationPersistenceService` writes markdown and the updated module tree.

## Key Packages

- `com.codewiki.agent.application`: application services and orchestration
- `com.codewiki.agent.agent`: agent strategies
- `com.codewiki.agent.config`: Spring configuration and properties
- `com.codewiki.agent.core`: execution loop and shared runtime primitives
- `com.codewiki.agent.llm`: LLM abstraction and HTTP adapter
- `com.codewiki.agent.repository`: filesystem persistence
- `com.codewiki.agent.service`: orchestration support services
- `com.codewiki.agent.tool`: tool implementations and registry

## Configuration

Defaults live in `src/main/resources/application.yml`.

- `codewiki.agent.*`: thresholds, filenames, loop settings
- `codewiki.llm.*`: endpoint, model, API key, timeouts

## Runtime Protocol

The LLM is expected to return one JSON object per step:

```json
{"type":"final","content":"# Module documentation\n..."}
```

or

```json
{"type":"tool_call","tool":"read_code_components","args":{"componentIds":["A","B"]}}
```
