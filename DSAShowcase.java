import java.util.*;

/**
 * DSA Showcase – Smart Workout Edition (Interactive & Professional)
 * 
 * Fully interactive menu system with sub‑options for each DSA category.
 * User can input custom data and see formatted output.
 */
public class DSAShowcase {

    // ================== OUTPUT FORMATTING ==================
    private static final int WIDTH = 80;

    private static void printHeader(String title) {
        System.out.println("\n┌" + "─".repeat(WIDTH - 2) + "┐");
        System.out.printf("│ %-" + (WIDTH - 3) + "s│%n", "🔥 " + title);
        System.out.println("├" + "─".repeat(WIDTH - 2) + "┤");
    }

    private static void printSubHeader(String subtitle) {
        System.out.println("\n├─ " + subtitle + " " + "─".repeat(WIDTH - 6 - subtitle.length()) + "┤");
    }

    private static void printSeparator() {
        System.out.println("├" + "─".repeat(WIDTH - 2) + "┤");
    }

    private static void printLine(String content) {
        System.out.printf("│ %-" + (WIDTH - 3) + "s│%n", content);
    }

    private static void printResult(String label, String value) {
        System.out.printf("│ %-30s : %-43s │%n", label, value);
    }

    private static void printArray(String label, int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        sb.append("]");
        printResult(label, sb.toString());
    }

    private static void printMenu(String[] options) {
        System.out.println("┌" + "─".repeat(WIDTH - 2) + "┐");
        for (String opt : options) {
            System.out.printf("│ %-77s│%n", opt);
        }
        System.out.println("└" + "─".repeat(WIDTH - 2) + "┘");
    }

    private static void pressEnter(Scanner sc) {
        System.out.println("\nPress Enter to continue...");
        sc.nextLine();
    }

