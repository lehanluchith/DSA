# Java Data Structures & Algorithms

A modular Java repository containing implementations of core **Data Structures** and **Algorithms**, organized into clean, self-contained packages under `src/`.

## Repository Structure

```text
src/
├── algorithms/
│   ├── searching/
│   │   ├── BinarySearch.java
│   │   ├── LinearSearch.java
│   │   └── SearchInsertPosition.java
│   └── sorting/
│       ├── BubbleSort.java
│       ├── DutchNationalFlag.java
│       ├── InsertionSort.java
│       ├── MergeSort.java
│       ├── QuickSort.java
│       ├── RearrangeMaxMinInPlace.java
│       ├── SelectionSort.java
│       ├── SortedArraysMerge.java
│       └── SquaresOfSortedArray.java
└── datastructures/
    ├── arrays/
    │   ├── Minimum.java
    │   ├── MissingNumber.java
    │   ├── MoveZeros.java
    │   ├── PalindromeString.java
    │   ├── PrintArray.java
    │   ├── RemoveEvenInteger.java
    │   ├── ResizeArray.java
    │   ├── ReverseArray.java
    │   └── SecondMaximum.java
    ├── graphs/
    │   └── undirected/
    │       ├── ConnectedComponents.java
    │       ├── GraphAdjacencyList.java
    │       ├── GraphAdjacencyMatrix.java
    │       └── NumberOfIslands.java
    ├── hashing/
    │   ├── ContainsDuplicate.java
    │   └── HashTable.java
    ├── linkedlists/
    │   ├── doubly/
    │   │   └── DoublyLinkedList.java
    │   └── singly/
    │       ├── circular/
    │       ├── AddTwoNumbers.java
    │       ├── DeleteNode.java
    │       ├── DetectLoop.java
    │       ├── FloydCycleDetectionAlgorithm.java
    │       ├── InsertNodeSortedSLL.java
    │       ├── MergeTwoSLL.java
    │       ├── MiddleNode.java
    │       ├── NthNodeFromEnd.java
    │       ├── RemoveDuplicatesSortedSLL.java
    │       ├── RemoveLoopFCDA.java
    │       ├── ReverseSLL.java
    │       ├── SearchElement.java
    │       └── SinglyLinkedList.java
    ├── queues/
    │   ├── BinaryNumbersQueue.java
    │   └── LinkedListQueue.java
    ├── stacks/
    │   ├── ArrayStack.java
    │   ├── LinkedListStack.java
    │   ├── NextGreaterValue.java
    │   ├── StringReverse.java
    │   └── ValidParentheses.java
    └── trees/
        ├── avltrees/
        │   └── AVLTree.java
        ├── binarysearchtrees/
        │   ├── BinarySearchTree.java
        │   └── ValidateBST.java
        └── binarytrees/
            ├── BTMaxNode.java
            └── BinaryTree.java
```

## Contents

### Algorithms (`src/algorithms/`)

#### `searching/`
* **`BinarySearch.java`**: Logarithmic search algorithm for sorted arrays.
* **`LinearSearch.java`**: Sequential search algorithm for finding an element in an array.
* **`SearchInsertPosition.java`**: Finds the index of a target value in a sorted array, or the index where it would be inserted in order.

#### `sorting/`
* **`BubbleSort.java`**: Adjacent-element swapping sort.
* **`DutchNationalFlag.java`**: Three-way partitioning sort (commonly used for sorting arrays of `0`s, `1`s, and `2`s).
* **`InsertionSort.java`**: Builds the sorted array one item at a time by shifting elements.
* **`MergeSort.java`**: Divide-and-conquer stable sorting algorithm.
* **`QuickSort.java`**: Divide-and-conquer partitioning sorting algorithm.
* **`RearrangeMaxMinInPlace.java`**: Rearranges a sorted array into alternating maximum and minimum elements in place.
* **`SelectionSort.java`**: Repeatedly selects the minimum element and moves it to the sorted portion.
* **`SortedArraysMerge.java`**: Merges two sorted arrays into a single sorted array.
* **`SquaresOfSortedArray.java`**: Returns the squares of a sorted array in non-decreasing order.

