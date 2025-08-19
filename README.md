# Jpa-practice-custom-generator
jpa practice custom generator using sequence


in postgres check and verify

Bonus: View All Sequence Properties
SELECT * FROM pg_sequences WHERE schemaname = 'public' AND sequencename = 'person_id_seq';

created a sequence in PostgreSQL—now let’s verify it and inspect its current value. Here's how you can check everything step-by-step:

---

### ✅ 1. **Check if the Sequence Exists**

Run this query to confirm the sequence is present:

```sql
SELECT sequence_name
FROM information_schema.sequences
WHERE sequence_name = 'person_id_seq';
```

If it returns a row, your sequence is successfully created.

---

### 🔍 2. **Check the Current Value of the Sequence**

To see the current value **without incrementing** it:

```sql
SELECT last_value FROM person_id_seq;
```

To get the **next value** (and increment it):

```sql
SELECT nextval('person_id_seq');
```

To peek at the **next value without incrementing**, use:

```sql
SELECT currval('person_id_seq');
```

⚠️ Note: `currval()` only works **after** you've called `nextval()` in the same session.

---

### 🧪 Example Workflow

```sql
SELECT nextval('person_id_seq');  -- returns 1
SELECT currval('person_id_seq');  -- returns 1
SELECT nextval('person_id_seq');  -- returns 2
SELECT currval('person_id_seq');  -- returns 2
```

---

### 🛠️ Bonus: View All Sequence Properties

```sql
SELECT * FROM pg_sequences WHERE schemaname = 'public' AND sequencename = 'person_id_seq';
```

This shows:
- `start_value`
- `increment_by`
- `min_value`
- `max_value`
- `last_value`
- `is_cycled`

---


✅ How to Create a Sequence in PostgreSQL


CREATE SEQUENCE person_id_seq
START WITH 1
INCREMENT BY 1
OWNED BY NONE;


- START WITH 1: Begins the sequence at 1.
- INCREMENT BY 1: Increases by 1 each time.
- OWNED BY NONE: Optional—means it's not tied to a specific table column.




