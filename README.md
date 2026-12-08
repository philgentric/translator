# Translator Module

This module provides LLM-based translation functionality using LangChain4j with Ollama.

## API Versions

The translator module maintains compatibility between different LangChain4j versions:

- **Ollama1.java**: Uses modern LangChain4j 1.10.0+ API
- **Ollama.java**: Contains legacy LangChain4j 0.36.2 API for backward compatibility

## Usage

The main translator class uses the new API by default (USE_NEW_API = true in Ollama1.java).

To switch to legacy API:
1. Set `USE_NEW_API = false` in `Ollama1.java`
2. The system will fall back to the older LangChain4j 0.36.2 API

## Dependencies

- LangChain4j 0.36.2 (legacy) or 1.10.0+ (modern)
- Ollama backend server
- Jackson for JSON parsing