---

### Data Structures (`src/datastructures/`)

#### `arrays/`
* **`Minimum.java`**: Finds the minimum value in an array.
* **`MissingNumber.java`**: Identifies the missing number in a sequence.
* **`MoveZeros.java`**: Moves all zero elements to the end of an array while maintaining the relative order of non-zero elements.
* **`PalindromeString.java`**: Checks whether a given string is a palindrome.
* **`PrintArray.java`**: Utility for displaying array elements.
* **`RemoveEvenInteger.java`**: Filters out even integers from an array.
* **`ResizeArray.java`**: Demonstrates resizing a fixed-size array.
* **`ReverseArray.java`**: Reverses the elements of an array in place.
* **`SecondMaximum.java`**: Finds the second largest value in an array.

#### `graphs/undirected/`
* **`ConnectedComponents.java`**: Identifies connected components within an undirected graph.
* **`GraphAdjacencyList.java`**: Undirected graph representation using an adjacency list.
* **`GraphAdjacencyMatrix.java`**: Undirected graph representation using an adjacency matrix.
* **`NumberOfIslands.java`**: Counts the number of distinct islands (connected regions) in a 2D grid.

#### `hashing/`
* **`ContainsDuplicate.java`**: Detects duplicate values using hashing.
* **`HashTable.java`**: Custom hash table implementation.

#### `linkedlists/`

##### `doubly/`
* **`DoublyLinkedList.java`**: Bidirectional linked list with previous and next node pointers.

##### `singly/`
* **`circular/`**: Subpackage reserved for circular singly linked list implementations.
* **`AddTwoNumbers.java`**: Adds two numbers represented as singly linked lists.
* **`DeleteNode.java`**: Deletes a node from a singly linked list.
* **`DetectLoop.java`**: Detects whether a cycle exists in a linked list.
* **`FloydCycleDetectionAlgorithm.java`**: Cycle detection using Floyd's slow and fast pointer technique.
* **`InsertNodeSortedSLL.java`**: Inserts a node into a sorted singly linked list while preserving order.
* **`MergeTwoSLL.java`**: Merges two sorted singly linked lists.
* **`MiddleNode.java`**: Finds the middle node of a singly linked list.
* **`NthNodeFromEnd.java`**: Retrieves the $n$-th node from the end of a singly linked list.
* **`RemoveDuplicatesSortedSLL.java`**: Removes duplicate values from a sorted singly linked list.
* **`RemoveLoopFCDA.java`**: Detects and removes a loop using Floyd's Cycle Detection Algorithm.
* **`ReverseSLL.java`**: Reverses a singly linked list.
* **`SearchElement.java`**: Searches for a target value in a singly linked list.
* **`SinglyLinkedList.java`**: Core singly linked list implementation.

#### `queues/`
* **`BinaryNumbersQueue.java`**: Generates binary numbers from $1$ to $n$ using a queue.
* **`LinkedListQueue.java`**: FIFO queue implementation backed by a linked list.

#### `stacks/`
* **`ArrayStack.java`**: LIFO stack implementation backed by an array.
* **`LinkedListStack.java`**: LIFO stack implementation backed by a linked list.
* **`NextGreaterValue.java`**: Finds the next greater element for each item using a stack.
* **`StringReverse.java`**: Reverses a string using a stack.
* **`ValidParentheses.java`**: Checks for balanced and properly nested brackets using a stack.

#### `trees/`

##### `avltrees/`
* **`AVLTree.java`**: Self-balancing binary search tree implementation.

##### `binarysearchtrees/`
* **`BinarySearchTree.java`**: Standard Binary Search Tree (BST) implementation.
* **`ValidateBST.java`**: Checks whether a binary tree satisfies BST ordering properties.

##### `binarytrees/`
* **`BTMaxNode.java`**: Finds the maximum node value in a binary tree.
* **`BinaryTree.java`**: Core binary tree implementation and traversals.
