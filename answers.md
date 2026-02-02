# Answers — Class 5: ViewModel

Answer all questions below.

- Write **short but clear explanations**
- Do **not** delete the questions

---

## 1. What is `ViewModel` and what is it's purpose?

**Your answer:**

```text
ViewModel is a class that stores and manages UI-related data.
Its main purpose is to keep the UI state during configuration
changes such as screen rotation and to separate UI logic
from business logic.
```

---

## 2. Why is `data class` used for classes that hold state data? Why not just use a regular class?

**Your answer:**

```text
Data class is used because it automatically provides useful
functions like equals(), copy(), toString() and hashCode().
This makes state comparison, copying and debugging easier.
A regular class would require writing this code manually.

```

---

## 3. What are the differences between `StateFlow` and `mutableStateOf`? When to use them?

**Your answer:**

```text
StateFlow is a Flow-based observable state designed for
business logic and ViewModel. It supports coroutines
and multiple collectors.

mutableStateOf is a Compose-specific state holder used
directly in UI code. It is simpler but limited to Compose.

StateFlow is used in ViewModel.
mutableStateOf is used inside Composables.
```
