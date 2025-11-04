package ht_lr6.main;

public class RedBlackTree {
    private Node root;
    private final Node TNULL;

    public RedBlackTree() {
        TNULL = new Node(0);
        TNULL.color = Color.BLACK;
        TNULL.left = TNULL;
        TNULL.right = TNULL;
        root = TNULL;
    }

    private void leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;
        if (y.left != TNULL) {
            y.left.parent = x;
        }
        y.parent = x.parent;
        if (x.parent == null) {
            this.root = y;
        } else if (x == x.parent.left) {
            x.parent.left = y;
        } else {
            x.parent.right = y;
        }
        y.left = x;
        x.parent = y;
    }

    private void rightRotate(Node x) {
        Node y = x.left;
        x.left = y.right;
        if (y.right != TNULL) {
            y.right.parent = x;
        }
        y.parent = x.parent;
        if (x.parent == null) {
            this.root = y;
        } else if (x == x.parent.right) {
            x.parent.right = y;
        } else {
            x.parent.left = y;
        }
        y.right = x;
        x.parent = y;
    }

    public void insert(int key) {
        Node node = new Node(key);
        node.parent = null;
        node.left = TNULL;
        node.right = TNULL;
        Node y = null;
        Node x = this.root;
        while (x != TNULL) {
            y = x;
            if (node.data < x.data) {
                x = x.left;
            } else if (node.data > x.data) {
                x = x.right;
            } else {
                System.out.println("[Система] Вузол з ключем " + key + " вже існує.");
                return;
            }
        }
        node.parent = y;
        if (y == null) {
            root = node;
        } else if (node.data < y.data) {
            y.left = node;
        } else {
            y.right = node;
        }
        if (node.parent == null) {
            node.color = Color.BLACK;
            return;
        }
        if (node.parent.parent == null) {
            return;
        }
        fixInsert(node);
    }

    private void fixInsert(Node k) {
        Node uncle;
        while (k.parent.color == Color.RED) {
            if (k.parent == k.parent.parent.left) {
                uncle = k.parent.parent.right;
                if (uncle.color == Color.RED) {
                    uncle.color = Color.BLACK;
                    k.parent.color = Color.BLACK;
                    k.parent.parent.color = Color.RED;
                    k = k.parent.parent;
                } else {
                    if (k == k.parent.right) {
                        k = k.parent;
                        leftRotate(k);
                    }
                    k.parent.color = Color.BLACK;
                    k.parent.parent.color = Color.RED;
                    rightRotate(k.parent.parent);
                }
            } else {
                uncle = k.parent.parent.left;
                if (uncle.color == Color.RED) {
                    uncle.color = Color.BLACK;
                    k.parent.color = Color.BLACK;
                    k.parent.parent.color = Color.RED;
                    k = k.parent.parent;
                } else {
                    if (k == k.parent.left) {
                        k = k.parent;
                        rightRotate(k);
                    }
                    k.parent.color = Color.BLACK;
                    k.parent.parent.color = Color.RED;
                    leftRotate(k.parent.parent);
                }
            }
            if (k == root) {
                break;
            }
        }
        root.color = Color.BLACK;
    }

    private void rbTransplant(Node u, Node v) {
        if (u.parent == null) {
            root = v;
        } else if (u == u.parent.left) {
            u.parent.left = v;
        } else {
            u.parent.right = v;
        }
        v.parent = u.parent;
    }

    public void delete(int data) {
        Node z = searchTree(data);
        if (z == TNULL) {
            System.out.println("[Система] Не вдалося знайти вузол з ключем " + data + " для видалення.");
            return;
        }
        deleteNodeHelper(z);
        System.out.println("[Система] Вузол " + data + " видалено.");
    }

    private void deleteNodeHelper(Node z) {
        Node y = z;
        Node x;
        Color yOriginalColor = y.color;

        if (z.left == TNULL) {
            x = z.right;
            rbTransplant(z, z.right);
        } else if (z.right == TNULL) {
            x = z.left;
            rbTransplant(z, z.left);
        } else {
            y = maximum(z.left);
            yOriginalColor = y.color;
            x = y.left;
            if (y.parent == z) {
                x.parent = y;
            } else {
                rbTransplant(y, y.left);
                y.left = z.left;
                y.left.parent = y;
            }
            rbTransplant(z, y);
            y.right = z.right;
            y.right.parent = y;
            y.color = z.color;
        }
        if (yOriginalColor == Color.BLACK) {
            fixDelete(x);
        }
    }

    private void fixDelete(Node x) {
        while (x != root && x.color == Color.BLACK) {
            if (x == x.parent.left) {
                Node w = x.parent.right;
                if (w.color == Color.RED) {
                    w.color = Color.BLACK;
                    x.parent.color = Color.RED;
                    leftRotate(x.parent);
                    w = x.parent.right;
                }
                if (w.left.color == Color.BLACK && w.right.color == Color.BLACK) {
                    w.color = Color.RED;
                    x = x.parent;
                } else {
                    if (w.right.color == Color.BLACK) {
                        w.left.color = Color.BLACK;
                        w.color = Color.RED;
                        rightRotate(w);
                        w = x.parent.right;
                    }
                    w.color = x.parent.color;
                    x.parent.color = Color.BLACK;
                    w.right.color = Color.BLACK;
                    leftRotate(x.parent);
                    x = root;
                }
            } else {
                Node w = x.parent.left;
                if (w.color == Color.RED) {
                    w.color = Color.BLACK;
                    x.parent.color = Color.RED;
                    rightRotate(x.parent);
                    w = x.parent.left;
                }
                if (w.right.color == Color.BLACK && w.left.color == Color.BLACK) {
                    w.color = Color.RED;
                    x = x.parent;
                } else {
                    if (w.left.color == Color.BLACK) {
                        w.right.color = Color.BLACK;
                        w.color = Color.RED;
                        leftRotate(w);
                        w = x.parent.left;
                    }
                    w.color = x.parent.color;
                    x.parent.color = Color.BLACK;
                    w.left.color = Color.BLACK;
                    rightRotate(x.parent);
                    x = root;
                }
            }
        }
        x.color = Color.BLACK;
    }

    public Node searchTree(int k) {
        Node x = this.root;
        StringBuilder path = new StringBuilder();
        boolean first = true;
        while (x != TNULL) {
            if (first) {
                first = false;
            } else {
                path.append(" -> ");
            }
            String sColor = (x.color == Color.RED) ? "R" : "B";
            path.append(x.data).append("(").append(sColor).append(")");
            if (k == x.data) {
                System.out.println("[Шлях] " + path);
                return x;
            }
            if (k < x.data) {
                x = x.left;
            } else {
                x = x.right;
            }
        }
        return TNULL;
    }

    public boolean isTNULL(Node node) {
        return node == TNULL;
    }

    public Node maximum(Node node) {
        while (node.right != TNULL) {
            node = node.right;
        }
        return node;
    }
    public void printTree() {
        System.out.println("\n--- Візуалізація дерева ---");
        if (root == TNULL) {
            System.out.println("(Дерево порожнє)");
        } else {
            printHelper(this.root, "", true);
        }
        System.out.println("---------------------------");
    }

    private void printHelper(Node root, String indent, boolean last) {
        if (root != TNULL) {
            System.out.print(indent);
            if (last) {
                System.out.print("R----");
                indent += "   ";
            } else {
                System.out.print("L----");
                indent += "|  ";
            }
            String sColor = (root.color == Color.RED) ? "R" : "B";
            System.out.print(root.data + "(" + sColor + ")");
            if (root.left == TNULL && root.right == TNULL) {
                System.out.println("----NIL(B)");
            } else {
                System.out.println();
                printHelper(root.left, indent, false);
                printHelper(root.right, indent, true);
            }
        }
    }
}