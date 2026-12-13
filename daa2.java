import java.util.*;
public class daa2 {
   
    static class Node{
        char ch;
        int freq;
        Node left, right;

        Node(char ch, int freq){
            this.ch=ch;
            this.freq =freq;
        }

        Node(int freq, Node left, Node right){
            this.freq=freq;
            this.left=left;
            this.right=right;
        }
    }

    static void generateCodes(Node root, String code){
        if(root == null){
            return;
        }
        if(root.left == null && root.right == null){
            System.out.println(root.ch + " : " + (code.isEmpty() ? "0" : code));
            return;
        }
        generateCodes(root.left, code+ "0");
        generateCodes(root.right, code+"1");
    }

    public static void main(String[] args) {
        String str;
        System.out.println("Enter string");
        Scanner sc =  new Scanner(System.in);
        str = sc.nextLine();
        
        Map<Character, Integer> frequency = new HashMap<>();
        for(char ch : str.toCharArray()){
            frequency.put(ch, frequency.getOrDefault(ch,0)+1);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(node -> node.freq));
        for(Map.Entry<Character, Integer> entry : frequency.entrySet()){
            pq.add(new Node(entry.getKey(), entry.getValue()));
        }

        while(pq.size() >1){
            Node left = pq.poll();
            Node right = pq.poll();

            Node parent = new Node(left.freq+right.freq, left, right);
            pq.add(parent);
        }
        System.out.println("Huffman codes: ");
        generateCodes(pq.poll(), "");
        sc.close();
    }
}

