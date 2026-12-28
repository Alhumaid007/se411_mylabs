# Lab 02 - Answers

## In the lab

**Part 1.** Which line fails, and is it at compile time or at run time?

- My prediction: it faild a run time becausse with classcasexpectation and has an integer 
- What happened: Line 12 failed at run time with a ClassCastException. The box holds an Integer, but the cast says it is a String. The compiler could not see this because get() returns Object. After changing to Box<T>, the mistake is reported at compile time.

**Part 3.** What does the compiler say when `max` has no bound, and why?
The compiler says: "The method compareTo(T) is undefined for the type T". It is right because T could be any type, and not every type can be compared. The bound T extends Comparable<T> guarantees that compareTo exists.
**Part 4.** Why does Java refuse to pass a `List<Integer>` to `sum(List<Number>)`?

- My prediction: i think it will work because it holds the sum and all the values and methods are written there 
- After the experiment:Java refuses the call. List<Integer> is not a List<Number>, even though Integer is a subclass of Number. If it were allowed, sum could call numbers.add(3.14) and put a Double into a list of Integers. With List<? extends Number> the call works, but the compiler does not allow adding 3.14 to the list.

## At home

**Q1.** Compiler message for the wrongly ordered pipeline, and what it means:The compiler says: "The method trim() is undefined for the type Integer". After length, the pipeline produces an Integer, and an Integer has no trim method. The compiler finds the wrong order before the program runs.

**Q2.** Why does `then` need its own type parameter `S`? Why is `R` not enough? R is the output type the pipeline already has. The new step may produce a different type, so then needs its own type parameter S. With only R, a step could never change a String into an Integer.

**Q3.** What would go wrong if `then` changed the current pipeline and returned `this`? Pipelines built from the same base would affect each other. For example, if base adds 1, and I build doubled and text from it, the text pipeline would also contain the doubling step. The base pipeline would change too, so it could not be reused safely.

**Q4.** The `List<Transformer<?, ?>>` design: where is a cast needed, and what is lost? A cast is needed in execute, when each result is passed to the next step and when the final result is returned as R. The compiler can no longer check that the output of one step fits the input of the next. A wrong order would only fail at run time with a ClassCastException.
