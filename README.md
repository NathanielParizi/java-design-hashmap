# Design HashMap in Java

This integer key-value map uses an array of buckets. Each bucket holds a linked list of entries. Lookup compares the full key within the chosen bucket, so different keys can share a bucket. For example, 1 and 17 initially collide. Updating key 1 changes its value in place, and removing it leaves key 17 accessible.

- **put(key, value)** inserts a new mapping or overwrites the existing value.
- **get(key)** returns the stored value, or -1 for an absent key. The interview convention uses nonnegative values so a miss is unambiguous.
- **remove(key)** unlinks the matching entry if present.

Before a new insertion would exceed 75% occupancy, the map doubles its bucket count and rehashes all existing entries. The bucket count is capped at 2³⁰.

## Big O complexity

| Operation | Expected time with well-distributed keys | Worst-case time |
| --- | --- | --- |
| put | O(1) amortized | O(n) |
| get or remove | O(1) | O(n) |

Here n is the number of mappings. A collision chain can contain all n entries. A resize also takes linear time, but doubling spreads that cost across insertions. Storage is O(n + b) for b allocated buckets. The map retains its bucket array after removals.

## Run

```sh
javac MyHashMap.java
java MyHashMap
```

Expected output

```text
30
-1
20
```
