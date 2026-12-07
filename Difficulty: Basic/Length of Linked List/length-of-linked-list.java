/* Structure of linked list Node
class Node{
    int data;
    Node next;

    Node(int a){
        data = a;
        next = null;
    }
}
*/
class Solution {
    public int getCount(Node head) {
        // code here
        Node temp = head;
                int cnt = 0;
                if(head == null){
                    return cnt;
                }
                while(temp != null){
                    temp = temp.next;
                    cnt++;
                }
                return cnt;
    }
}