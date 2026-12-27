import java.util.*;

// AVL Tree Node for Indexing
class AVLNode<T> {
    T value;
    int height;
    AVLNode<T> left, right;

    public AVLNode(T value) {
        this.value = value;
        this.height = 1;
    }
}
// AVL Tree for Indexing
class AVLTree<T extends Comparable<T>> {
    private AVLNode<T> root;

    // Insert a value into the AVL tree
    public void insert(T value) {
        root = insert(root, value);
    }

    private AVLNode<T> insert(AVLNode<T> node, T value) {
        if (node == null) return new AVLNode<>(value);

        if (value.compareTo(node.value) < 0)
            node.left = insert(node.left, value);
        else if (value.compareTo(node.value) > 0)
            node.right = insert(node.right, value);
        else
            return node; // Duplicate values not allowed

        node.height = 1 + Math.max(height(node.left), height(node.right));
        return balance(node);
    }

    // Remove a value from the AVL tree
    public void remove(T value) {
        root = remove(root, value);
    }

    private AVLNode<T> remove(AVLNode<T> node, T value) {
        if (node == null) return null;

        if (value.compareTo(node.value) < 0)
            node.left = remove(node.left, value);
        else if (value.compareTo(node.value) > 0)
            node.right = remove(node.right, value);
        else {
            if (node.left == null || node.right == null) {
                node = (node.left != null) ? node.left : node.right;
            } else {
                AVLNode<T> minNode = getMinValueNode(node.right);
                node.value = minNode.value;
                node.right = remove(node.right, minNode.value);
            }
        }

        if (node == null) return null;
        node.height = 1 + Math.max(height(node.left), height(node.right));
        return balance(node);
    }

    private AVLNode<T> getMinValueNode(AVLNode<T> node) {
        while (node.left != null) node = node.left;
        return node;
    }

    private int height(AVLNode<T> node) {
        return node == null ? 0 : node.height;
    }

    private int getBalance(AVLNode<T> node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    private AVLNode<T> balance(AVLNode<T> node) {
        int balance = getBalance(node);

        if (balance > 1 && getBalance(node.left) >= 0)
            return rotateRight(node);
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (balance < -1 && getBalance(node.right) <= 0)
            return rotateLeft(node);
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    private AVLNode<T> rotateRight(AVLNode<T> y) {
        AVLNode<T> x = y.left;
        AVLNode<T> T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    private AVLNode<T> rotateLeft(AVLNode<T> x) {
        AVLNode<T> y = x.right;
        AVLNode<T> T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // In-order traversal to fetch ordered data
    public List<T> inOrder() {
        List<T> result = new ArrayList<>();
        inOrderTraversal(root, result);
        return result;
    }

    private void inOrderTraversal(AVLNode<T> node, List<T> result) {
        if (node == null) return;
        inOrderTraversal(node.left, result);
        result.add(node.value);
        inOrderTraversal(node.right, result);
    }
}

// Class to manage and organize student records
public class StudentRecords {
    private Map<String, Student> studentDatabase;
    private Map<String, AVLTree<String>> lastNameIndex;
    private Map<String, AVLTree<String>> academicLevelIndex;

    public StudentRecords() {
        studentDatabase = new HashMap<>();
        lastNameIndex = new HashMap<>();
        academicLevelIndex = new HashMap<>();
    }

    public void addStudent(Student student) {
        studentDatabase.put(student.getStudentId(), student);

        lastNameIndex.computeIfAbsent(student.getLastName(), k -> new AVLTree<>()).insert(student.getStudentId());
        academicLevelIndex.computeIfAbsent(student.getAcademicLevel(), k -> new AVLTree<>()).insert(student.getStudentId());
    }

    public void deleteStudent(String studentId) {
        Student student = studentDatabase.remove(studentId);

        if (student != null) {
            lastNameIndex.getOrDefault(student.getLastName(), new AVLTree<>()).remove(studentId);
            academicLevelIndex.getOrDefault(student.getAcademicLevel(), new AVLTree<>()).remove(studentId);
        }
    }

    public Student searchById(String studentId) {
        return studentDatabase.get(studentId);
    }

    public List<Student> searchByLastName(String lastName) {
        AVLTree<String> idsTree = lastNameIndex.get(lastName);
        if (idsTree == null) return new ArrayList<>();

        List<String> ids = idsTree.inOrder();
        List<Student> students = new ArrayList<>();
        for (String id : ids) {
            students.add(studentDatabase.get(id));
        }
        return students;
    }

    public List<Student> searchByAcademicLevel(String academicLevel) {
        AVLTree<String> idsTree = academicLevelIndex.get(academicLevel);
        if (idsTree == null) return new ArrayList<>();

        List<String> ids = idsTree.inOrder();
        List<Student> students = new ArrayList<>();
        for (String id : ids) {
            students.add(studentDatabase.get(id));
        }
        return students;
    }
}