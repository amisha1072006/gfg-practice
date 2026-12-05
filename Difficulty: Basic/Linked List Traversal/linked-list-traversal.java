/* Structure for Linked List node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    public ArrayList<Integer> printList(Node head) {
        // code here
        Node temp = head;
        ArrayList<Integer> list = new ArrayList<>();
        while(temp != null){
            //System.out.print(temp.data + " ");
            list.add(temp.data);
            temp = temp.next;
        }
        return list;
    }
}