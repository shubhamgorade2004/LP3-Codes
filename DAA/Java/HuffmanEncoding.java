import java.util.*;

class Node {
    char ch;
    int freq;
    Node left, right;

    Node(char ch, int freq) {
        this.ch = ch;
        this.freq = freq;
        this.left = null;
        this.right = null;
    }
}

class Compare implements Comparator<Node> {
    public int compare(Node l, Node r) {
        return l.freq - r.freq; // Min-heap based on frequency
    }
}

public class HuffmanEncoding {

    // Recursive function to generate Huffman Codes
    static void generateCodes(Node root, String str, Map<Character, String> huffmanCode) {
        if (root == null)
            return;

        // If it's a leaf node
        if (root.left == null && root.right == null) {
            huffmanCode.put(root.ch, str);
        }

        generateCodes(root.left, str + "0", huffmanCode);
        generateCodes(root.right, str + "1", huffmanCode);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string to encode: ");
        String text = sc.nextLine();

        // Count frequency of each character
        Map<Character, Integer> freq = new HashMap<>();
        for (char ch : text.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        // Create a priority queue (min-heap)
        PriorityQueue<Node> pq = new PriorityQueue<>(new Compare());
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            pq.add(new Node(entry.getKey(), entry.getValue()));
        }

        // Build Huffman Tree
        while (pq.size() != 1) {
            Node left = pq.poll();
            Node right = pq.poll();

            Node sum = new Node('\0', left.freq + right.freq);
            sum.left = left;
            sum.right = right;

            pq.add(sum);
        }

        Node root = pq.peek();

        // Generate Huffman Codes
        Map<Character, String> huffmanCode = new HashMap<>();
        generateCodes(root, "", huffmanCode);

        // Print Huffman Codes
        System.out.println("\nHuffman Codes:");
        for (Map.Entry<Character, String> entry : huffmanCode.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // Encode the input string
        StringBuilder encoded = new StringBuilder();
        for (char ch : text.toCharArray()) {
            encoded.append(huffmanCode.get(ch));
        }

        System.out.println("\nEncoded string:\n" + encoded);
        sc.close();
    }
}
