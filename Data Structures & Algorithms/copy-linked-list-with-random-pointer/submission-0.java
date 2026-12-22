public class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        // maps each original node to its copy
        java.util.Map<Node, Node> copies = new java.util.HashMap<>();

        // pass 1: create a copy of every node (pointers not set yet)
        Node current = head;
        while (current != null) {
            copies.put(current, new Node(current.val));
            current = current.next;
        }

        // pass 2: wire up next and random using the map
        current = head;
        while (current != null) {
            Node copy = copies.get(current);
            copy.next = copies.get(current.next);
            copy.random = copies.get(current.random);
            current = current.next;
        }

        return copies.get(head);
    }
}