    // ================== INPUT HELPERS ==================
    private static int[] readIntArray(Scanner sc) {
        System.out.print("Enter integers separated by spaces: ");
        String line = sc.nextLine().trim();
        if (line.isEmpty()) return new int[0];
        String[] parts = line.split("\\s+");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            try {
                arr[i] = Integer.parseInt(parts[i]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, using 0.");
                arr[i] = 0;
            }
        }
        return arr;
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int val = sc.nextInt();
                sc.nextLine();
                return val;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                sc.next();
            }
        }
    }

    // ================== SEARCHING ==================
    static class SearchingDemo {
        static void menu(Scanner sc) {
            while (true) {
                printHeader("🔍 SEARCHING");
                String[] options = {
                    "1. Linear Search",
                    "2. Binary Search",
                    "3. Both (Linear & Binary)",
                    "0. Back to Main Menu"
                };
                printMenu(options);
                System.out.print("Choose option: ");
                int choice = readInt(sc, "");
                switch (choice) {
                    case 1:
                        linearSearchDemo(sc);
                        break;
                    case 2:
                        binarySearchDemo(sc);
                        break;
                    case 3:
                        bothSearchDemo(sc);
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
                pressEnter(sc);
            }
        }

        private static void linearSearchDemo(Scanner sc) {
            printSubHeader("Linear Search");
            System.out.println("Enter array of integers (or press Enter for default [45,60,75,80,95])");
            int[] arr = readIntArray(sc);
            if (arr.length == 0) arr = new int[]{45, 60, 75, 80, 95};
            int target = readInt(sc, "Enter target value: ");
            int steps = 0;
            long start = System.nanoTime();
            int index = linearSearch(arr, target, steps);
            long time = System.nanoTime() - start;
            printArray("Array", arr);
            printResult("Target", String.valueOf(target));
            printResult("Found at index", index == -1 ? "Not found" : String.valueOf(index));
            printResult("Steps", String.valueOf(steps));
            printResult("Time (ns)", String.valueOf(time));
            printSeparator();
        }

        private static void binarySearchDemo(Scanner sc) {
            printSubHeader("Binary Search (requires sorted array)");
            System.out.println("Enter sorted array of integers (or press Enter for default [45,60,75,80,95])");
            int[] arr = readIntArray(sc);
            if (arr.length == 0) arr = new int[]{45, 60, 75, 80, 95};
            // ensure sorted
            Arrays.sort(arr);
            int target = readInt(sc, "Enter target value: ");
            int steps = 0;
            long start = System.nanoTime();
            int index = binarySearch(arr, target, steps);
            long time = System.nanoTime() - start;
            printArray("Sorted array", arr);
            printResult("Target", String.valueOf(target));
            printResult("Found at index", index == -1 ? "Not found" : String.valueOf(index));
            printResult("Steps", String.valueOf(steps));
            printResult("Time (ns)", String.valueOf(time));
            printSeparator();
        }

        private static void bothSearchDemo(Scanner sc) {
            printSubHeader("Linear & Binary Search");
            System.out.println("Enter array of integers (or press Enter for default [45,60,75,80,95,110,125,130])");
            int[] arr = readIntArray(sc);
            if (arr.length == 0) arr = new int[]{45, 60, 75, 80, 95, 110, 125, 130};
            int target = readInt(sc, "Enter target value: ");

            // Linear
            int stepsLin = 0;
            long startLin = System.nanoTime();
            int indexLin = linearSearch(arr, target, stepsLin);
            long timeLin = System.nanoTime() - startLin;

            // Binary (on sorted copy)
            int[] sorted = arr.clone();
            Arrays.sort(sorted);
            int stepsBin = 0;
            long startBin = System.nanoTime();
            int indexBin = binarySearch(sorted, target, stepsBin);
            long timeBin = System.nanoTime() - startBin;

            printArray("Original array", arr);
            printResult("Target", String.valueOf(target));
            printSeparator();
            printResult("Linear Search index", indexLin == -1 ? "Not found" : String.valueOf(indexLin));
            printResult("Linear steps", String.valueOf(stepsLin));
            printResult("Linear time (ns)", String.valueOf(timeLin));
            printSeparator();
            printArray("Sorted array (for binary)", sorted);
            printResult("Binary Search index", indexBin == -1 ? "Not found" : String.valueOf(indexBin));
            printResult("Binary steps", String.valueOf(stepsBin));
            printResult("Binary time (ns)", String.valueOf(timeBin));
            printSeparator();
        }

        private static int linearSearch(int[] arr, int key, int steps) {
            for (int i = 0; i < arr.length; i++) {
                steps++;
                if (arr[i] == key) return i;
            }
            return -1;
        }

        private static int binarySearch(int[] arr, int key, int steps) {
            int lo = 0, hi = arr.length - 1;
            while (lo <= hi) {
                steps++;
                int mid = lo + (hi - lo) / 2;
                if (arr[mid] == key) return mid;
                if (arr[mid] < key) lo = mid + 1;
                else hi = mid - 1;
            }
            return -1;
        }
    }

    // ================== SORTING ==================
    static class SortingDemo {
        static void menu(Scanner sc) {
            while (true) {
                printHeader("📊 SORTING");
                String[] options = {
                    "1. Bubble Sort",
                    "2. Insertion Sort",
                    "3. Selection Sort",
                    "4. Merge Sort",
                    "5. Quick Sort",
                    "6. Run All Sorts",
                    "0. Back to Main Menu"
                };
                printMenu(options);
                System.out.print("Choose option: ");
                int choice = readInt(sc, "");
                switch (choice) {
                    case 1:
                        sortDemo(sc, "bubble");
                        break;
                    case 2:
                        sortDemo(sc, "insertion");
                        break;
                    case 3:
                        sortDemo(sc, "selection");
                        break;
                    case 4:
                        sortDemo(sc, "merge");
                        break;
                    case 5:
                        sortDemo(sc, "quick");
                        break;
                    case 6:
                        allSortsDemo(sc);
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
                pressEnter(sc);
            }
        }

        private static void sortDemo(Scanner sc, String type) {
            printSubHeader(type + " Sort");
            System.out.println("Enter array of integers (or press Enter for default [120,85,200,95,150,110,130,75])");
            int[] arr = readIntArray(sc);
            if (arr.length == 0) arr = new int[]{120, 85, 200, 95, 150, 110, 130, 75};
            int[] original = arr.clone();
            long start = System.nanoTime();
            switch (type) {
                case "bubble": bubbleSort(arr); break;
                case "insertion": insertionSort(arr); break;
                case "selection": selectionSort(arr); break;
                case "merge": mergeSort(arr, 0, arr.length - 1); break;
                case "quick": quickSort(arr, 0, arr.length - 1); break;
            }
            long time = System.nanoTime() - start;
            printArray("Original", original);
            printArray("Sorted", arr);
            printResult("Time (ns)", String.valueOf(time));
            printSeparator();
        }

        private static void allSortsDemo(Scanner sc) {
            printSubHeader("All Sorting Algorithms");
            System.out.println("Enter array of integers (or press Enter for default [120,85,200,95,150,110,130,75])");
            int[] arr = readIntArray(sc);
            if (arr.length == 0) arr = new int[]{120, 85, 200, 95, 150, 110, 130, 75};
            int[] original = arr.clone();

            int[] bubble = original.clone();
            long start = System.nanoTime();
            bubbleSort(bubble);
            long timeBubble = System.nanoTime() - start;

            int[] insertion = original.clone();
            start = System.nanoTime();
            insertionSort(insertion);
            long timeInsertion = System.nanoTime() - start;

            int[] selection = original.clone();
            start = System.nanoTime();
            selectionSort(selection);
            long timeSelection = System.nanoTime() - start;

            int[] merge = original.clone();
            start = System.nanoTime();
            mergeSort(merge, 0, merge.length - 1);
            long timeMerge = System.nanoTime() - start;

            int[] quick = original.clone();
            start = System.nanoTime();
            quickSort(quick, 0, quick.length - 1);
            long timeQuick = System.nanoTime() - start;

            printArray("Original", original);
            printSeparator();
            printArray("Bubble Sort", bubble);
            printResult("Bubble time", String.valueOf(timeBubble));
            printSeparator();
            printArray("Insertion Sort", insertion);
            printResult("Insertion time", String.valueOf(timeInsertion));
            printSeparator();
            printArray("Selection Sort", selection);
            printResult("Selection time", String.valueOf(timeSelection));
            printSeparator();
            printArray("Merge Sort", merge);
            printResult("Merge time", String.valueOf(timeMerge));
            printSeparator();
            printArray("Quick Sort", quick);
            printResult("Quick time", String.valueOf(timeQuick));
            printSeparator();
        }

        // Sorting implementations (same as before)
        private static void bubbleSort(int[] arr) {
            int n = arr.length;
            for (int i = 0; i < n - 1; i++)
                for (int j = 0; j < n - i - 1; j++)
                    if (arr[j] > arr[j + 1]) swap(arr, j, j + 1);
        }

        private static void insertionSort(int[] arr) {
            for (int i = 1; i < arr.length; i++) {
                int key = arr[i], j = i - 1;
                while (j >= 0 && arr[j] > key) arr[j + 1] = arr[j--];
                arr[j + 1] = key;
            }
        }

        private static void selectionSort(int[] arr) {
            for (int i = 0; i < arr.length - 1; i++) {
                int minIdx = i;
                for (int j = i + 1; j < arr.length; j++)
                    if (arr[j] < arr[minIdx]) minIdx = j;
                swap(arr, i, minIdx);
            }
        }

        private static void mergeSort(int[] arr, int l, int r) {
            if (l < r) {
                int m = l + (r - l) / 2;
                mergeSort(arr, l, m);
                mergeSort(arr, m + 1, r);
                merge(arr, l, m, r);
            }
        }

        private static void merge(int[] arr, int l, int m, int r) {
            int n1 = m - l + 1, n2 = r - m;
            int[] L = new int[n1], R = new int[n2];
            for (int i = 0; i < n1; i++) L[i] = arr[l + i];
            for (int j = 0; j < n2; j++) R[j] = arr[m + 1 + j];
            int i = 0, j = 0, k = l;
            while (i < n1 && j < n2)
                arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
            while (i < n1) arr[k++] = L[i++];
            while (j < n2) arr[k++] = R[j++];
        }

        private static void quickSort(int[] arr, int low, int high) {
            if (low < high) {
                int pi = partition(arr, low, high);
                quickSort(arr, low, pi - 1);
                quickSort(arr, pi + 1, high);
            }
        }

        private static int partition(int[] arr, int low, int high) {
            int pivot = arr[high];
            int i = low - 1;
            for (int j = low; j < high; j++)
                if (arr[j] < pivot) swap(arr, ++i, j);
            swap(arr, i + 1, high);
            return i + 1;
        }

        private static void swap(int[] arr, int i, int j) {
            int t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;
        }
    }

    // ================== LINKED LISTS ==================
    static class LinkedListDemo {
        static void menu(Scanner sc) {
            while (true) {
                printHeader("🔗 LINKED LISTS");
                String[] options = {
                    "1. Singly Linked List",
                    "2. Doubly Linked List",
                    "3. Circular Linked List",
                    "4. Polynomial ADT",
                    "5. Run All",
                    "0. Back to Main Menu"
                };
                printMenu(options);
                System.out.print("Choose option: ");
                int choice = readInt(sc, "");
                switch (choice) {
                    case 1:
                        singlyLinkedListDemo();
                        break;
                    case 2:
                        doublyLinkedListDemo();
                        break;
                    case 3:
                        circularLinkedListDemo();
                        break;
                    case 4:
                        polynomialDemo();
                        break;
                    case 5:
                        allLinkedListsDemo();
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
                pressEnter(sc);
            }
        }

        // Demo methods (predefined examples, no input needed for simplicity)
        private static void singlyLinkedListDemo() {
            printSubHeader("Singly Linked List – Workout Playlist");
            SinglyLinkedList sll = new SinglyLinkedList();
            sll.insert(10);
            sll.insert(20);
            sll.insert(30);
            System.out.print("│ ");
            sll.display();
            printSeparator();
        }

        private static void doublyLinkedListDemo() {
            printSubHeader("Doubly Linked List – Exercise History");
            DoublyLinkedList dll = new DoublyLinkedList();
            dll.insert(1);
            dll.insert(2);
            dll.insert(3);
            System.out.print("│ Forward:  ");
            dll.displayForward();
            System.out.print("│ Backward: ");
            dll.displayBackward();
            printSeparator();
        }

        private static void circularLinkedListDemo() {
            printSubHeader("Circular Linked List – Weekly Split");
            CircularLinkedList cll = new CircularLinkedList();
            cll.insert(7);
            cll.insert(8);
            cll.insert(9);
            System.out.print("│ ");
            cll.display(6);
            printSeparator();
        }

        private static void polynomialDemo() {
            printSubHeader("Polynomial ADT – Strength Formula");
            Polynomial p = new Polynomial();
            p.addTerm(5, 2);
            p.addTerm(3, 1);
            p.addTerm(7, 0);
            p.addTerm(2, 3);
            System.out.print("│ Polynomial: ");
            p.display();
            System.out.printf("│ Evaluate at x=2: %d%n", p.evaluate(2));
            printSeparator();
        }

        private static void allLinkedListsDemo() {
            singlyLinkedListDemo();
            doublyLinkedListDemo();
            circularLinkedListDemo();
            polynomialDemo();
        }

        // Linked List classes (same as before)
        static class SinglyLinkedList {
            static class Node { int data; Node next; Node(int d) { data = d; } }
            Node head;
            void insert(int data) {
                Node n = new Node(data);
                if (head == null) head = n;
                else { Node last = head; while (last.next != null) last = last.next; last.next = n; }
            }
            void display() {
                Node curr = head;
                while (curr != null) { System.out.print(curr.data + " → "); curr = curr.next; }
                System.out.println("null");
            }
        }

        static class DoublyLinkedList {
            static class Node { int data; Node prev, next; Node(int d) { data = d; } }
            Node head;
            void insert(int data) {
                Node n = new Node(data);
                if (head == null) head = n;
                else { Node last = head; while (last.next != null) last = last.next; last.next = n; n.prev = last; }
            }
            void displayForward() {
                Node curr = head;
                while (curr != null) { System.out.print(curr.data + " ↔ "); curr = curr.next; }
                System.out.println("null");
            }
            void displayBackward() {
                Node last = head;
                while (last != null && last.next != null) last = last.next;
                while (last != null) { System.out.print(last.data + " ↔ "); last = last.prev; }
                System.out.println("null");
            }
        }

        static class CircularLinkedList {
            static class Node { int data; Node next; Node(int d) { data = d; } }
            Node head;
            void insert(int data) {
                Node n = new Node(data);
                if (head == null) { head = n; n.next = head; }
                else { Node last = head; while (last.next != head) last = last.next; last.next = n; n.next = head; }
            }
            void display(int count) {
                if (head == null) return;
                Node curr = head;
                for (int i = 0; i < count; i++) { System.out.print(curr.data + " → "); curr = curr.next; }
                System.out.println("(circular...)");
            }
        }

        static class Polynomial {
            static class Term { int coeff, exp; Term next; Term(int c, int e) { coeff = c; exp = e; } }
            Term head;
            void addTerm(int coeff, int exp) {
                Term t = new Term(coeff, exp);
                if (head == null || head.exp < exp) { t.next = head; head = t; }
                else {
                    Term curr = head, prev = null;
                    while (curr != null && curr.exp > exp) { prev = curr; curr = curr.next; }
                    if (curr != null && curr.exp == exp) {
                        curr.coeff += coeff;
                        if (curr.coeff == 0) { if (prev == null) head = curr.next; else prev.next = curr.next; }
                    } else { t.next = curr; if (prev == null) head = t; else prev.next = t; }
                }
            }
            void display() {
                Term curr = head;
                while (curr != null) {
                    System.out.print(curr.coeff + "x^" + curr.exp);
                    curr = curr.next;
                    if (curr != null) System.out.print(" + ");
                }
                System.out.println();
            }
            int evaluate(int x) {
                int res = 0;
                Term curr = head;
                while (curr != null) { res += curr.coeff * Math.pow(x, curr.exp); curr = curr.next; }
                return res;
            }
        }
    }

    // ================== STACKS ==================
    static class StackDemo {
        static void menu(Scanner sc) {
            while (true) {
                printHeader("🥞 STACKS");
                String[] options = {
                    "1. Array-based Stack",
                    "2. Linked List-based Stack",
                    "3. Stack Applications (Balancing, Infix→Postfix)",
                    "4. Run All",
                    "0. Back to Main Menu"
                };
                printMenu(options);
                System.out.print("Choose option: ");
                int choice = readInt(sc, "");
                switch (choice) {
                    case 1:
                        arrayStackDemo(sc);
                        break;
                    case 2:
                        linkedStackDemo(sc);
                        break;
                    case 3:
                        stackAppsDemo(sc);
                        break;
                    case 4:
                        allStacksDemo(sc);
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
                pressEnter(sc);
            }
        }

        private static void arrayStackDemo(Scanner sc) {
            printSubHeader("Array-based Stack");
            ArrayStack stack = new ArrayStack(5);
            System.out.println("Enter up to 5 integers to push (enter 'done' to stop):");
            while (true) {
                String line = sc.nextLine().trim();
                if (line.equalsIgnoreCase("done")) break;
                try {
                    int val = Integer.parseInt(line);
                    try {
                        stack.push(val);
                        System.out.println("Pushed " + val);
                    } catch (RuntimeException e) {
                        System.out.println("Stack full!");
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number.");
                }
            }
            System.out.print("│ ");
            stack.display();
            if (!stack.isEmpty()) {
                System.out.println("│ Pop: " + stack.pop());
                System.out.print("│ ");
                stack.display();
            }
            printSeparator();
        }

        private static void linkedStackDemo(Scanner sc) {
            printSubHeader("Linked List-based Stack");
            LinkedStack stack = new LinkedStack();
            System.out.println("Enter integers to push (enter 'done' to stop):");
            while (true) {
                String line = sc.nextLine().trim();
                if (line.equalsIgnoreCase("done")) break;
                try {
                    int val = Integer.parseInt(line);
                    stack.push(val);
                    System.out.println("Pushed " + val);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number.");
                }
            }
            System.out.print("│ ");
            stack.display();
            if (!stack.isEmpty()) {
                System.out.println("│ Pop: " + stack.pop());
                System.out.print("│ ");
                stack.display();
            }
            printSeparator();
        }

        private static void stackAppsDemo(Scanner sc) {
            printSubHeader("Stack Applications");
            System.out.println("Enter an expression with parentheses to check balance (e.g., ({[]})): ");
            String expr = sc.nextLine();
            boolean balanced = StackApp.isBalanced(expr);
            printResult("Expression", expr);
            printResult("Balanced", balanced ? "✅ Yes" : "❌ No");

            System.out.println("\nEnter an infix expression with spaces (e.g., 3 + 5 * ( 2 - 8 )): ");
            String infix = sc.nextLine();
            String postfix = StackApp.infixToPostfix(infix);
            int eval = StackApp.evaluatePostfix(postfix);
            printResult("Infix", infix);
            printResult("Postfix", postfix);
            printResult("Evaluation", String.valueOf(eval));
            printSeparator();
        }

        private static void allStacksDemo(Scanner sc) {
            System.out.println("Using default values for stack demos.");
            // Default array stack
            ArrayStack aStack = new ArrayStack(5);
            aStack.push(10); aStack.push(20); aStack.push(30);
            System.out.print("│ ArrayStack: "); aStack.display();
            System.out.println("│ Pop: " + aStack.pop());
            System.out.print("│ After pop: "); aStack.display();
            printSeparator();

            LinkedStack lStack = new LinkedStack();
            lStack.push(100); lStack.push(200); lStack.push(300);
            System.out.print("│ LinkedStack: "); lStack.display();
            System.out.println("│ Pop: " + lStack.pop());
            System.out.print("│ After pop: "); lStack.display();
            printSeparator();

            String test = "({[ ( ) ]})";
            System.out.println("│ Balancing: " + test + " -> " + (StackApp.isBalanced(test) ? "Balanced" : "Not balanced"));
            String infix = "3 + 5 * ( 2 - 8 )";
            String postfix = StackApp.infixToPostfix(infix);
            System.out.println("│ Infix: " + infix + " -> Postfix: " + postfix + " = " + StackApp.evaluatePostfix(postfix));
            printSeparator();
        }

        // Stack classes
        static class ArrayStack {
            private int[] arr; private int top, cap;
            ArrayStack(int c) { cap = c; arr = new int[cap]; top = -1; }
            void push(int x) { if (top == cap - 1) throw new RuntimeException("Full"); arr[++top] = x; }
            int pop() { if (isEmpty()) throw new RuntimeException("Empty"); return arr[top--]; }
            boolean isEmpty() { return top == -1; }
            void display() {
                System.out.print("Stack (top→bottom): ");
                for (int i = top; i >= 0; i--) System.out.print(arr[i] + " ");
                System.out.println();
            }
        }

        static class LinkedStack {
            static class Node { int data; Node next; Node(int d) { data = d; } }
            Node top;
            void push(int x) { Node n = new Node(x); n.next = top; top = n; }
            int pop() { if (isEmpty()) throw new RuntimeException("Empty"); int v = top.data; top = top.next; return v; }
            boolean isEmpty() { return top == null; }
            void display() {
                Node curr = top;
                System.out.print("LinkedStack (top→bottom): ");
                while (curr != null) { System.out.print(curr.data + " "); curr = curr.next; }
                System.out.println();
            }
        }

        static class StackApp {
            static boolean isBalanced(String expr) {
                Deque<Character> stack = new ArrayDeque<>();
                for (char c : expr.toCharArray()) {
                    if (c == '(' || c == '{' || c == '[') stack.push(c);
                    else if (c == ')' || c == '}' || c == ']') {
                        if (stack.isEmpty()) return false;
                        char top = stack.pop();
                        if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '['))
                            return false;
                    }
                }
                return stack.isEmpty();
            }

            static String infixToPostfix(String infix) {
                StringBuilder res = new StringBuilder();
                Deque<Character> stack = new ArrayDeque<>();
                StringTokenizer tokens = new StringTokenizer(infix);
                while (tokens.hasMoreTokens()) {
                    String t = tokens.nextToken();
                    char c = t.charAt(0);
                    if (Character.isDigit(t.charAt(0))) {
                        res.append(t).append(" ");
                    } else if (c == '(') {
                        stack.push(c);
                    } else if (c == ')') {
                        while (!stack.isEmpty() && stack.peek() != '(')
                            res.append(stack.pop()).append(" ");
                        stack.pop();
                    } else {
                        while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(c))
                            res.append(stack.pop()).append(" ");
                        stack.push(c);
                    }
                }
                while (!stack.isEmpty()) res.append(stack.pop()).append(" ");
                return res.toString();
            }

            static int precedence(char op) {
                switch (op) {
                    case '+': case '-': return 1;
                    case '*': case '/': return 2;
                    default: return -1;
                }
            }

            static int evaluatePostfix(String postfix) {
                Deque<Integer> stack = new ArrayDeque<>();
                StringTokenizer tokens = new StringTokenizer(postfix);
                while (tokens.hasMoreTokens()) {
                    String t = tokens.nextToken();
                    char c = t.charAt(0);
                    if (Character.isDigit(c)) {
                        stack.push(Integer.parseInt(t));
                    } else {
                        int b = stack.pop(), a = stack.pop();
                        switch (c) {
                            case '+': stack.push(a + b); break;
                            case '-': stack.push(a - b); break;
                            case '*': stack.push(a * b); break;
                            case '/': stack.push(a / b); break;
                        }
                    }
                }
                return stack.pop();
            }
        }
    }

    // ================== QUEUES ==================
    static class QueueDemo {
        static void menu(Scanner sc) {
            while (true) {
                printHeader("🎯 QUEUES");
                String[] options = {
                    "1. Array-based Circular Queue",
                    "2. Linked List-based Queue",
                    "3. Deque (Double-ended Queue)",
                    "4. Run All",
                    "0. Back to Main Menu"
                };
                printMenu(options);
                System.out.print("Choose option: ");
                int choice = readInt(sc, "");
                switch (choice) {
                    case 1:
                        arrayQueueDemo(sc);
                        break;
                    case 2:
                        linkedQueueDemo(sc);
                        break;
                    case 3:
                        dequeDemo(sc);
                        break;
                    case 4:
                        allQueuesDemo();
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
                pressEnter(sc);
            }
        }

        private static void arrayQueueDemo(Scanner sc) {
            printSubHeader("Array-based Circular Queue");
            ArrayQueue q = new ArrayQueue(5);
            System.out.println("Enter up to 5 integers to enqueue (enter 'done' to stop):");
            while (true) {d
                String line = sc.nextLine().trim();
                if (line.equalsIgnoreCase("done")) break;
                try {
                    int val = Integer.parseInt(line);
                    try {
                        q.enqueue(val);
                        System.out.println("Enqueued " + val);
                    } catch (RuntimeException e) {
                        System.out.println("Queue full!");
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number.");
                }
            }
            System.out.print("│ ");
            q.display();
            if (!q.isEmpty()) {
                System.out.println("│ Dequeue: " + q.dequeue());
                System.out.print("│ ");
                q.display();
            }
            printSeparator();
        }

        private static void linkedQueueDemo(Scanner sc) {
            printSubHeader("Linked List-based Queue");
            LinkedQueue q = new LinkedQueue();
            System.out.println("Enter integers to enqueue (enter 'done' to stop):");
            while (true) {
                String line = sc.nextLine().trim();
                if (line.equalsIgnoreCase("done")) break;
                try {
                    int val = Integer.parseInt(line);
                    q.enqueue(val);
                    System.out.println("Enqueued " + val);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number.");
                }
            }
            System.out.print("│ ");
            q.display();
            if (!q.isEmpty()) {
                System.out.println("│ Dequeue: " + q.dequeue());
                System.out.print("│ ");
                q.display();
            }
            printSeparator();
        }

        private static void dequeDemo(Scanner sc) {
            printSubHeader("Deque (Double-ended Queue)");
            DequeDemo dq = new DequeDemo();
            System.out.println("Enter operations: addFront <num>, addRear <num>, removeFront, removeRear, done");
            while (true) {
                String line = sc.nextLine().trim();
                if (line.equalsIgnoreCase("done")) break;
                String[] parts = line.split("\\s+");
                if (parts.length == 2 && parts[0].equalsIgnoreCase("addFront")) {
                    try { int v = Integer.parseInt(parts[1]); dq.addFront(v); System.out.println("Added front " + v); }
                    catch (NumberFormatException e) { System.out.println("Invalid number"); }
                } else if (parts.length == 2 && parts[0].equalsIgnoreCase("addRear")) {
                    try { int v = Integer.parseInt(parts[1]); dq.addRear(v); System.out.println("Added rear " + v); }
                    catch (NumberFormatException e) { System.out.println("Invalid number"); }
                } else if (parts.length == 1 && parts[0].equalsIgnoreCase("removeFront")) {
                    try { System.out.println("Removed front: " + dq.removeFront()); }
                    catch (Exception e) { System.out.println("Deque empty"); }
                } else if (parts.length == 1 && parts[0].equalsIgnoreCase("removeRear")) {
                    try { System.out.println("Removed rear: " + dq.removeRear()); }
                    catch (Exception e) { System.out.println("Deque empty"); }
                } else {
                    System.out.println("Invalid command.");
                }
            }
            System.out.print("│ ");
            dq.display();
            printSeparator();
        }

        private static void allQueuesDemo() {
            System.out.println("Using default values.");
            ArrayQueue aq = new ArrayQueue(5);
            aq.enqueue(10); aq.enqueue(20); aq.enqueue(30);
            System.out.print("│ ArrayQueue: "); aq.display();
            aq.dequeue(); aq.enqueue(40);
            System.out.print("│ After dequeue & enqueue 40: "); aq.display();
            printSeparator();

            LinkedQueue lq = new LinkedQueue();
            lq.enqueue(1); lq.enqueue(2); lq.enqueue(3);
            System.out.print("│ LinkedQueue: "); lq.display();
            lq.dequeue();
            System.out.print("│ After dequeue: "); lq.display();
            printSeparator();

            DequeDemo dq = new DequeDemo();
            dq.addRear(100); dq.addRear(200); dq.addFront(50);
            System.out.print("│ Deque: "); dq.display();
            dq.removeRear();
            System.out.print("│ After removeRear: "); dq.display();
            printSeparator();
        }

        // Queue classes
        static class ArrayQueue {
            private int[] arr; private int front, rear, size, cap;
            ArrayQueue(int c) { cap = c; arr = new int[cap]; front = size = 0; rear = cap - 1; }
            void enqueue(int x) { if (isFull()) throw new RuntimeException("Full"); rear = (rear + 1) % cap; arr[rear] = x; size++; }
            int dequeue() { if (isEmpty()) throw new RuntimeException("Empty"); int item = arr[front]; front = (front + 1) % cap; size--; return item; }
            boolean isEmpty() { return size == 0; }
            boolean isFull() { return size == cap; }
            void display() {
                System.out.print("Queue (front→rear): ");
                for (int i = 0; i < size; i++) System.out.print(arr[(front + i) % cap] + " ");
                System.out.println();
            }
        }

        static class LinkedQueue {
            static class Node { int data; Node next; Node(int d) { data = d; } }
            Node front, rear;
            void enqueue(int x) {
                Node n = new Node(x);
                if (rear == null) { front = rear = n; return; }
                rear.next = n; rear = n;
            }
            int dequeue() {
                if (isEmpty()) throw new RuntimeException("Empty");
                int v = front.data; front = front.next; if (front == null) rear = null; return v;
            }
            boolean isEmpty() { return front == null; }
            void display() {
                Node curr = front;
                System.out.print("LinkedQueue (front→rear): ");
                while (curr != null) { System.out.print(curr.data + " "); curr = curr.next; }
                System.out.println();
            }
        }

        static class DequeDemo {
            private LinkedList<Integer> list = new LinkedList<>();
            void addFront(int x) { list.addFirst(x); }
            void addRear(int x) { list.addLast(x); }
            int removeFront() { return list.removeFirst(); }
            int removeRear() { return list.removeLast(); }
            void display() { System.out.println("Deque: " + list); }
        }
    }

    // ================== HASHING ==================
    static class HashingDemo {
        static void menu(Scanner sc) {
            while (true) {
                printHeader("🔑 HASHING");
                String[] options = {
                    "1. Separate Chaining",
                    "2. Open Addressing (Linear Probing)",
                    "3. Rehashing Demo",
                    "4. Run All",
                    "0. Back to Main Menu"
                };
                printMenu(options);
                System.out.print("Choose option: ");
                int choice = readInt(sc, "");
                switch (choice) {
                    case 1:
                        separateChainingDemo(sc);
                        break;
                    case 2:
                        openAddressingDemo(sc);
                        break;
                    case 3:
                        rehashingDemo(sc);
                        break;
                    case 4:
                        allHashingDemo();
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
                pressEnter(sc);
            }
        }

        private static void separateChainingDemo(Scanner sc) {
            printSubHeader("Separate Chaining");
            SeparateChainingHash ht = new SeparateChainingHash(5);
            System.out.println("Enter key-value pairs (key value) one per line, 'done' to stop:");
            while (true) {
                String line = sc.nextLine().trim();
                if (line.equalsIgnoreCase("done")) break;
                String[] parts = line.split("\\s+");
                if (parts.length == 2) {
                    ht.put(parts[0], parts[1]);
                    System.out.println("Inserted " + parts[0] + " → " + parts[1]);
                } else {
                    System.out.println("Invalid format. Use: key value");
                }
            }
            ht.display();
            System.out.print("Enter a key to lookup: ");
            String key = sc.nextLine();
            String val = ht.get(key);
            printResult("Lookup " + key, val == null ? "Not found" : val);
            printSeparator();
        }

        private static void openAddressingDemo(Scanner sc) {
            printSubHeader("Open Addressing (Linear Probing)");
            OpenAddressingHash ht = new OpenAddressingHash(7);
            System.out.println("Enter key-value pairs (key value) one per line, 'done' to stop:");
            while (true) {
                String line = sc.nextLine().trim();
                if (line.equalsIgnoreCase("done")) break;
                String[] parts = line.split("\\s+");
                if (parts.length == 2) {
                    ht.put(parts[0], parts[1]);
                    System.out.println("Inserted " + parts[0] + " → " + parts[1]);
                } else {
                    System.out.println("Invalid format. Use: key value");
                }
            }
            ht.display();
            System.out.print("Enter a key to lookup: ");
            String key = sc.nextLine();
            String val = ht.get(key);
            printResult("Lookup " + key, val == null ? "Not found" : val);
            printSeparator();
        }

        private static void rehashingDemo(Scanner sc) {
            printSubHeader("Rehashing Demonstration");
            RehashableHash ht = new RehashableHash(5);
            System.out.println("Enter key-value pairs (key value) one per line, 'done' to stop (rehash triggers at load factor >0.7):");
            while (true) {
                String line = sc.nextLine().trim();
                if (line.equalsIgnoreCase("done")) break;
                String[] parts = line.split("\\s+");
                if (parts.length == 2) {
                    ht.put(parts[0], parts[1]);
                    System.out.println("Inserted " + parts[0] + " → " + parts[1]);
                } else {
                    System.out.println("Invalid format. Use: key value");
                }
            }
            ht.display();
            printSeparator();
        }

        private static void allHashingDemo() {
            System.out.println("Using default values.");
            SeparateChainingHash sch = new SeparateChainingHash(5);
            sch.put("bench", "Chest"); sch.put("squat", "Legs"); sch.put("deadlift", "Back"); sch.put("pullup", "Back");
            sch.display();
            System.out.println("Lookup squat: " + sch.get("squat"));
            printSeparator();

            OpenAddressingHash oah = new OpenAddressingHash(7);
            oah.put("bench", "Keep elbows at 45°"); oah.put("squat", "Keep chest up");
            oah.display();
            System.out.println("Tip for squat: " + oah.get("squat"));
            printSeparator();

            RehashableHash rh = new RehashableHash(5);
            rh.put("a", "Chest"); rh.put("b", "Back"); rh.put("c", "Legs"); rh.put("d", "Shoulders"); rh.put("e", "Arms");
            rh.display();
            printSeparator();
        }

        // Hash classes
        static class SeparateChainingHash {
            private LinkedList<Entry>[] buckets; private int cap;
            static class Entry { String k, v; Entry(String k, String v) { this.k = k; this.v = v; } }
            @SuppressWarnings("unchecked")
            SeparateChainingHash(int c) { cap = c; buckets = new LinkedList[cap]; for (int i = 0; i < cap; i++) buckets[i] = new LinkedList<>(); }
            private int hash(String k) { return Math.abs(k.hashCode()) % cap; }
            void put(String k, String v) {
                int idx = hash(k);
                for (Entry e : buckets[idx]) if (e.k.equals(k)) { e.v = v; return; }
                buckets[idx].add(new Entry(k, v));
            }
            String get(String k) {
                int idx = hash(k);
                for (Entry e : buckets[idx]) if (e.k.equals(k)) return e.v;
                return null;
            }
            void display() {
                for (int i = 0; i < cap; i++) if (!buckets[i].isEmpty()) {
                    System.out.print("│ Bucket " + i + ": ");
                    for (Entry e : buckets[i]) System.out.print("[" + e.k + ":" + e.v + "] ");
                    System.out.println();
                }
            }
        }

        static class OpenAddressingHash {
            private String[] keys, values; private int cap;
            OpenAddressingHash(int c) { cap = c; keys = new String[cap]; values = new String[cap]; }
            private int hash(String k) { return Math.abs(k.hashCode()) % cap; }
            void put(String k, String v) {
                int idx = hash(k);
                while (keys[idx] != null && !keys[idx].equals(k)) idx = (idx + 1) % cap;
                keys[idx] = k; values[idx] = v;
            }
            String get(String k) {
                int idx = hash(k);
                while (keys[idx] != null && !keys[idx].equals(k)) idx = (idx + 1) % cap;
                return values[idx];
            }
            void display() {
                for (int i = 0; i < cap; i++) if (keys[i] != null)
                    System.out.println("│ Slot " + i + ": " + keys[i] + " → " + values[i]);
            }
        }

        static class RehashableHash {
            private int size, cap; private String[] keys, values;
            RehashableHash(int c) { cap = c; keys = new String[cap]; values = new String[cap]; size = 0; }
            private int hash(String k) { return Math.abs(k.hashCode()) % cap; }
            void put(String k, String v) {
                if (size * 1.0 / cap > 0.7) rehash();
                int idx = hash(k);
                while (keys[idx] != null && !keys[idx].equals(k)) idx = (idx + 1) % cap;
                if (keys[idx] == null) size++;
                keys[idx] = k; values[idx] = v;
            }
            private void rehash() {
                System.out.println("│ Rehashing: capacity " + cap + " → " + (cap * 2));
                String[] oldKeys = keys; String[] oldVals = values;
                cap *= 2; keys = new String[cap]; values = new String[cap]; size = 0;
                for (int i = 0; i < oldKeys.length; i++) if (oldKeys[i] != null) put(oldKeys[i], oldVals[i]);
            }
            void display() {
                for (int i = 0; i < cap; i++) if (keys[i] != null)
                    System.out.println("│ Slot " + i + ": " + keys[i] + " → " + values[i]);
            }
        }
    }

    // ================== HEAPS ==================
    static class HeapDemo {
        static void menu(Scanner sc) {
            while (true) {
                printHeader("⏫ PRIORITY QUEUES (HEAPS)");
                String[] options = {
                    "1. Binary MinHeap Demo",
                    "2. Run All",
                    "0. Back to Main Menu"
                };
                printMenu(options);
                System.out.print("Choose option: ");
                int choice = readInt(sc, "");
                switch (choice) {
                    case 1:
                        minHeapDemo(sc);
                        break;
                    case 2:
                        allHeapDemo();
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
                pressEnter(sc);
            }
        }

        private static void minHeapDemo(Scanner sc) {
            printSubHeader("Binary MinHeap");
            MinHeap heap = new MinHeap(10);
            System.out.println("Enter integers to insert (enter 'done' to stop):");
            while (true) {
                String line = sc.nextLine().trim();
                if (line.equalsIgnoreCase("done")) break;
                try {
                    int val = Integer.parseInt(line);
                    heap.insert(val);
                    System.out.println("Inserted " + val);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number.");
                }
            }
            heap.display();
            if (!heap.isEmpty()) {
                System.out.println("│ Extract min: " + heap.extractMin());
                heap.display();
                System.out.println("│ Extract min: " + heap.extractMin());
                heap.display();
            }
            printSeparator();
        }

        private static void allHeapDemo() {
            System.out.println("Using default values.");
            MinHeap heap = new MinHeap(10);
            heap.insert(30); heap.insert(10); heap.insert(20); heap.insert(5);
            heap.display();
            System.out.println("│ Extract min: " + heap.extractMin());
            heap.display();
            System.out.println("│ Extract min: " + heap.extractMin());
            heap.display();
            printSeparator();
        }

        static class MinHeap {
            private int[] heap; private int size, cap;
            MinHeap(int c) { cap = c; heap = new int[cap]; size = 0; }
            private int parent(int i) { return (i - 1) / 2; }
            private int left(int i) { return 2 * i + 1; }
            private int right(int i) { return 2 * i + 2; }
            private void swap(int i, int j) { int t = heap[i]; heap[i] = heap[j]; heap[j] = t; }
            void insert(int v) {
                if (size == cap) return;
                heap[size] = v; int i = size; size++;
                while (i > 0 && heap[i] < heap[parent(i)]) { swap(i, parent(i)); i = parent(i); }
            }
            int extractMin() {
                if (size == 0) return Integer.MIN_VALUE;
                int min = heap[0];
                heap[0] = heap[size - 1]; size--;
                heapify(0);
                return min;
            }
            private void heapify(int i) {
                int smallest = i, l = left(i), r = right(i);
                if (l < size && heap[l] < heap[smallest]) smallest = l;
                if (r < size && heap[r] < heap[smallest]) smallest = r;
                if (smallest != i) { swap(i, smallest); heapify(smallest); }
            }
            boolean isEmpty() { return size == 0; }
            void display() {
                System.out.print("│ MinHeap: ");
                for (int i = 0; i < size; i++) System.out.print(heap[i] + " ");
                System.out.println();
            }
        }
    }

    // ================== MAIN ==================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n┌" + "─".repeat(78) + "┐");
            System.out.println("│                    SMART WORKOUT DSA SHOWCASE                    │");
            System.out.println("├" + "─".repeat(78) + "┤");
            System.out.println("│ 1. Searching                                                      │");
            System.out.println("│ 2. Sorting                                                        │");
            System.out.println("│ 3. Linked Lists                                                   │");
            System.out.println("│ 4. Stacks                                                         │");
            System.out.println("│ 5. Queues                                                         │");
            System.out.println("│ 6. Hashing                                                        │");
            System.out.println("│ 7. Priority Queues (Heaps)                                        │");
            System.out.println("│ 0. Exit                                                           │");
            System.out.println("└" + "─".repeat(78) + "┘");
            System.out.print("Enter your choice: ");
            while (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.next();
                System.out.print("Enter your choice: ");
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: SearchingDemo.menu(sc); break;
                case 2: SortingDemo.menu(sc); break;
                case 3: LinkedListDemo.menu(sc); break;
                case 4: StackDemo.menu(sc); break;
                case 5: QueueDemo.menu(sc); break;
                case 6: HashingDemo.menu(sc); break;
                case 7: HeapDemo.menu(sc); break;
                case 0: System.out.println("\nThank you for using Smart Workout DSA Showcase! Goodbye."); break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
        sc.close();
    }
}