class Stack<T> {
    val stack = mutableListOf<T>()

    fun push(item: T) {
        stack.add(item)
    }

    fun pop(): T? = if (stack.isEmpty()) null else stack.removeLast()

    fun isEmpty(): Boolean = stack.isEmpty()
}