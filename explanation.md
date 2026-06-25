# Memory Leak Demo

## What is the problem?
A static List continuously stores objects without releasing references, causing heap memory to grow indefinitely.

## Why GC fails?
Garbage Collector only removes objects that are NOT reachable.
In this case, objects are still referenced by a static variable, which is a GC root.
Therefore, they remain reachable and are not collected.

## What causes leak?
- Static reference (lives for entire program)
- Continuous allocation (infinite loop)
- No removal of objects

## Fix
Use a local variable instead of a static reference.
Local variables go out of scope after each iteration, making objects unreachable and eligible for GC.

## Key Difference (Leak vs Fix)
LeakDemo: Objects remain reachable → memory not freed  
FixedDemo: Objects become unreachable → GC frees memory

## What I learned
Garbage Collector works on reachability, not usefulness.
A memory leak in Java happens when objects are still referenced but no longer needed.