class Node:
    def __init__(self, freq, symbol, left=None, right=None):
        self.freq = freq
        self.symbol = symbol
        self.left = left
        self.right = right
        self.huff = ''


def printNodes(node, val=''):
    newVal = val + str(node.huff)

    # traverse left then right
    if node.left:
        printNodes(node.left, newVal)

    if node.right:
        printNodes(node.right, newVal)

    # leaf node -> print symbol and code
    if not node.left and not node.right:
        print(f"{node.symbol} -> {newVal}")


# ----------------------------
# USER INPUT SECTION
# ----------------------------
n = int(input("Enter number of characters: "))

chars = []
freq = []

for i in range(n):
    c = input(f"Enter character {i+1}: ")
    f = int(input(f"Enter frequency of '{c}': "))
    chars.append(c)
    freq.append(f)

# create initial node list
nodes = [Node(freq[i], chars[i]) for i in range(len(chars))]

# build the Huffman tree by repeatedly combining two smallest nodes
while len(nodes) > 1:
    # sort nodes by frequency (smallest first)
    nodes = sorted(nodes, key=lambda x: x.freq)

    # take two smallest
    left = nodes[0]
    right = nodes[1]

    # mark their huff bit (left=0, right=1)
    left.huff = 0
    right.huff = 1

    # create new internal node combining them
    newNode = Node(left.freq + right.freq, left.symbol + right.symbol, left, right)

    # remove the two nodes we combined and append the new node
    nodes.remove(left)
    nodes.remove(right)
    nodes.append(newNode)

# nodes[0] is the root now
print("\nHuffman Codes")
printNodes(nodes[0])



# chars = ['a', 'b', 'c', 'd', 'e', 'f', 'g']
# freq  = [4, 7, 12, 14, 17, 42, 54]