package 链表;

import java.util.HashMap;
import java.util.Map;

public class LeetCode_Hop_32 {
    static class Node {
        int val;
        Node next;
        Node random;

        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    //时间复杂度O(n) 空间复杂度O(n)
    public Node copyRandomList1(Node head) {
        if(head == null) return null;

        Map<Node,Node> hash = new HashMap<>();

        Node copyhead = new Node(head.val);
        hash.put(head,copyhead);

        for(Node p = head.next, copy = copyhead; p != null; p = p.next, copy = copy.next){
            Node node = new Node(p.val);
            copy.next = node;
            hash.put(p,node);
        }

        for(Node p = head, copy = copyhead; p != null; p = p.next, copy = copy.next){
            if(p.random == null) continue;
            copy.random = hash.get(p.random);
        }

        return copyhead;

    }
    //交错链表，不使用哈希表
    public Node copyRandomList(Node head) {
        if(head == null) return null;

        for(Node p = head; p != null; p = p.next.next){
            Node node = new Node(p.val);
            node.next = p.next;
            p.next = node;
        }

        for(Node p = head; p != null; p = p.next.next){
            if(p.random != null) p.next.random = p.random.next;
        }
        // 把交错链表分离成两个链表
        Node dummy = new Node(0);
        Node tail = dummy;
        for (Node cur = head; cur != null; cur = cur.next, tail = tail.next) {
            Node copy = cur.next; // 新节点
            tail.next = copy; // 把新节点插在 tail 的后面，构建新的链表
            cur.next = copy.next; // 恢复原节点的 next
        }
        return dummy.next;
    }

}
